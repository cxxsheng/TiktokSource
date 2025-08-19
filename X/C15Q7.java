package X;

import com.bytedance.android.ec.model.response.ExtendTag;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Q7, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15Q7 {
    public StatTagItem LIZ;
    public StatTagItem LIZIZ;
    public final List<StatTagItem> LIZJ;
    public final List<StatTagItem> LIZLLL;
    public final ExtendTag LJ;
    public final boolean LJFF;
    public final String LJI;
    public final Map<String, String> LJII;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentHeadVO(checkedStatItem=");
        sb.append(this.LIZ);
        sb.append(", checkedTagItem=");
        sb.append(this.LIZIZ);
        sb.append(", tagItems=");
        sb.append(this.LIZJ);
        sb.append(", statItems=");
        sb.append(this.LIZLLL);
        sb.append(", meaninglessExtendTag=");
        sb.append(this.LJ);
        sb.append(", isWithSku=");
        sb.append(this.LJFF);
        sb.append(", productName=");
        sb.append(this.LJI);
        sb.append(", logMap=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        int iHashCode;
        int i;
        int iHashCode2 = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        ExtendTag extendTag = this.LJ;
        int iHashCode3 = 0;
        if (extendTag != null) {
            iHashCode = extendTag.hashCode();
        } else {
            iHashCode = 0;
        }
        int i2 = (iHashCode2 + iHashCode) * 31;
        if (this.LJFF) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i3 = (i2 + i) * 31;
        String str = this.LJI;
        if (str != null) {
            iHashCode3 = str.hashCode();
        }
        return i3 + iHashCode3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C15Q7) || this != obj) {
            return false;
        }
        C15Q7 c15q7 = (C15Q7) obj;
        if (!Intrinsics.areEqual(c15q7.LIZ, this.LIZ) || !Intrinsics.areEqual(c15q7.LIZIZ, this.LIZIZ) || !Intrinsics.areEqual(c15q7.LIZJ, this.LIZJ) || !Intrinsics.areEqual(c15q7.LIZLLL, this.LIZLLL) || !Intrinsics.areEqual(c15q7.LJ, this.LJ) || c15q7.LJFF != this.LJFF || !Intrinsics.areEqual(c15q7.LJI, this.LJI)) {
            return false;
        }
        return true;
    }

    public C15Q7(StatTagItem checkedStatItem, StatTagItem checkedTagItem, List<StatTagItem> tagItems, List<StatTagItem> statItems, ExtendTag extendTag, boolean z, String str, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(checkedStatItem, "checkedStatItem");
        Intrinsics.checkNotNullParameter(checkedTagItem, "checkedTagItem");
        Intrinsics.checkNotNullParameter(tagItems, "tagItems");
        Intrinsics.checkNotNullParameter(statItems, "statItems");
        this.LIZ = checkedStatItem;
        this.LIZIZ = checkedTagItem;
        this.LIZJ = tagItems;
        this.LIZLLL = statItems;
        this.LJ = extendTag;
        this.LJFF = z;
        this.LJI = str;
        this.LJII = map;
    }
}
