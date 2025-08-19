package X;

import android.text.TextUtils;

/* renamed from: X.0dMt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1051800dMt {
    public abstract String LIZ();

    public abstract String LIZIZ();

    public abstract int LIZJ();

    public final int hashCode() {
        int iHashCode;
        int iLIZJ = LIZJ();
        String strLIZ = LIZ();
        if (strLIZ != null) {
            iHashCode = strLIZ.hashCode();
        } else {
            iHashCode = 0;
        }
        return iLIZJ + iHashCode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof AbstractC1051800dMt)) {
            return false;
        }
        AbstractC1051800dMt abstractC1051800dMt = (AbstractC1051800dMt) obj;
        if (TextUtils.equals(abstractC1051800dMt.LIZ(), LIZ()) && abstractC1051800dMt.LIZJ() == LIZJ()) {
            return true;
        }
        return false;
    }
}
