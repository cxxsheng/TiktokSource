package X;

import io.noties.markwon.html.jsoup.parser.Token;
import java.util.Locale;

/* renamed from: X.1Fxe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public abstract class AbstractC2327951Fxe extends Token {
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public final StringBuilder LJ;
    public String LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public C2272321Dq7 LJIIIZ;

    @Override // io.noties.markwon.html.jsoup.parser.Token
    public /* bridge */ /* synthetic */ Token LIZ() {
        LJIIIZ();
        return this;
    }

    public final String LJII() {
        String str = this.LIZIZ;
        if (str != null && str.length() != 0) {
            return this.LIZIZ;
        }
        throw new IllegalArgumentException("Must be false");
    }

    public AbstractC2327951Fxe LJIIIZ() {
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        Token.LIZIZ(this.LJ);
        this.LJFF = null;
        this.LJI = false;
        this.LJII = false;
        this.LJIIIIZZ = false;
        this.LJIIIZ = null;
        return this;
    }

    public final void LJIIIIZZ() {
        String string;
        if (this.LJIIIZ == null) {
            this.LJIIIZ = new C2272321Dq7();
        }
        String str = this.LIZLLL;
        if (str != null) {
            String strTrim = str.trim();
            this.LIZLLL = strTrim;
            if (strTrim.length() > 0) {
                if (this.LJII) {
                    if (this.LJ.length() > 0) {
                        string = this.LJ.toString();
                    } else {
                        string = this.LJFF;
                    }
                } else if (this.LJI) {
                    string = "";
                } else {
                    string = null;
                }
                C2272321Dq7 c2272321Dq7 = this.LJIIIZ;
                String str2 = this.LIZLLL;
                int iLIZ = c2272321Dq7.LIZ(str2);
                if (iLIZ != -1) {
                    c2272321Dq7.c[iLIZ] = string;
                } else {
                    int i = c2272321Dq7.a;
                    int i2 = i + 1;
                    if (i2 >= i) {
                        String[] strArr = c2272321Dq7.b;
                        int length = strArr.length;
                        if (length < i2) {
                            int i3 = 4;
                            if (length >= 4) {
                                i3 = i * 2;
                            }
                            if (i2 <= i3) {
                                i2 = i3;
                            }
                            String[] strArr2 = new String[i2];
                            System.arraycopy(strArr, 0, strArr2, 0, Math.min(strArr.length, i2));
                            c2272321Dq7.b = strArr2;
                            String[] strArr3 = c2272321Dq7.c;
                            String[] strArr4 = new String[i2];
                            System.arraycopy(strArr3, 0, strArr4, 0, Math.min(strArr3.length, i2));
                            c2272321Dq7.c = strArr4;
                        }
                        String[] strArr5 = c2272321Dq7.b;
                        int i4 = c2272321Dq7.a;
                        strArr5[i4] = str2;
                        c2272321Dq7.c[i4] = string;
                        c2272321Dq7.a = i4 + 1;
                    } else {
                        throw new IllegalArgumentException("Must be true");
                    }
                }
            }
        }
        this.LIZLLL = null;
        this.LJI = false;
        this.LJII = false;
        Token.LIZIZ(this.LJ);
        this.LJFF = null;
    }

    public final void LIZJ(char c) {
        String strValueOf = String.valueOf(c);
        String str = this.LIZLLL;
        if (str != null) {
            strValueOf = str.concat(strValueOf);
        }
        this.LIZLLL = strValueOf;
    }

    public AbstractC2327951Fxe(Token.TokenType tokenType) {
        super(tokenType);
        this.LJ = new StringBuilder();
        this.LJI = false;
        this.LJII = false;
        this.LJIIIIZZ = false;
    }

    public final void LIZLLL(char c) {
        this.LJII = true;
        String str = this.LJFF;
        if (str != null) {
            this.LJ.append(str);
            this.LJFF = null;
        }
        this.LJ.append(c);
    }

    public final void LJ(String str) {
        this.LJII = true;
        String str2 = this.LJFF;
        if (str2 != null) {
            this.LJ.append(str2);
            this.LJFF = null;
        }
        if (this.LJ.length() == 0) {
            this.LJFF = str;
        } else {
            this.LJ.append(str);
        }
    }

    public final void LJFF(int[] iArr) {
        this.LJII = true;
        String str = this.LJFF;
        if (str != null) {
            this.LJ.append(str);
            this.LJFF = null;
        }
        for (int i : iArr) {
            this.LJ.appendCodePoint(i);
        }
    }

    public final void LJI(String str) {
        String lowerCase;
        String str2 = this.LIZIZ;
        if (str2 != null) {
            str = str2.concat(str);
        }
        this.LIZIZ = str;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ENGLISH);
        } else {
            lowerCase = "";
        }
        this.LIZJ = lowerCase;
    }
}
