package X;

import java.util.Objects;

/* renamed from: X.0Hqg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C457870Hqg {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + Objects.hashCode(this.LIZIZ)) * 31) + Objects.hashCode(this.LIZJ)) * 31;
        long j = this.LIZLLL;
        return iHashCode + ((int) (j ^ (j >>> 32)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C457870Hqg.class != obj.getClass()) {
            return false;
        }
        C457870Hqg c457870Hqg = (C457870Hqg) obj;
        if (this.LIZ == c457870Hqg.LIZ && this.LIZLLL == c457870Hqg.LIZLLL && Objects.equals(this.LIZIZ, c457870Hqg.LIZIZ) && Objects.equals(this.LIZJ, c457870Hqg.LIZJ)) {
            return true;
        }
        return false;
    }

    public C457870Hqg(int i, String str, String str2, long j) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = j;
    }
}
