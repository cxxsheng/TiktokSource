package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08mn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2261408mn {
    public final ECUrlModel LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2261408mn)) {
            return false;
        }
        C2261408mn c2261408mn = (C2261408mn) obj;
        return Intrinsics.areEqual(this.LIZ, c2261408mn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2261408mn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2261408mn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2261408mn.LIZLLL) && Intrinsics.areEqual(this.LJ, c2261408mn.LJ) && this.LJFF == c2261408mn.LJFF;
    }

    public final int hashCode() {
        ECUrlModel eCUrlModel = this.LIZ;
        int iHashCode = (((((((eCUrlModel == null ? 0 : eCUrlModel.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        String str = this.LJ;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideTagVO(icon=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", subTitle=");
        sb.append(this.LIZJ);
        sb.append(", schema=");
        sb.append(this.LIZLLL);
        sb.append(", productId=");
        sb.append(this.LJ);
        sb.append(", orientation=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2261408mn(ECUrlModel eCUrlModel, String title, String subTitle, String schema, String str, int i) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ = eCUrlModel;
        this.LIZIZ = title;
        this.LIZJ = subTitle;
        this.LIZLLL = schema;
        this.LJ = str;
        this.LJFF = i;
    }
}
