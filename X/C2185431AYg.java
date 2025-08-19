package X;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AYg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2185431AYg {
    @JvmStatic
    public static C2185441AYh LIZ() {
        long jLIZLLL = C568800MCl.LIZLLL();
        if (C2185441AYh.LIZJ == null || jLIZLLL != C2185441AYh.LIZIZ) {
            synchronized (C2185441AYh.class) {
                if (C2185441AYh.LIZJ == null || jLIZLLL != C2185441AYh.LIZIZ) {
                    C2185441AYh.LIZJ = new C2185441AYh();
                }
            }
        }
        C2185441AYh c2185441AYh = C2185441AYh.LIZJ;
        Intrinsics.checkNotNull(c2185441AYh);
        return c2185441AYh;
    }
}
