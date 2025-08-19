package X;

import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jes, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C501510Jes {
    public static final Lazy LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ThreadUtilsKt_<clinit>");
        LIZ = LazyKt__LazyKt.lazyOf(transmitHandler);
    }

    public static final void LIZ(long j, final Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (j > 0) {
            ((Handler) LIZ.getValue()).postDelayed(new Runnable() { // from class: X.0Jbm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    block.invoke();
                }
            }, j);
        } else {
            ((Handler) LIZ.getValue()).post(new Runnable() { // from class: X.0Jbn
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    block.invoke();
                }
            });
        }
    }

    public static final void LIZIZ(long j, final Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (j > 0) {
            ((Handler) LIZ.getValue()).postDelayed(new Runnable() { // from class: X.0Jbo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    block.invoke();
                }
            }, j);
        } else if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            block.invoke();
        } else {
            ((Handler) LIZ.getValue()).post(new Runnable() { // from class: X.0Jbp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    block.invoke();
                }
            });
        }
    }
}
