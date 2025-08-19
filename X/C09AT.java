package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09AT, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09AT {
    public final int LIZ;
    public final String LIZIZ;
    public final ECUrlModel LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C09AT)) {
            return false;
        }
        C09AT c09at = (C09AT) obj;
        return this.LIZ == c09at.LIZ && Intrinsics.areEqual(this.LIZIZ, c09at.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c09at.LIZJ) && this.LIZLLL == c09at.LIZLLL && this.LJ == c09at.LJ && Intrinsics.areEqual(this.LJFF, c09at.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        ECUrlModel eCUrlModel = this.LIZJ;
        return ((((((iHashCode + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChartEntryVO(type=");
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
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C09AT(int i, String text, ECUrlModel eCUrlModel, int i2, int i3, String url) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = i;
        this.LIZIZ = text;
        this.LIZJ = eCUrlModel;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = url;
    }
}
