package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0wDN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1776260wDN {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public final int LJ;
    public final int LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CropWithinOptions(x=");
        sb.append(this.LIZ);
        sb.append(", y=");
        sb.append(this.LIZIZ);
        sb.append(", width=");
        sb.append(this.LIZJ);
        sb.append(", height=");
        sb.append(this.LIZLLL);
        sb.append(", declaredWidth=");
        sb.append(this.LJ);
        sb.append(", declaredHeight=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1776260wDN(int i, int i2, int i3, int i4, int i5, int i6) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
    }
}
