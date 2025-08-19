package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1D1h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2253301D1h {
    public final int LIZ;
    public int LIZIZ = 7;
    public int LIZJ = 2;
    public int LIZLLL = 1;
    public int LJ = 50;
    public int LJFF = 3;
    public int LJI = 1;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(screenWidth:");
        sb.append(this.LIZ);
        sb.append(", columnCount:");
        sb.append(this.LJFF);
        sb.append(", totalSpan:");
        sb.append(this.LIZIZ);
        sb.append(", coverSpan:");
        sb.append(this.LIZJ);
        sb.append(", rowLeftSpaceSpan:");
        sb.append(this.LIZLLL);
        sb.append(", rowLeftWidth:");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2253301D1h(int i) {
        this.LIZ = i;
    }
}
