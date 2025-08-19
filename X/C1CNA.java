package X;

/* renamed from: X.1CNA, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CNA {
    public static final byte[] LJ = new byte[1792];
    public final CharSequence LIZ;
    public final int LIZIZ;
    public int LIZJ;
    public char LIZLLL;

    static {
        int i = 0;
        do {
            LJ[i] = Character.getDirectionality(i);
            i++;
        } while (i < 1792);
    }

    public final byte LIZ() {
        char cCharAt = this.LIZ.charAt(this.LIZJ - 1);
        this.LIZLLL = cCharAt;
        if (Character.isLowSurrogate(cCharAt)) {
            int iCodePointBefore = Character.codePointBefore(this.LIZ, this.LIZJ);
            this.LIZJ -= Character.charCount(iCodePointBefore);
            return Character.getDirectionality(iCodePointBefore);
        }
        this.LIZJ--;
        char c = this.LIZLLL;
        if (c < 1792) {
            return LJ[c];
        }
        return Character.getDirectionality(c);
    }

    public C1CNA(CharSequence charSequence) {
        this.LIZ = charSequence;
        this.LIZIZ = charSequence.length();
    }
}
