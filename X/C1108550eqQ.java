package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0eqQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1108550eqQ {
    public static final TransmitHandler LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TarotTasks_<clinit>_uiHandler");
        LIZ = transmitHandler;
    }

    public static void LIZ(final Function1 onProgressUpdate, float f, final float f2) {
        Intrinsics.checkNotNullParameter(onProgressUpdate, "onProgressUpdate");
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = f;
        LIZ.postDelayed(new Runnable() { // from class: X.0eqP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Ref.FloatRef floatRef2 = floatRef;
                float f3 = floatRef2.element + 12;
                floatRef2.element = f3;
                if (f3 >= f2) {
                    QmiHandler.removeCallbacksAndMessages2(C1108550eqQ.LIZ, null);
                    onProgressUpdate.invoke(Float.valueOf(f2));
                } else {
                    onProgressUpdate.invoke(Float.valueOf(f3));
                    C1108550eqQ.LIZ.postDelayed(this, 16L);
                }
            }
        }, 16L);
    }
}
