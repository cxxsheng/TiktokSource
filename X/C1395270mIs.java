package X;

import Y.ARunnableS365S0100000_29;
import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mIs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1395270mIs {
    public static final Lazy LIZ;

    public static final Handler LIZ() {
        return (Handler) LIZ.getValue();
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ThreadUtilsKt_<clinit>");
        LIZ = LazyKt__LazyKt.lazyOf(transmitHandler);
    }

    public static final void LIZIZ(long j, Runnable run) {
        Intrinsics.checkNotNullParameter(run, "run");
        if (j > 0) {
            LIZ().postDelayed(run, j);
        } else {
            LIZ().post(run);
        }
    }

    public static final void LIZJ(long j, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (j > 0) {
            LIZ().postDelayed(new ARunnableS365S0100000_29(block, 8), j);
        } else {
            LIZ().post(new ARunnableS365S0100000_29(block, 9));
        }
    }

    public static final void LIZLLL(long j, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (j > 0) {
            LIZ().postDelayed(new ARunnableS365S0100000_29(block, 10), j);
        } else if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            block.invoke();
        } else {
            LIZ().post(new ARunnableS365S0100000_29(block, 11));
        }
    }
}
