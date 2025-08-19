package X;

import android.view.Choreographer;
import com.ss.android.ugc.aweme.kiwi.performance.QVsyncWorker;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dpk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2272091Dpk {
    @JvmStatic
    public static boolean LIZIZ(Choreographer choreographer, Runnable action) {
        Intrinsics.checkNotNullParameter(choreographer, "choreographer");
        Intrinsics.checkNotNullParameter(action, "action");
        return LIZJ(choreographer, action, 0L);
    }

    @JvmStatic
    public static void LIZLLL(Choreographer choreographer, Runnable action) {
        Intrinsics.checkNotNullParameter(choreographer, "choreographer");
        Intrinsics.checkNotNullParameter(action, "action");
        QVsyncWorker.LIZ.getClass();
        QVsyncWorker.LIZIZ(choreographer, action, null);
    }

    @JvmStatic
    public static boolean LIZ(Choreographer choreographer, Choreographer.FrameCallback callback) {
        Intrinsics.checkNotNullParameter(choreographer, "choreographer");
        Intrinsics.checkNotNullParameter(callback, "callback");
        QVsyncWorker.LIZ.getClass();
        Lazy lazy = QVsyncWorker.LIZLLL;
        if (lazy.getValue() != null && QVsyncWorker.LIZ(choreographer, callback, lazy.getValue(), 0L)) {
            return true;
        }
        choreographer.postFrameCallbackDelayed(callback, 0L);
        return false;
    }

    @JvmStatic
    public static boolean LIZJ(Choreographer choreographer, Runnable action, long j) {
        Intrinsics.checkNotNullParameter(choreographer, "choreographer");
        Intrinsics.checkNotNullParameter(action, "action");
        QVsyncWorker.LIZ.getClass();
        return QVsyncWorker.LIZ(choreographer, action, null, j);
    }
}
