package X;

import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.1HoJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373121HoJ {
    public static final C2373121HoJ LIZLLL = new C2373121HoJ();
    public final C2372681Hnb LIZ = null;
    public final int LIZIZ = -1;
    public final int LIZJ = -1;

    public final int hashCode() {
        return this.LIZ.hashCode() + this.LIZIZ + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(50);
        C2372681Hnb c2372681Hnb = this.LIZ;
        if (c2372681Hnb != null) {
            sb.append(c2372681Hnb.toHuman());
            sb.append(Constants.COLON_SEPARATOR);
        }
        int i = this.LIZJ;
        if (i >= 0) {
            sb.append(i);
        }
        sb.append('@');
        int i2 = this.LIZIZ;
        if (i2 < 0) {
            sb.append("????");
        } else {
            sb.append(C2374501HqX.LIZJ(i2));
        }
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2373121HoJ)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C2373121HoJ c2373121HoJ = (C2373121HoJ) obj;
        if (this.LIZIZ != c2373121HoJ.LIZIZ || this.LIZJ != c2373121HoJ.LIZJ) {
            return false;
        }
        C2372681Hnb c2372681Hnb = this.LIZ;
        C2372681Hnb c2372681Hnb2 = c2373121HoJ.LIZ;
        if (c2372681Hnb != c2372681Hnb2 && (c2372681Hnb == null || !c2372681Hnb.equals(c2372681Hnb2))) {
            return false;
        }
        return true;
    }
}
