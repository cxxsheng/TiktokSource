package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FIn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C392020FIn {
    public static final C392020FIn LIZJ = new C392020FIn(false, 2);
    public static final C392020FIn LIZLLL = new C392020FIn(true, 1);
    public final int LIZ;
    public final boolean LIZIZ;

    public final int hashCode() {
        int i;
        int i2 = this.LIZ * 31;
        if (this.LIZIZ) {
            i = 1231;
        } else {
            i = 1237;
        }
        return i2 + i;
    }

    public final String toString() {
        if (Intrinsics.areEqual(this, LIZJ)) {
            return "TextMotion.Static";
        }
        if (Intrinsics.areEqual(this, LIZLLL)) {
            return "TextMotion.Animated";
        }
        return "Invalid";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C392020FIn)) {
            return false;
        }
        C392020FIn c392020FIn = (C392020FIn) obj;
        if (this.LIZ == c392020FIn.LIZ && this.LIZIZ == c392020FIn.LIZIZ) {
            return true;
        }
        return false;
    }

    public C392020FIn(boolean z, int i) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
