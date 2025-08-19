package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1EdI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2289851EdI {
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
        sb.append("LayoutState{mAvailable=");
        sb.append(this.LIZ);
        sb.append(", mFlexLinePosition=");
        sb.append(this.LIZJ);
        sb.append(", mPosition=");
        sb.append(this.LIZLLL);
        sb.append(", mOffset=");
        sb.append(this.LJ);
        sb.append(", mScrollingOffset=");
        sb.append(this.LJFF);
        sb.append(", mLastScrollDelta=");
        sb.append(this.LJI);
        sb.append(", mItemDirection=");
        sb.append(this.LJII);
        sb.append(", mLayoutDirection=");
        sb.append(this.LJIIIIZZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
