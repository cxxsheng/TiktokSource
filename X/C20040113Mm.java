package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.13Mm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20040113Mm {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final long LJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SRCheckCache: isOpenSuperResolution: ");
        sb.append(this.LIZ);
        sb.append(", isSharpen: ");
        sb.append(this.LIZIZ);
        sb.append(", preResolution: ");
        sb.append(this.LIZJ);
        sb.append(", preSharpen: ");
        sb.append(this.LIZLLL);
        sb.append(", srScaleType: ");
        sb.append(this.LJ);
        sb.append(", superResolutionSharpenStrength: ");
        sb.append(this.LJFF);
        sb.append(", generateTime");
        sb.append(this.LJI);
        return StringBuilderCache.release(sb);
    }

    public C20040113Mm(long j, int i, int i2, int i3, int i4, boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = i4;
        this.LJI = j;
    }
}
