package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStrategyType;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStyleType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ckD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1027820ckD {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final TabLandGuideStrategyType LIZLLL;
    public final TabLandGuideStyleType LJ;
    public final String LJFF;
    public final UrlModel LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1027820ckD)) {
            return false;
        }
        C1027820ckD c1027820ckD = (C1027820ckD) obj;
        return Intrinsics.areEqual(this.LIZ, c1027820ckD.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1027820ckD.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1027820ckD.LIZJ) && this.LIZLLL == c1027820ckD.LIZLLL && this.LJ == c1027820ckD.LJ && Intrinsics.areEqual(this.LJFF, c1027820ckD.LJFF) && Intrinsics.areEqual(this.LJI, c1027820ckD.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        String str = this.LJFF;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        UrlModel urlModel = this.LJI;
        return iHashCode2 + (urlModel != null ? urlModel.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabLandGuideInfo(tabId='");
        sb.append(this.LIZ);
        sb.append("', topGuideDesc='");
        sb.append(this.LIZIZ);
        sb.append("', tabGuideButtonContent='");
        sb.append(this.LIZJ);
        sb.append("', tabLandStrategeValue=");
        sb.append(this.LIZLLL);
        sb.append(", tabLandStyleValue=");
        sb.append(this.LJ);
        sb.append(", appletSchema=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1027820ckD(String tabId, String topGuideDesc, String tabGuideButtonContent, TabLandGuideStrategyType tabLandStrategeValue, TabLandGuideStyleType tabLandStyleValue, String str, UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(topGuideDesc, "topGuideDesc");
        Intrinsics.checkNotNullParameter(tabGuideButtonContent, "tabGuideButtonContent");
        Intrinsics.checkNotNullParameter(tabLandStrategeValue, "tabLandStrategeValue");
        Intrinsics.checkNotNullParameter(tabLandStyleValue, "tabLandStyleValue");
        this.LIZ = tabId;
        this.LIZIZ = topGuideDesc;
        this.LIZJ = tabGuideButtonContent;
        this.LIZLLL = tabLandStrategeValue;
        this.LJ = tabLandStyleValue;
        this.LJFF = str;
        this.LJI = urlModel;
    }
}
