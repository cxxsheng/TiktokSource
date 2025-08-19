package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Mm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20804516Mm {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final int LJI;
    public final String LJII;
    public final int LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20804516Mm)) {
            return false;
        }
        C20804516Mm c20804516Mm = (C20804516Mm) obj;
        return Intrinsics.areEqual(this.LIZ, c20804516Mm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20804516Mm.LIZIZ) && this.LIZJ == c20804516Mm.LIZJ && this.LIZLLL == c20804516Mm.LIZLLL && Intrinsics.areEqual(this.LJ, c20804516Mm.LJ) && this.LJFF == c20804516Mm.LJFF && this.LJI == c20804516Mm.LJI && Intrinsics.areEqual(this.LJII, c20804516Mm.LJII) && this.LJIIIIZZ == c20804516Mm.LJIIIIZZ;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ.hashCode()) * 31) + this.LJFF) * 31) + this.LJI) * 31;
        String str = this.LJII;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LJIIIIZZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoConfig(awemeId=");
        sb.append(this.LIZ);
        sb.append(", videoUrl=");
        sb.append(this.LIZIZ);
        sb.append(", configStyle=");
        sb.append(this.LIZJ);
        sb.append(", animationLoopPoint=");
        sb.append(this.LIZLLL);
        sb.append(", classifier=");
        sb.append(this.LJ);
        sb.append(", height=");
        sb.append(this.LJFF);
        sb.append(", width=");
        sb.append(this.LJI);
        sb.append(", coverUrl=");
        sb.append(this.LJII);
        sb.append(", duration=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20804516Mm(String awemeId, String videoUrl, int i, int i2, String classifier, int i3, int i4, String str, int i5) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        Intrinsics.checkNotNullParameter(classifier, "classifier");
        this.LIZ = awemeId;
        this.LIZIZ = videoUrl;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = classifier;
        this.LJFF = i3;
        this.LJI = i4;
        this.LJII = str;
        this.LJIIIIZZ = i5;
    }
}
