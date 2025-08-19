package X;

import com.bytedance.android.ec.model.InnerFlowAdRawData;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.CommerceGoodCoupon;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductCommentStatStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductCommentStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductCommentsStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.anchorv3.repository.dto.InnerFlowPageStyleDTO;
import com.bytedance.android.shopping.anchorv3.repository.dto.PageStyle;
import com.bytedance.android.shopping.feed.fullproductinflow.viewmodel.ProductCardViewModel;
import com.bytedance.android.shopping.feed.model.FeedLiveStruct;
import com.bytedance.android.shopping.feed.model.FeedUserStruct;
import com.bytedance.android.shopping.feed.model.FeedVideoStruct;
import com.bytedance.android.shopping.feed.model.GuessULikeAdData;
import com.bytedance.android.shopping.feed.model.GuessULikeItemProductStruct;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0DE8, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DE8 {
    public static final /* synthetic */ int LJJIJIIJIL = 0;

    @SerializedName("type")
    public Integer LIZ;

    @SerializedName("id")
    public final String LIZIZ;

    @SerializedName("parent_product_id")
    public final String LIZJ;

    @SerializedName("rank")
    public final C0CYM LIZLLL;

    @SerializedName("inner_resource_card")
    public C0DHV LJ;

    @SerializedName("resource_bar_data")
    public final String LJFF;

    @SerializedName("user")
    public final FeedUserStruct LJI;

    @SerializedName("live")
    public final FeedLiveStruct LJII;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public final FeedVideoStruct LJIIIIZZ;

    @SerializedName("products")
    public final GuessULikeItemProductStruct LJIIIZ;

    @SerializedName("coupon")
    public final CommerceGoodCoupon LJIIJ;

    @SerializedName("promotion")
    public Promotion LJIIJJI;

    @SerializedName("promotions")
    public List<Promotion> LJIIL;

    @SerializedName("aweme")
    public final String LJIILIIL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public C0DBP LJIILJJIL;

    @SerializedName("ad")
    public GuessULikeAdData LJIILL;
    public InnerFlowAdRawData LJIILLIIL;
    public String LJIIZILJ;
    public transient ProductFeedViewModel LJIJ;
    public transient ProductCardViewModel LJIJI;
    public String LJIJJ;
    public Integer LJJ;
    public boolean LJJIIZ;
    public String LJJIIZI;
    public Map<String, String> LJJIJ;
    public boolean LJJIJIIJI;
    public boolean LJIJJLI = true;
    public int LJIL = -1;
    public String LJJI = "";
    public String LJJIFFI = "";
    public String LJJII = "";
    public final Map<String, String> LJJIII = new LinkedHashMap();
    public Integer LJJIIJ = 0;
    public String LJJIIJZLJL = "";

    public final GuessULikeAdData LIZ() {
        return this.LJIILL;
    }

    public final C0DBP LIZLLL() {
        return this.LJIILJJIL;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final Promotion LJFF() {
        return this.LJIIJJI;
    }

    public final C0CYM LJI() {
        return this.LIZLLL;
    }

    public final String LJII() {
        return this.LJFF;
    }

    public final C0DHV LJIIIIZZ() {
        return this.LJ;
    }

    public final Integer LJIIIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        PromotionProductStruct promotionInfo;
        PromotionProductCommentsStruct commentInfo;
        List<PromotionProductCommentStruct> comments;
        Promotion promotion;
        PromotionProductStruct promotionInfo2;
        PromotionProductCommentsStruct commentInfo2;
        List<PromotionProductCommentStatStruct> stats;
        InnerFlowPageStyleDTO innerFlowPageStyleDTO;
        PageStyle pageStyle;
        Integer commentStyle;
        Promotion promotion2 = this.LJIIJJI;
        if (promotion2 != null && (promotionInfo = promotion2.getPromotionInfo()) != null && (commentInfo = promotionInfo.getCommentInfo()) != null && (comments = commentInfo.getComments()) != null && (!comments.isEmpty())) {
            ProductFeedViewModel productFeedViewModel = this.LJIJ;
            if ((productFeedViewModel != null && (innerFlowPageStyleDTO = productFeedViewModel.z) != null && (pageStyle = innerFlowPageStyleDTO.getPageStyle()) != null && (commentStyle = pageStyle.getCommentStyle()) != null && commentStyle.intValue() == 0) || (promotion = this.LJIIJJI) == null || (promotionInfo2 = promotion.getPromotionInfo()) == null || (commentInfo2 = promotionInfo2.getCommentInfo()) == null || (stats = commentInfo2.getStats()) == null) {
                return false;
            }
            for (Object obj : stats) {
                Long id = ((PromotionProductCommentStatStruct) obj).getId();
                if (id != null && id.longValue() == 3) {
                    if (obj != null) {
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public final String LIZJ() {
        C0DHV c0dhv;
        Integer num = this.LIZ;
        if (num != null) {
            if (num.intValue() == 1) {
                return "live";
            }
            if (num.intValue() == 2) {
                return "product";
            }
            if (num.intValue() == 4) {
                return UGCMonitor.TYPE_VIDEO;
            }
            if (num.intValue() == 5) {
                return "rank_card";
            }
        }
        if (num == null || num.intValue() != 23 || (c0dhv = this.LJ) == null) {
            return "";
        }
        return c0dhv.LJFF();
    }

    public final void LJIIJ(C0DBP c0dbp) {
        this.LJIILJJIL = c0dbp;
    }

    public final void LJIIJJI(Promotion promotion) {
        this.LJIIJJI = promotion;
    }

    public final void LJIIL(Integer num) {
        this.LIZ = num;
    }
}
