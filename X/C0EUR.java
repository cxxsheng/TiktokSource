package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EUR, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EUR {
    public static final void LIZ(C369590EUg c369590EUg, float f) {
        Intrinsics.checkNotNullParameter(c369590EUg, "<this>");
        c369590EUg.LIZJ(c369590EUg.LIZ - f, c369590EUg.LIZIZ - f, c369590EUg.LIZJ + f, c369590EUg.LIZLLL + f);
    }

    public static final void LIZJ(C369590EUg c369590EUg, C370530EXw other) {
        Intrinsics.checkNotNullParameter(c369590EUg, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        c369590EUg.LIZJ(other.LIZ, other.LIZIZ, other.LIZJ, other.LIZLLL);
    }

    public static final void LIZIZ(C369590EUg c369590EUg, C369590EUg other) {
        Intrinsics.checkNotNullParameter(c369590EUg, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        if (c369590EUg.LIZJ > other.LIZ && other.LIZJ > c369590EUg.LIZ && c369590EUg.LIZLLL > other.LIZIZ && other.LIZLLL > c369590EUg.LIZIZ) {
            c369590EUg.LIZ(other.LIZ, other.LIZIZ, other.LIZJ, other.LIZLLL);
        } else {
            c369590EUg.LIZJ(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    public static final void LIZLLL(C369590EUg c369590EUg, C369590EUg other) {
        Intrinsics.checkNotNullParameter(c369590EUg, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        float f = other.LIZ;
        if (f < other.LIZJ && other.LIZIZ < other.LIZLLL) {
            float f2 = c369590EUg.LIZ;
            if (f2 < c369590EUg.LIZJ && c369590EUg.LIZIZ < c369590EUg.LIZLLL) {
                c369590EUg.LIZ = Math.min(f2, f);
                c369590EUg.LIZIZ = Math.min(c369590EUg.LIZIZ, other.LIZIZ);
                c369590EUg.LIZJ = Math.max(c369590EUg.LIZJ, other.LIZJ);
                c369590EUg.LIZLLL = Math.max(c369590EUg.LIZLLL, other.LIZLLL);
                return;
            }
            c369590EUg.LIZJ(other.LIZ, other.LIZIZ, other.LIZJ, other.LIZLLL);
        }
    }
}
