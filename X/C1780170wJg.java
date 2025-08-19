package X;

import com.google.zxing.datamatrix.encoder.SymbolShapeHint;
import java.nio.charset.StandardCharsets;

/* renamed from: X.0wJg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1780170wJg {
    public final String LIZ;
    public SymbolShapeHint LIZIZ;
    public C434501fo LIZJ;
    public C434501fo LIZLLL;
    public final StringBuilder LJ;
    public int LJFF;
    public int LJI;
    public C1780220wJl LJII;
    public int LJIIIIZZ;

    public final int LIZ() {
        return this.LJ.length();
    }

    public final char LIZIZ() {
        return this.LIZ.charAt(this.LJFF);
    }

    public final boolean LIZJ() {
        if (this.LJFF < this.LIZ.length() - this.LJIIIIZZ) {
            return true;
        }
        return false;
    }

    public final void LJ(char c) {
        this.LJ.append(c);
    }

    public final void LIZLLL(int i) {
        C1780220wJl c1780220wJl = this.LJII;
        if (c1780220wJl == null || i > c1780220wJl.LIZIZ) {
            this.LJII = C1780220wJl.LJFF(i, this.LIZIZ, this.LIZJ, this.LIZLLL);
        }
    }

    public C1780170wJg(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.ISO_8859_1);
        StringBuilder sb = new StringBuilder(bytes.length);
        int length = bytes.length;
        for (int i = 0; i < length; i++) {
            char c = (char) (bytes[i] & 255);
            if (c == '?' && str.charAt(i) != '?') {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }
            sb.append(c);
        }
        this.LIZ = sb.toString();
        this.LIZIZ = SymbolShapeHint.FORCE_NONE;
        this.LJ = new StringBuilder(str.length());
        this.LJI = -1;
    }
}
