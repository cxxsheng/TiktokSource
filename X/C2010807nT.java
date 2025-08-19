package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07nT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2010807nT {
    public static final TransmitHandler LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "UIHandler_<clinit>_sHandler");
        LIZ = transmitHandler;
    }

    public static void LIZ(final Function0 function0) {
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            function0.invoke();
        } else {
            LIZ.post(new Runnable() { // from class: X.07nS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    Intrinsics.checkExpressionValueIsNotNull(function0.invoke(), "invoke(...)");
                }
            });
        }
    }
}
