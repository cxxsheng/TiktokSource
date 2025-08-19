package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1EpT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2297401EpT extends C2297461EpZ {
    public final int LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ;
    public final float LJIIJJI;
    public final float LJIIL;
    public final float LJIILIIL;
    public final int LJIILJJIL;
    public final boolean LJIILL;
    public final InterfaceC2297531Epg LJIILLIIL;
    public final int LJIIZILJ;

    public C2297401EpT(C2297471Epa c2297471Epa, int i, int i2, int i3, int i4, float f, float f2, float f3, int i5, boolean z, C2297441EpX c2297441EpX) {
        super(c2297471Epa);
        this.LJIIIIZZ = i;
        this.LJIIIZ = i2;
        this.LJIIJ = 0;
        this.LJIIJJI = f;
        this.LJIIL = f2;
        this.LJIILIIL = f3;
        this.LJIILJJIL = i5;
        this.LJIILL = z;
        this.LJIILLIIL = c2297441EpX;
        this.LJIIZILJ = 1;
        this.LJI = i3 < 0 ? this.LIZ : i3;
        i4 = i4 < 0 ? this.LIZ : i4;
        this.LJII = i4;
        if (i4 * 2 <= i2) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Padding(");
        sb.append(this.LIZ * 2);
        sb.append(") can't larger than width(");
        sb.append(i2);
        sb.append(')');
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
