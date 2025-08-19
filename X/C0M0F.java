package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.list.RVListDataSourceType;
import com.ss.ugc.aweme.RelatedFeedExtraStruct;
import com.ss.ugc.aweme.RelatedXiguaGuideStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M0F, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M0F {
    public final Aweme LIZ;
    public final RelatedXiguaGuideStruct LIZIZ;
    public final RVListDataSourceType LIZJ;
    public final RelatedFeedExtraStruct LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0M0F)) {
            return false;
        }
        C0M0F c0m0f = (C0M0F) obj;
        return Intrinsics.areEqual(this.LIZ, c0m0f.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0m0f.LIZIZ) && this.LIZJ == c0m0f.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0m0f.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        RelatedXiguaGuideStruct relatedXiguaGuideStruct = this.LIZIZ;
        int iHashCode2 = (iHashCode + (relatedXiguaGuideStruct == null ? 0 : relatedXiguaGuideStruct.hashCode())) * 31;
        RVListDataSourceType rVListDataSourceType = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (rVListDataSourceType == null ? 0 : rVListDataSourceType.hashCode())) * 31;
        RelatedFeedExtraStruct relatedFeedExtraStruct = this.LIZLLL;
        return iHashCode3 + (relatedFeedExtraStruct != null ? relatedFeedExtraStruct.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RelatedListItemModel(aweme=");
        sb.append(this.LIZ);
        sb.append(", forceXiguaGuideInfo=");
        sb.append(this.LIZIZ);
        sb.append(", dataSourceType=");
        sb.append(this.LIZJ);
        sb.append(", relatedFeedExtra=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0M0F(Aweme aweme, RVListDataSourceType rVListDataSourceType, int i) {
        this(aweme, null, (i & 4) != 0 ? null : rVListDataSourceType, null);
    }

    public C0M0F(Aweme aweme, RelatedXiguaGuideStruct relatedXiguaGuideStruct, RVListDataSourceType rVListDataSourceType, RelatedFeedExtraStruct relatedFeedExtraStruct) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = aweme;
        this.LIZIZ = relatedXiguaGuideStruct;
        this.LIZJ = rVListDataSourceType;
        this.LIZLLL = relatedFeedExtraStruct;
    }
}
