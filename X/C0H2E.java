package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0H2E, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H2E {
    public final C0H2D LIZ() {
        C0H2D c0h2d = C0H2D.LIZLLL;
        if (c0h2d == null) {
            synchronized (this) {
                c0h2d = C0H2D.LIZLLL;
                if (c0h2d == null) {
                    c0h2d = new C0H2D();
                    C0H2D.LIZLLL = c0h2d;
                    C0H58.LIZLLL(Intrinsics.stringPlus("getInstance, instance ", C0H2D.LIZLLL));
                }
            }
        }
        return c0h2d;
    }
}
