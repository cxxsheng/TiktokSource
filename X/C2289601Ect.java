package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Ect, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2289601Ect {
    public int LIZ;
    public boolean LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII = 1;
    public int LJIIIIZZ = 1;
    public boolean LJIIIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayoutState{available=");
        sb.append(this.LIZ);
        sb.append(", flexLinePosition=");
        sb.append(this.LIZJ);
        sb.append(", position=");
        sb.append(this.LIZLLL);
        sb.append(", offset=");
        sb.append(this.LJ);
        sb.append(", scrollingOffset=");
        sb.append(this.LJFF);
        sb.append(", lastScrollDelta=");
        sb.append(this.LJI);
        sb.append(", itemDirection=");
        sb.append(this.LJII);
        sb.append(", layoutDirection=");
        sb.append(this.LJIIIIZZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
