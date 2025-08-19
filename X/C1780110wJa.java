package X;

/* renamed from: X.0wJa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1780110wJa {
    public static final C1780110wJa[] LJII = {new C1780110wJa(1, 10, 10, 8, 8, new C1780130wJc(5, new C1780140wJd(1, 3))), new C1780110wJa(2, 12, 12, 10, 10, new C1780130wJc(7, new C1780140wJd(1, 5))), new C1780110wJa(3, 14, 14, 12, 12, new C1780130wJc(10, new C1780140wJd(1, 8))), new C1780110wJa(4, 16, 16, 14, 14, new C1780130wJc(12, new C1780140wJd(1, 12))), new C1780110wJa(5, 18, 18, 16, 16, new C1780130wJc(14, new C1780140wJd(1, 18))), new C1780110wJa(6, 20, 20, 18, 18, new C1780130wJc(18, new C1780140wJd(1, 22))), new C1780110wJa(7, 22, 22, 20, 20, new C1780130wJc(20, new C1780140wJd(1, 30))), new C1780110wJa(8, 24, 24, 22, 22, new C1780130wJc(24, new C1780140wJd(1, 36))), new C1780110wJa(9, 26, 26, 24, 24, new C1780130wJc(28, new C1780140wJd(1, 44))), new C1780110wJa(10, 32, 32, 14, 14, new C1780130wJc(36, new C1780140wJd(1, 62))), new C1780110wJa(11, 36, 36, 16, 16, new C1780130wJc(42, new C1780140wJd(1, 86))), new C1780110wJa(12, 40, 40, 18, 18, new C1780130wJc(48, new C1780140wJd(1, 114))), new C1780110wJa(13, 44, 44, 20, 20, new C1780130wJc(56, new C1780140wJd(1, 144))), new C1780110wJa(14, 48, 48, 22, 22, new C1780130wJc(68, new C1780140wJd(1, 174))), new C1780110wJa(15, 52, 52, 24, 24, new C1780130wJc(42, new C1780140wJd(2, 102))), new C1780110wJa(16, 64, 64, 14, 14, new C1780130wJc(56, new C1780140wJd(2, 140))), new C1780110wJa(17, 72, 72, 16, 16, new C1780130wJc(36, new C1780140wJd(4, 92))), new C1780110wJa(18, 80, 80, 18, 18, new C1780130wJc(48, new C1780140wJd(4, 114))), new C1780110wJa(19, 88, 88, 20, 20, new C1780130wJc(56, new C1780140wJd(4, 144))), new C1780110wJa(20, 96, 96, 22, 22, new C1780130wJc(68, new C1780140wJd(4, 174))), new C1780110wJa(21, 104, 104, 24, 24, new C1780130wJc(56, new C1780140wJd(6, 136))), new C1780110wJa(22, 120, 120, 18, 18, new C1780130wJc(68, new C1780140wJd(6, 175))), new C1780110wJa(23, 132, 132, 20, 20, new C1780130wJc(62, new C1780140wJd(8, 163))), new C1780110wJa(24, 144, 144, 22, 22, new C1780130wJc(new C1780140wJd(8, 156), new C1780140wJd(2, 155))), new C1780110wJa(25, 8, 18, 6, 16, new C1780130wJc(7, new C1780140wJd(1, 5))), new C1780110wJa(26, 8, 32, 6, 14, new C1780130wJc(11, new C1780140wJd(1, 10))), new C1780110wJa(27, 12, 26, 10, 24, new C1780130wJc(14, new C1780140wJd(1, 16))), new C1780110wJa(28, 12, 36, 10, 16, new C1780130wJc(18, new C1780140wJd(1, 22))), new C1780110wJa(29, 16, 36, 14, 16, new C1780130wJc(24, new C1780140wJd(1, 32))), new C1780110wJa(30, 16, 48, 14, 22, new C1780130wJc(28, new C1780140wJd(1, 49)))};
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final C1780130wJc LJFF;
    public final int LJI;

    public final String toString() {
        return String.valueOf(this.LIZ);
    }

    public C1780110wJa(int i, int i2, int i3, int i4, int i5, C1780130wJc c1780130wJc) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = c1780130wJc;
        int i6 = c1780130wJc.LIZ;
        int i7 = 0;
        for (C1780140wJd c1780140wJd : c1780130wJc.LIZIZ) {
            i7 += c1780140wJd.LIZ * (c1780140wJd.LIZIZ + i6);
        }
        this.LJI = i7;
    }
}
