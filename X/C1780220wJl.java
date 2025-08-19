package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.zxing.datamatrix.encoder.SymbolShapeHint;

/* renamed from: X.0wJl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1780220wJl {
    public static final C1780220wJl[] LJIIIIZZ = {new C1780220wJl(false, 3, 5, 8, 8, 1), new C1780220wJl(false, 5, 7, 10, 10, 1), new C1780220wJl(true, 5, 7, 16, 6, 1), new C1780220wJl(false, 8, 10, 12, 12, 1), new C1780220wJl(true, 10, 11, 14, 6, 2), new C1780220wJl(false, 12, 12, 14, 14, 1), new C1780220wJl(true, 16, 14, 24, 10, 1), new C1780220wJl(false, 18, 14, 16, 16, 1), new C1780220wJl(false, 22, 18, 18, 18, 1), new C1780220wJl(true, 22, 18, 16, 10, 2), new C1780220wJl(false, 30, 20, 20, 20, 1), new C1780220wJl(true, 32, 24, 16, 14, 2), new C1780220wJl(false, 36, 24, 22, 22, 1), new C1780220wJl(false, 44, 28, 24, 24, 1), new C1780220wJl(true, 49, 28, 22, 14, 2), new C1780220wJl(false, 62, 36, 14, 14, 4), new C1780220wJl(false, 86, 42, 16, 16, 4), new C1780220wJl(false, 114, 48, 18, 18, 4), new C1780220wJl(false, 144, 56, 20, 20, 4), new C1780220wJl(false, 174, 68, 22, 22, 4), new C1780220wJl(204, 84, 24, 24, 4, 102, 42, false), new C1780220wJl(280, 112, 14, 14, 16, 140, 56, false), new C1780220wJl(368, 144, 16, 16, 16, 92, 36, false), new C1780220wJl(456, 192, 18, 18, 16, 114, 48, false), new C1780220wJl(576, 224, 20, 20, 16, 144, 56, false), new C1780220wJl(696, 272, 22, 22, 16, 174, 68, false), new C1780220wJl(816, 336, 24, 24, 16, 136, 56, false), new C1780220wJl(1050, 408, 18, 18, 36, 175, 68, false), new C1780220wJl(1304, 496, 20, 20, 36, 163, 62, false), new C1780220wJl() { // from class: X.0wJp
        @Override // X.C1780220wJl
        public final int LIZ(int i) {
            return i <= 8 ? 156 : 155;
        }

        @Override // X.C1780220wJl
        public final int LIZJ() {
            return 10;
        }
    }};
    public final boolean LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;

    public int LIZJ() {
        return this.LIZIZ / this.LJI;
    }

    public final int LIZLLL() {
        return (LIZIZ() * this.LIZLLL) + (LIZIZ() << 1);
    }

    public final int LIZIZ() {
        int i = this.LJFF;
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2 && i != 4) {
                if (i == 16) {
                    return 4;
                }
                if (i == 36) {
                    return 6;
                }
                throw new IllegalStateException("Cannot handle this number of data regions");
            }
        }
        return i2;
    }

    public final int LJ() {
        int i = this.LJFF;
        if (i == 1 || i == 2) {
            return 1;
        }
        if (i == 4) {
            return 2;
        }
        if (i == 16) {
            return 4;
        }
        if (i == 36) {
            return 6;
        }
        throw new IllegalStateException("Cannot handle this number of data regions");
    }

    public final String toString() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        if (this.LIZ) {
            str = "Rectangular Symbol:";
        } else {
            str = "Square Symbol:";
        }
        sb.append(str);
        sb.append(" data region ");
        sb.append(this.LIZLLL);
        sb.append('x');
        sb.append(this.LJ);
        sb.append(", symbol size ");
        sb.append(LIZLLL());
        sb.append('x');
        sb.append((LJ() * this.LJ) + (LJ() << 1));
        sb.append(", symbol data size ");
        sb.append(LIZIZ() * this.LIZLLL);
        sb.append('x');
        sb.append(LJ() * this.LJ);
        sb.append(", codewords ");
        sb.append(this.LIZIZ);
        sb.append('+');
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public int LIZ(int i) {
        return this.LJI;
    }

    public static C1780220wJl LJFF(int i, SymbolShapeHint symbolShapeHint, C434501fo c434501fo, C434501fo c434501fo2) {
        C1780220wJl[] c1780220wJlArr = LJIIIIZZ;
        int i2 = 0;
        do {
            C1780220wJl c1780220wJl = c1780220wJlArr[i2];
            if ((symbolShapeHint != SymbolShapeHint.FORCE_SQUARE || !c1780220wJl.LIZ) && ((symbolShapeHint != SymbolShapeHint.FORCE_RECTANGLE || c1780220wJl.LIZ) && ((c434501fo == null || (c1780220wJl.LIZLLL() >= 0 && (c1780220wJl.LJ() * c1780220wJl.LJ) + (c1780220wJl.LJ() << 1) >= 0)) && ((c434501fo2 == null || (c1780220wJl.LIZLLL() <= 0 && (c1780220wJl.LJ() * c1780220wJl.LJ) + (c1780220wJl.LJ() << 1) <= 0)) && i <= c1780220wJl.LIZIZ)))) {
                return c1780220wJl;
            }
            i2++;
        } while (i2 < 30);
        throw new IllegalArgumentException("Can't find a symbol arrangement that matches the message. Data codewords: ".concat(String.valueOf(i)));
    }

    public C1780220wJl(boolean z, int i, int i2, int i3, int i4, int i5) {
        this(i, i2, i3, i4, i5, i, i2, z);
    }

    public C1780220wJl(int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = i5;
        this.LJI = i6;
        this.LJII = i7;
    }
}
