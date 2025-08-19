package X;

import java.util.Locale;

/* renamed from: X.0jK0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1280650jK0 {
    public final String LIZ;
    public final String LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;

    public final boolean LIZJ() {
        LIZLLL();
        if (this.LIZJ < this.LIZ.length() && this.LIZ.charAt(this.LIZJ) == '=') {
            this.LIZJ++;
            return true;
        }
        return false;
    }

    public final void LIZLLL() {
        while (this.LIZJ < this.LIZ.length() && " \t".indexOf(this.LIZ.charAt(this.LIZJ)) != -1) {
            this.LIZJ++;
        }
    }

    public C1280650jK0(String str) {
        this.LIZ = str;
        this.LIZIZ = str.toLowerCase(Locale.US);
    }

    public final String LIZIZ(boolean z) {
        String str;
        String strSubstring;
        LIZLLL();
        int iLIZ = LIZ(",;= \t");
        if (z) {
            str = this.LIZIZ;
        } else {
            str = this.LIZ;
        }
        int i = this.LIZJ;
        if (i < iLIZ) {
            strSubstring = str.substring(i, iLIZ);
        } else {
            strSubstring = null;
        }
        this.LIZJ = iLIZ;
        return strSubstring;
    }

    public final int LIZ(String str) {
        for (int i = this.LIZJ; i < this.LIZ.length(); i++) {
            if (str.indexOf(this.LIZ.charAt(i)) != -1) {
                return i;
            }
        }
        return this.LIZ.length();
    }
}
