package X;

import android.text.TextUtils;

/* renamed from: X.1Cwm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2250971Cwm {
    public C2251091Cwy LIZ;
    public int LIZIZ = -1;
    public boolean LIZJ = true;

    public final int hashCode() {
        int iHashCode;
        String strLJIILIIL;
        C2251091Cwy c2251091Cwy = this.LIZ;
        if (c2251091Cwy != null && (strLJIILIIL = c2251091Cwy.LJIILIIL()) != null) {
            iHashCode = strLJIILIIL.hashCode();
        } else {
            iHashCode = 0;
        }
        return (iHashCode * 31) + this.LIZIZ;
    }

    public final boolean equals(Object obj) {
        String strLJIILIIL;
        if (obj == null || !(obj instanceof C2250971Cwm)) {
            return false;
        }
        C2250971Cwm c2250971Cwm = (C2250971Cwm) obj;
        if (this.LIZIZ != c2250971Cwm.LIZIZ) {
            return false;
        }
        C2251091Cwy c2251091Cwy = this.LIZ;
        String strLJIILIIL2 = null;
        if (c2251091Cwy != null) {
            strLJIILIIL = c2251091Cwy.LJIILIIL();
        } else {
            strLJIILIIL = null;
        }
        C2251091Cwy c2251091Cwy2 = c2250971Cwm.LIZ;
        if (c2251091Cwy2 != null) {
            strLJIILIIL2 = c2251091Cwy2.LJIILIIL();
        }
        if (!TextUtils.equals(strLJIILIIL, strLJIILIIL2)) {
            return false;
        }
        return true;
    }
}
