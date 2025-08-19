package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F8L, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F8L extends AbstractC388390F4o {
    public final C0F8J LIZ;
    public final C0FJY LIZIZ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C0F8L) && Intrinsics.areEqual(this.LIZ, ((C0F8L) obj).LIZ)) {
            return true;
        }
        return false;
    }

    public C0F8L(C0F8J c0f8j) {
        boolean z;
        boolean z2;
        C0FJY c0fjyLIZ;
        this.LIZ = c0f8j;
        if (C0F8G.LIZIZ(c0f8j.LJII) == C0F8G.LIZIZ(c0f8j.LJI) && C0F8G.LIZIZ(c0f8j.LJI) == C0F8G.LIZIZ(c0f8j.LJFF) && C0F8G.LIZIZ(c0f8j.LJFF) == C0F8G.LIZIZ(c0f8j.LJ)) {
            z = true;
        } else {
            z = false;
        }
        if (C0F8G.LIZJ(c0f8j.LJII) == C0F8G.LIZJ(c0f8j.LJI) && C0F8G.LIZJ(c0f8j.LJI) == C0F8G.LIZJ(c0f8j.LJFF) && C0F8G.LIZJ(c0f8j.LJFF) == C0F8G.LIZJ(c0f8j.LJ)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && z2) {
            c0fjyLIZ = null;
        } else {
            c0fjyLIZ = C0F8Z.LIZ();
            c0fjyLIZ.LJIIJJI(c0f8j);
        }
        this.LIZIZ = c0fjyLIZ;
    }
}
