package X;

import android.widget.ImageView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kbA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1329730kbA {
    public C2226908hE LIZ;
    public String LIZIZ;
    public String LIZJ;
    public Integer LIZLLL;
    public ImageView.ScaleType LJ;

    public C1329730kbA() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1329730kbA)) {
            return false;
        }
        C1329730kbA c1329730kbA = (C1329730kbA) obj;
        return Intrinsics.areEqual(this.LIZ, c1329730kbA.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1329730kbA.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1329730kbA.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1329730kbA.LIZLLL) && this.LJ == c1329730kbA.LJ;
    }

    public final int hashCode() {
        C2226908hE c2226908hE = this.LIZ;
        int iHashCode = (c2226908hE == null ? 0 : c2226908hE.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        ImageView.ScaleType scaleType = this.LJ;
        return iHashCode4 + (scaleType != null ? scaleType.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BgCoverState(urlModel=");
        sb.append(this.LIZ);
        sb.append(", urlString=");
        sb.append(this.LIZIZ);
        sb.append(", geckoUrl=");
        sb.append(this.LIZJ);
        sb.append(", localResourceId=");
        sb.append(this.LIZLLL);
        sb.append(", scaleType=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1329730kbA(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }
}
