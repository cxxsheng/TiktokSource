package com.bytedance.android.ec.hybrid;

import X.RunnableC362570E3g;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.SoftReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes53.dex */
public final class ECHybridExtensionsKt {
    public static SoftReference<Handler> LIZ;

    public static final Handler LIZ() {
        SoftReference<Handler> softReference = LIZ;
        if (softReference != null) {
            Intrinsics.checkNotNull(softReference);
            Handler handler = softReference.get();
            if (handler != null) {
                return handler;
            }
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECHybridExtensionsKt_mainThreadHandler_handler");
        LIZ = new SoftReference<>(transmitHandler);
        return transmitHandler;
    }

    public static final Activity findActivity(Context context) {
        if (context == null || !(context instanceof ContextWrapper)) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        return findActivity(((ContextWrapper) context).getBaseContext());
    }

    public static final void LIZIZ(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            block.invoke();
        } else {
            LIZ().post(new RunnableC362570E3g(block));
        }
    }

    public static final void LIZJ(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            block.invoke();
        } else {
            AsyncStackHandler.postAtFrontOfQueue(LIZ(), new RunnableC362570E3g(block));
        }
    }

    public static final void LIZLLL(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            block.invoke();
        } else {
            AsyncStackHandler.postAtFrontOfQueue(LIZ(), new RunnableC362570E3g(block));
        }
    }

    public static final Integer LJ(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        if (obj instanceof String) {
            return StringsKt__StringNumberConversionsKt.toIntOrNull((String) obj);
        }
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        if (obj instanceof Number) {
            return Integer.valueOf(((Number) obj).intValue());
        }
        return null;
    }
}
