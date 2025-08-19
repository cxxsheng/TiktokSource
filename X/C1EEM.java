package X;

import android.content.Context;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.CategoryInfo;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.DoubleFeedViewModel;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.AwemeWrapper;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.CommonCard;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.TrendCardStruct;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.TrendCardWrapper;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.VideoDoubleFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EEM, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EEM {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(VideoDoubleFeedParam videoDoubleFeedParam) {
        String awemeId;
        C1EET c1eet = new C1EET();
        c1eet.LJ = LIZ(videoDoubleFeedParam);
        if (videoDoubleFeedParam != null) {
            awemeId = videoDoubleFeedParam.getAwemeId();
        } else {
            awemeId = null;
        }
        c1eet.LJFF = awemeId;
        c1eet.LJI();
    }

    public static String LIZ(VideoDoubleFeedParam videoDoubleFeedParam) {
        Integer numValueOf;
        if (videoDoubleFeedParam != null && (numValueOf = Integer.valueOf(videoDoubleFeedParam.getParentEntrance())) != null) {
            if (numValueOf.intValue() == 0) {
                return "top_bar";
            }
            if (numValueOf.intValue() == 1) {
                return "bottom_bar";
            }
            return "others";
        }
        return "others";
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(android.content.Context r7, com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.DoubleFeedViewModel r8, com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.CommonCard r9) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1EEM.LIZLLL(android.content.Context, com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.DoubleFeedViewModel, com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.CommonCard):void");
    }

    public static void LIZJ(VideoDoubleFeedParam videoDoubleFeedParam, String str, Integer num, String str2) {
        String awemeId;
        C1EER c1eer = new C1EER();
        c1eer.LJ = LIZ(videoDoubleFeedParam);
        String string = null;
        if (videoDoubleFeedParam != null) {
            awemeId = videoDoubleFeedParam.getAwemeId();
        } else {
            awemeId = null;
        }
        c1eer.LJFF = awemeId;
        c1eer.LJI = str;
        if (num != null) {
            string = num.toString();
        }
        c1eer.LJII = string;
        c1eer.LJIIIIZZ = str2;
        c1eer.LJI();
    }

    public static void LJIIIIZZ(VideoDoubleFeedParam videoDoubleFeedParam, String str, Integer num, String str2) {
        String awemeId;
        C1EES c1ees = new C1EES();
        c1ees.LJ = LIZ(videoDoubleFeedParam);
        String string = null;
        if (videoDoubleFeedParam != null) {
            awemeId = videoDoubleFeedParam.getAwemeId();
        } else {
            awemeId = null;
        }
        c1ees.LJFF = awemeId;
        c1ees.LJI = str;
        if (num != null) {
            string = num.toString();
        }
        c1ees.LJII = string;
        c1ees.LJIIIIZZ = str2;
        c1ees.LJI();
    }

    public static void LJI(Context context, String event, DoubleFeedViewModel doubleFeedViewModel, Promotion promotion, String str) {
        VideoDoubleFeedParam videoDoubleFeedParam;
        String enterFrom;
        PromotionProductStruct promotionInfo;
        PromotionProductExtraStruct extraInfo;
        CategoryInfo categoryInfo;
        Integer thirdCid;
        VideoDoubleFeedParam videoDoubleFeedParam2;
        Intrinsics.checkNotNullParameter(event, "event");
        C1EEQ c1eeq = new C1EEQ(event);
        c1eeq.LJIIIZ = str;
        c1eeq.LJ = "similar_product_homepage";
        c1eeq.LJIIJJI = "product_card";
        String string = null;
        if (doubleFeedViewModel != null) {
            videoDoubleFeedParam = doubleFeedViewModel.d;
        } else {
            videoDoubleFeedParam = null;
        }
        c1eeq.LJIIJ = LIZ(videoDoubleFeedParam);
        c1eeq.LJII = "product_card";
        c1eeq.LJI = "similar_product_homepage";
        c1eeq.LJIIIIZZ = "shop";
        if (doubleFeedViewModel != null && (videoDoubleFeedParam2 = doubleFeedViewModel.d) != null) {
            enterFrom = videoDoubleFeedParam2.getEnterFrom();
        } else {
            enterFrom = null;
        }
        c1eeq.LJFF = enterFrom;
        if (promotion != null && (promotionInfo = promotion.getPromotionInfo()) != null && (extraInfo = promotionInfo.getExtraInfo()) != null && (categoryInfo = extraInfo.getCategoryInfo()) != null && (thirdCid = categoryInfo.getThirdCid()) != null) {
            string = thirdCid.toString();
        }
        c1eeq.LJIIL = string;
        C1065330dii.LIZ(c1eeq, context);
    }

    public static void LJ(Context context, String event, String str, DoubleFeedViewModel doubleFeedViewModel, CommonCard commonCard) {
        String requestId;
        String productId;
        String recommendInfo;
        String string;
        Promotion productCardInfo;
        PromotionProductStruct promotionInfo;
        PromotionProductExtraStruct extraInfo;
        CategoryInfo categoryInfo;
        Integer thirdCid;
        Promotion productCardInfo2;
        Promotion productCardInfo3;
        PromotionProductStruct promotionInfo2;
        PromotionProductBaseStruct baseInfo;
        Intrinsics.checkNotNullParameter(event, "event");
        C1EEN c1een = new C1EEN(event);
        VideoDoubleFeedParam videoDoubleFeedParam = null;
        if (commonCard != null) {
            requestId = commonCard.getRequestId();
        } else {
            requestId = null;
        }
        c1een.LJFF = requestId;
        c1een.LJIIL = "similar_product_homepage";
        c1een.LJIIJ = str;
        c1een.LJIILIIL = "product_card";
        if (commonCard != null && (productCardInfo3 = commonCard.getProductCardInfo()) != null && (promotionInfo2 = productCardInfo3.getPromotionInfo()) != null && (baseInfo = promotionInfo2.getBaseInfo()) != null) {
            productId = baseInfo.getProductId();
        } else {
            productId = null;
        }
        c1een.LJIIJJI = productId;
        if (commonCard != null && (productCardInfo2 = commonCard.getProductCardInfo()) != null) {
            recommendInfo = productCardInfo2.getRecommendInfo();
        } else {
            recommendInfo = null;
        }
        c1een.LJ = recommendInfo;
        c1een.LJIIIZ = "product_card";
        if (commonCard != null && (productCardInfo = commonCard.getProductCardInfo()) != null && (promotionInfo = productCardInfo.getPromotionInfo()) != null && (extraInfo = promotionInfo.getExtraInfo()) != null && (categoryInfo = extraInfo.getCategoryInfo()) != null && (thirdCid = categoryInfo.getThirdCid()) != null) {
            string = thirdCid.toString();
        } else {
            string = null;
        }
        c1een.LJIIIIZZ = string;
        if (doubleFeedViewModel != null) {
            videoDoubleFeedParam = doubleFeedViewModel.d;
        }
        c1een.LJIILJJIL = LIZ(videoDoubleFeedParam);
        C1065330dii.LIZ(c1een, context);
    }

    public static void LJFF(Context context, String event, String str, DoubleFeedViewModel doubleFeedViewModel, CommonCard commonCard) {
        String requestId;
        String firstName;
        String string;
        String title;
        TrendCardWrapper trendCardInfo;
        List<TrendCardStruct> trendList;
        TrendCardStruct trendCardStruct;
        TrendCardWrapper trendCardInfo2;
        List<TrendCardStruct> trendList2;
        TrendCardStruct trendCardStruct2;
        Long trendId;
        TrendCardWrapper trendCardInfo3;
        CategoryInfo categoryInfo;
        Intrinsics.checkNotNullParameter(event, "event");
        C1EEN c1een = new C1EEN(event);
        VideoDoubleFeedParam videoDoubleFeedParam = null;
        if (commonCard != null) {
            requestId = commonCard.getRequestId();
        } else {
            requestId = null;
        }
        c1een.LJFF = requestId;
        c1een.LJIIL = "similar_product_homepage";
        c1een.LJIIJ = str;
        if (commonCard != null && (trendCardInfo3 = commonCard.getTrendCardInfo()) != null && (categoryInfo = trendCardInfo3.getCategoryInfo()) != null) {
            firstName = categoryInfo.getFirstName();
        } else {
            firstName = null;
        }
        c1een.LJIIIIZZ = firstName;
        c1een.LJIIIZ = "trend_card";
        if (commonCard != null && (trendCardInfo2 = commonCard.getTrendCardInfo()) != null && (trendList2 = trendCardInfo2.getTrendList()) != null && (trendCardStruct2 = (TrendCardStruct) CollectionsKt___CollectionsKt.firstOrNull((List) trendList2)) != null && (trendId = trendCardStruct2.getTrendId()) != null) {
            string = trendId.toString();
        } else {
            string = null;
        }
        c1een.LJI = string;
        if (commonCard != null && (trendCardInfo = commonCard.getTrendCardInfo()) != null && (trendList = trendCardInfo.getTrendList()) != null && (trendCardStruct = (TrendCardStruct) CollectionsKt___CollectionsKt.firstOrNull((List) trendList)) != null) {
            title = trendCardStruct.getTitle();
        } else {
            title = null;
        }
        c1een.LJII = title;
        if (doubleFeedViewModel != null) {
            videoDoubleFeedParam = doubleFeedViewModel.d;
        }
        c1een.LJIILJJIL = LIZ(videoDoubleFeedParam);
        C1065330dii.LIZ(c1een, context);
    }

    public static void LJII(Context context, String event, String str, DoubleFeedViewModel doubleFeedViewModel, CommonCard commonCard, boolean z) {
        String requestId;
        String str2;
        VideoDoubleFeedParam videoDoubleFeedParam;
        String aid;
        String authorUid;
        Integer categoryId;
        AwemeWrapper videoCardInfo;
        Aweme aweme;
        AwemeWrapper videoCardInfo2;
        Aweme aweme2;
        Intrinsics.checkNotNullParameter(event, "event");
        C1EEN c1een = new C1EEN(event);
        String string = null;
        if (commonCard != null) {
            requestId = commonCard.getRequestId();
        } else {
            requestId = null;
        }
        c1een.LJFF = requestId;
        c1een.LJIIL = "similar_product_homepage";
        c1een.LJIIJ = str;
        if (z) {
            str2 = UGCMonitor.TYPE_VIDEO;
        } else {
            str2 = "nontaken_video";
        }
        c1een.LJIIIZ = str2;
        if (doubleFeedViewModel != null) {
            videoDoubleFeedParam = doubleFeedViewModel.d;
        } else {
            videoDoubleFeedParam = null;
        }
        c1een.LJIILJJIL = LIZ(videoDoubleFeedParam);
        if (commonCard != null && (videoCardInfo2 = commonCard.getVideoCardInfo()) != null && (aweme2 = videoCardInfo2.getAweme()) != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        c1een.LJIILL = aid;
        if (commonCard != null && (videoCardInfo = commonCard.getVideoCardInfo()) != null && (aweme = videoCardInfo.getAweme()) != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        c1een.LJIILLIIL = authorUid;
        if (commonCard != null && (categoryId = commonCard.getCategoryId()) != null) {
            string = categoryId.toString();
        }
        c1een.LJIIIIZZ = string;
        C1065330dii.LIZ(c1een, context);
    }
}
