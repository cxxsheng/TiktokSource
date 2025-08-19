package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Df6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348770Df6 {
    public final int LIZ;
    public final String LIZIZ;
    public final ECUrlModel LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C348770Df6)) {
            return false;
        }
        C348770Df6 c348770Df6 = (C348770Df6) obj;
        return this.LIZ == c348770Df6.LIZ && Intrinsics.areEqual(this.LIZIZ, c348770Df6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c348770Df6.LIZJ) && this.LIZLLL == c348770Df6.LIZLLL && this.LJ == c348770Df6.LJ && Intrinsics.areEqual(this.LJFF, c348770Df6.LJFF) && Intrinsics.areEqual(this.LJI, c348770Df6.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        ECUrlModel eCUrlModel = this.LIZJ;
        int iHashCode2 = (((((((iHashCode + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF.hashCode()) * 31;
        String str = this.LJI;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChartEntryOptimizeVO(type=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(", icon=");
        sb.append(this.LIZJ);
        sb.append(", iconWidth=");
        sb.append(this.LIZLLL);
        sb.append(", iconHeight=");
        sb.append(this.LJ);
        sb.append(", url=");
        sb.append(this.LJFF);
        sb.append(", recommend=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C348770Df6(String text, int i, int i2, String url, String str) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = 1;
        this.LIZIZ = text;
        this.LIZJ = null;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = url;
        this.LJI = str;
    }
}
