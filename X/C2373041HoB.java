package X;

import java.util.Arrays;

/* renamed from: X.1HoB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373041HoB {
    public final C2372751Hni<?>[] LIZ;
    public final C2374481HqV LIZIZ;

    public final int hashCode() {
        return Arrays.hashCode(this.LIZ);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.LIZ.length; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(this.LIZ[i]);
        }
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof C2373041HoB) && Arrays.equals(((C2373041HoB) obj).LIZ, this.LIZ)) {
            return true;
        }
        return false;
    }

    public C2373041HoB(C2372751Hni<?>[] c2372751HniArr) {
        this.LIZ = (C2372751Hni[]) c2372751HniArr.clone();
        this.LIZIZ = new C2374481HqV(c2372751HniArr.length);
        for (int i = 0; i < c2372751HniArr.length; i++) {
            this.LIZIZ.LJ(i, c2372751HniArr[i].LIZIZ);
        }
    }
}
