package X;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rRv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1593080rRv {
    public static final Boolean LIZ = C1589880rMl.LIZ.getValue();
    public static long LIZIZ;
    public static int LIZJ;
    public static long LIZLLL;
    public static int LJ;

    @JvmStatic
    public static final void LIZ(Runnable action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (!LIZ.booleanValue()) {
            action.run();
            return;
        }
        long jNanoTime = System.nanoTime();
        action.run();
        LIZIZ += System.nanoTime() - jNanoTime;
        LIZJ++;
    }
}
