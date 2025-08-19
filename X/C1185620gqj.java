package X;

import com.ss.android.ugc.aweme.discover.commodity.api.MarketingComponent;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.BasicInfo;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.BizData;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.FeedLayer;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.FeedSection;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.OuterCardLayer;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.PageData;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.SuspensionLayer;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gqj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1185620gqj {
    public static final String LIZJ(ECSearchCommodityResponse eCSearchCommodityResponse) {
        BasicInfo basicInfo;
        Intrinsics.checkNotNullParameter(eCSearchCommodityResponse, "<this>");
        BizData bizDataLJJLIIIJLJLI = eCSearchCommodityResponse.LJJLIIIJLJLI();
        if (bizDataLJJLIIIJLJLI != null && (basicInfo = bizDataLJJLIIIJLJLI.getBasicInfo()) != null) {
            return basicInfo.getImageQueryUri();
        }
        return null;
    }

    public static final MarketingComponent LIZLLL(ECSearchCommodityResponse eCSearchCommodityResponse) {
        SuspensionLayer suspensionLayer;
        MarketingComponent marketingComponent;
        Intrinsics.checkNotNullParameter(eCSearchCommodityResponse, "<this>");
        PageData pageDataLJJLIIIJLLLLLLLZ = eCSearchCommodityResponse.LJJLIIIJLLLLLLLZ();
        if (pageDataLJJLIIIJLLLLLLLZ != null && (suspensionLayer = pageDataLJJLIIIJLLLLLLLZ.getSuspensionLayer()) != null && (marketingComponent = suspensionLayer.getMarketingComponent()) != null) {
            return marketingComponent;
        }
        return null;
    }

    public static final int LIZ(ECSearchCommodityResponse eCSearchCommodityResponse) {
        FeedLayer feedLayer;
        List<FeedSection> feedSections;
        Intrinsics.checkNotNullParameter(eCSearchCommodityResponse, "<this>");
        PageData pageDataLJJLIIIJLLLLLLLZ = eCSearchCommodityResponse.LJJLIIIJLLLLLLLZ();
        if (pageDataLJJLIIIJLLLLLLLZ == null || (feedLayer = pageDataLJJLIIIJLLLLLLLZ.getFeedLayer()) == null || (feedSections = feedLayer.getFeedSections()) == null) {
            return 0;
        }
        for (FeedSection feedSection : feedSections) {
            if (Intrinsics.areEqual(feedSection.getSectionId(), "feed_section")) {
                List<SearchAggregateCommodity> items = feedSection.getItems();
                if (items == null) {
                    return 0;
                }
                return items.size();
            }
        }
        return 0;
    }

    public static final List<SearchAggregateCommodity> LIZIZ(ECSearchCommodityResponse eCSearchCommodityResponse) {
        FeedLayer feedLayer;
        List<FeedSection> feedSections;
        Intrinsics.checkNotNullParameter(eCSearchCommodityResponse, "<this>");
        PageData pageDataLJJLIIIJLLLLLLLZ = eCSearchCommodityResponse.LJJLIIIJLLLLLLLZ();
        if (pageDataLJJLIIIJLLLLLLLZ != null && (feedLayer = pageDataLJJLIIIJLLLLLLLZ.getFeedLayer()) != null && (feedSections = feedLayer.getFeedSections()) != null) {
            for (FeedSection feedSection : feedSections) {
                if (Intrinsics.areEqual(feedSection.getSectionId(), "feed_section")) {
                    return feedSection.getItems();
                }
            }
            return null;
        }
        return null;
    }

    public static final List<SearchAggregateCommodity> LJ(ECSearchCommodityResponse eCSearchCommodityResponse) {
        OuterCardLayer outerCardLayer;
        List<FeedSection> feedSections;
        Intrinsics.checkNotNullParameter(eCSearchCommodityResponse, "<this>");
        PageData pageDataLJJLIIIJLLLLLLLZ = eCSearchCommodityResponse.LJJLIIIJLLLLLLLZ();
        if (pageDataLJJLIIIJLLLLLLLZ != null && (outerCardLayer = pageDataLJJLIIIJLLLLLLLZ.getOuterCardLayer()) != null && (feedSections = outerCardLayer.getFeedSections()) != null) {
            for (FeedSection feedSection : feedSections) {
                if (Intrinsics.areEqual(feedSection.getSectionId(), "top_section_image")) {
                    return feedSection.getItems();
                }
            }
            return null;
        }
        return null;
    }
}
