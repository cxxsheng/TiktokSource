package X;

import android.text.TextUtils;

/* renamed from: X.1EN0, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EN0 {
    public boolean LIZ;
    public String LIZIZ;
    public int LIZJ;
    public int LIZLLL;

    public final int hashCode() {
        int iHashCode;
        int i = 1;
        Object[] objArr = {Boolean.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
        int i2 = 0;
        do {
            Object obj = objArr[i2];
            int i3 = i * 31;
            if (obj == null) {
                iHashCode = 0;
            } else {
                iHashCode = obj.hashCode();
            }
            i = i3 + iHashCode;
            i2++;
        } while (i2 < 4);
        return i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1EN0.class != obj.getClass()) {
            return false;
        }
        C1EN0 c1en0 = (C1EN0) obj;
        if (this.LIZ == c1en0.LIZ && this.LIZJ == c1en0.LIZJ && this.LIZLLL == c1en0.LIZLLL && TextUtils.equals(this.LIZIZ, c1en0.LIZIZ)) {
            return true;
        }
        return false;
    }
}
