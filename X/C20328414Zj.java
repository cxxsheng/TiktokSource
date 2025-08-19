package X;

/* renamed from: X.14Zj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public class C20328414Zj {
    public final String LIZ;
    public final String LIZIZ;

    public final int hashCode() {
        int iHashCode;
        String str = this.LIZ;
        int iHashCode2 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.LIZIZ;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        }
        return i + iHashCode2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C20328414Zj.class != obj.getClass()) {
            return false;
        }
        C20328414Zj c20328414Zj = (C20328414Zj) obj;
        String str = this.LIZ;
        if (str != null) {
            if (!str.equals(c20328414Zj.LIZ)) {
                return false;
            }
        } else if (c20328414Zj.LIZ != null) {
            return false;
        }
        String str2 = this.LIZIZ;
        String str3 = c20328414Zj.LIZIZ;
        if (str2 != null) {
            return str2.equals(str3);
        }
        if (str3 == null) {
            return true;
        }
        return false;
    }

    public C20328414Zj(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
