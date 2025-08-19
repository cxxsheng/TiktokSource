package X;

import java.text.ParsePosition;

/* renamed from: X.1HrJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2374981HrJ {
    public String LIZ;
    public String LIZIZ;
    public final char LIZJ;
    public C2374981HrJ LIZLLL;
    public C2374981HrJ LJ;

    public boolean LIZIZ(char c, char c2) {
        return c == c2;
    }

    public final String LIZJ(CharSequence charSequence, ParsePosition parsePosition) {
        int index = parsePosition.getIndex();
        int length = charSequence.length();
        if (!LJ(index, length, charSequence)) {
            return null;
        }
        int length2 = index + this.LIZ.length();
        C2374981HrJ c2374981HrJ = this.LIZLLL;
        if (c2374981HrJ != null && length2 != length) {
            while (true) {
                if (LIZIZ(c2374981HrJ.LIZJ, charSequence.charAt(length2))) {
                    parsePosition.setIndex(length2);
                    String strLIZJ = c2374981HrJ.LIZJ(charSequence, parsePosition);
                    if (strLIZJ != null) {
                        return strLIZJ;
                    }
                } else {
                    c2374981HrJ = c2374981HrJ.LJ;
                    if (c2374981HrJ == null) {
                        break;
                    }
                }
            }
        }
        parsePosition.setIndex(length2);
        return this.LIZIZ;
    }

    public final boolean LIZ(String str, String str2) {
        int i = 0;
        while (i < str.length() && i < this.LIZ.length() && LIZIZ(str.charAt(i), this.LIZ.charAt(i))) {
            i++;
        }
        if (i == this.LIZ.length()) {
            if (i < str.length()) {
                String strSubstring = str.substring(i);
                for (C2374981HrJ c2374981HrJ = this.LIZLLL; c2374981HrJ != null; c2374981HrJ = c2374981HrJ.LJ) {
                    if (LIZIZ(c2374981HrJ.LIZJ, strSubstring.charAt(0))) {
                        return c2374981HrJ.LIZ(strSubstring, str2);
                    }
                }
                C2374981HrJ c2374981HrJLIZLLL = LIZLLL(strSubstring, str2, null);
                c2374981HrJLIZLLL.LJ = this.LIZLLL;
                this.LIZLLL = c2374981HrJLIZLLL;
                return true;
            }
            this.LIZIZ = str2;
            return true;
        }
        C2374981HrJ c2374981HrJLIZLLL2 = LIZLLL(this.LIZ.substring(i), this.LIZIZ, this.LIZLLL);
        this.LIZ = str.substring(0, i);
        this.LIZLLL = c2374981HrJLIZLLL2;
        if (i < str.length()) {
            this.LIZLLL.LJ = LIZLLL(str.substring(i), str2, null);
            this.LIZIZ = null;
            return true;
        }
        this.LIZIZ = str2;
        return true;
    }

    public C2374981HrJ LIZLLL(String str, String str2, C2374981HrJ c2374981HrJ) {
        return new C2374981HrJ(str, str2, c2374981HrJ);
    }

    public C2374981HrJ(String str, String str2, C2374981HrJ c2374981HrJ) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZLLL = c2374981HrJ;
        if (str.isEmpty()) {
            this.LIZJ = (char) 65535;
        } else {
            this.LIZJ = this.LIZ.charAt(0);
        }
    }

    public boolean LJ(int i, int i2, CharSequence charSequence) {
        if (charSequence instanceof String) {
            return ((String) charSequence).startsWith(this.LIZ, i);
        }
        int length = this.LIZ.length();
        if (length > i2 - i) {
            return false;
        }
        int i3 = 0;
        while (true) {
            int i4 = length - 1;
            if (length > 0) {
                int i5 = i3 + 1;
                char cCharAt = this.LIZ.charAt(i3);
                int i6 = i + 1;
                if (!LIZIZ(cCharAt, charSequence.charAt(i))) {
                    return false;
                }
                i = i6;
                length = i4;
                i3 = i5;
            } else {
                return true;
            }
        }
    }
}
