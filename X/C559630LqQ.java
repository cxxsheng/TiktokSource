package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LqQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C559630LqQ {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        LJFF(message, false, false, false, 14);
    }

    @JvmStatic
    public static final void LIZJ(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        LJI(throwable, false, false, 12);
    }

    @JvmStatic
    public static final void LJ(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        LJI(throwable, false, false, 14);
    }

    @JvmStatic
    public static final void LIZ() {
        if (C1740710vI2.LJIIIZ()) {
            Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        }
    }

    @JvmStatic
    public static final void LIZLLL(Throwable throwable, boolean z) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (z) {
            IMLog.e(throwable);
        }
        C1740710vI2.LJIIIZ();
    }

    public static /* synthetic */ void LJI(Throwable th, boolean z, boolean z2, int i) {
        boolean z3;
        if ((i & 4) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        LIZLLL(th, z3);
    }

    public static void LJFF(String message, boolean z, boolean z2, boolean z3, int i) {
        if ((i & 4) != 0) {
            z2 = true;
        }
        Intrinsics.checkNotNullParameter(message, "message");
        LIZLLL(new RuntimeException(message), z2);
    }
}
