package X;

import android.widget.ImageView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kb7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1329700kb7 {
    public C2226908hE LIZ;
    public C2226908hE LIZIZ;
    public C2226908hE LIZJ;
    public String LIZLLL;
    public Integer LJ;
    public ImageView.ScaleType LJFF;

    public C1329700kb7() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1329700kb7)) {
            return false;
        }
        C1329700kb7 c1329700kb7 = (C1329700kb7) obj;
        return Intrinsics.areEqual(this.LIZ, c1329700kb7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1329700kb7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1329700kb7.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1329700kb7.LIZLLL) && Intrinsics.areEqual(this.LJ, c1329700kb7.LJ) && this.LJFF == c1329700kb7.LJFF;
    }

    public final int hashCode() {
        C2226908hE c2226908hE = this.LIZ;
        int iHashCode = (c2226908hE == null ? 0 : c2226908hE.hashCode()) * 31;
        C2226908hE c2226908hE2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c2226908hE2 == null ? 0 : c2226908hE2.hashCode())) * 31;
        C2226908hE c2226908hE3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c2226908hE3 == null ? 0 : c2226908hE3.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        ImageView.ScaleType scaleType = this.LJFF;
        return iHashCode5 + (scaleType != null ? scaleType.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BgCoverState(animateUrlModel=");
        sb.append(this.LIZ);
        sb.append(", backUpUrlModel=");
        sb.append(this.LIZIZ);
        sb.append(", urlModel=");
        sb.append(this.LIZJ);
        sb.append(", urlString=");
        sb.append(this.LIZLLL);
        sb.append(", localResourceId=");
        sb.append(this.LJ);
        sb.append(", scaleType=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1329700kb7(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }
}
