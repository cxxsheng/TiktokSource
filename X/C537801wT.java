package X;

import android.os.Looper;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01wT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C537801wT {
    public static final boolean LIZ() {
        return Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper());
    }

    public static final void LIZIZ(final Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (LIZ()) {
            runnable.run();
        } else {
            Task.call(new Callable() { // from class: X.01cy
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    runnable.run();
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
        }
    }

    public static final Map<String, String> LIZJ(String str) {
        boolean z;
        boolean z2;
        boolean z3;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            JsonObject jsonObject = (JsonObject) GsonUtil.fromJson(str, JsonObject.class);
            Set<String> setKeySet = jsonObject.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
            for (String str2 : setKeySet) {
                String asString = jsonObject.get(str2).getAsString();
                if (str2 != null && str2.length() != 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (!z2) {
                    if (asString != null && asString.length() != 0) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (!z3) {
                        linkedHashMap.put(str2, asString);
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.ExtKt", "str8ma", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("str2Map", "str2Map, e=" + th);
        }
        return linkedHashMap;
    }
}
