package com.bytedance.android.ad.sdk.utils;

import android.os.Looper;
import android.os.MessageQueue;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class ExtensionsKt {
    public static final boolean isMainThread() {
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
            return true;
        }
        return false;
    }

    public static final <T> T LIZ(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        return (T) BDASdkServiceManager.Companion.getService(cls, null);
    }

    public static final <T> T LIZIZ(KClass<T> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        return (T) LIZ(JvmClassMappingKt.getJavaClass((KClass) kClass));
    }

    public static final void LIZLLL(final Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkNotNullExpressionValue(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "getMainLooper()");
        MessageQueue queue = looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper.getQueue();
        if (queue != null) {
            queue.addIdleHandler(new MessageQueue.IdleHandler() { // from class: X.0qqO
                @Override // android.os.MessageQueue.IdleHandler
                public final boolean queueIdle() {
                    Runnable runnable2 = runnable;
                    Intrinsics.checkNotNullParameter(runnable2, "$runnable");
                    runnable2.run();
                    return false;
                }
            });
        }
    }

    public static final void runOnUiThread(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ExtensionsKt_runOnUiThread");
        transmitHandler.post(runnable);
    }

    public static final String[] LJFF(String str) {
        int i;
        String strSubstring;
        if (str != null && str.length() != 0) {
            int length = str.length();
            if (length <= 3900) {
                return new String[]{str};
            }
            if (length % 3900 != 0) {
                i = (length / 3900) + 1;
            } else {
                i = length / 3900;
            }
            String[] strArr = new String[i];
            for (int i2 = 0; i2 < i; i2++) {
                if (i2 < i - 1) {
                    strSubstring = str.substring(i2 * 3900, (i2 + 1) * 3900);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                } else {
                    strSubstring = str.substring(i2 * 3900, length);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                }
                strArr[i2] = strSubstring;
            }
            return strArr;
        }
        return new String[0];
    }

    public static final void LIZJ(JSONObject jSONObject, JSONObject jSONObject2) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (jSONObject2 != null && jSONObject2.length() > 0) {
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                LJ(jSONObject, next, jSONObject2.opt(next));
            }
        }
    }

    public static final void putAll(JSONObject jSONObject, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (map != null) {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                LJ(jSONObject, entry.getKey(), entry.getValue());
            }
        }
    }

    public static final void LJ(JSONObject jSONObject, String str, Object obj) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (str != null && str.length() != 0 && obj != null) {
            try {
                jSONObject.put(str, obj);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ad.sd.ut.ExtensionsKt", "safpu", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
