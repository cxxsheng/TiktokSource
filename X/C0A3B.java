package X;

import com.bytedance.android.livesdk.livecommerce.model.AtmosphereData;
import com.bytedance.android.livesdk.livecommerce.model.AuctionAtmosphere;
import com.bytedance.android.livesdk.livecommerce.model.AuctionInfo;
import com.bytedance.android.livesdk.livecommerce.model.AuctionUpdateMessage;
import com.bytedance.android.livesdk.livecommerce.model.AuctionUser;
import com.bytedance.android.livesdk.livecommerce.model.CategoryInfo;
import com.bytedance.android.livesdk.livecommerce.model.CategoryRefreshMessage;
import com.bytedance.android.livesdk.livecommerce.model.CountdownAtmosphere;
import com.bytedance.android.livesdk.livecommerce.model.DigitalAtmosphere;
import com.bytedance.android.livesdk.livecommerce.model.ECV2AuctionInfo;
import com.bytedance.android.livesdk.livecommerce.model.ECV2AuctionSuccess;
import com.bytedance.android.livesdk.livecommerce.model.ECV2AuthorListRoomStatsData;
import com.bytedance.android.livesdk.livecommerce.model.ECV2AuthorOrderLimitInfo;
import com.bytedance.android.livesdk.livecommerce.model.ECV2BarrageBuyInfo;
import com.bytedance.android.livesdk.livecommerce.model.ECV2BidInfo;
import com.bytedance.android.livesdk.livecommerce.model.ECV2BrowseInfo;
import com.bytedance.android.livesdk.livecommerce.model.ECV2CouponActivityData;
import com.bytedance.android.livesdk.livecommerce.model.ECV2CouponInfo;
import com.bytedance.android.livesdk.livecommerce.model.ECV2CouponMeta;
import com.bytedance.android.livesdk.livecommerce.model.ECV2DelayParam;
import com.bytedance.android.livesdk.livecommerce.model.ECV2FilterSwitchChangeData;
import com.bytedance.android.livesdk.livecommerce.model.ECV2GMVData;
import com.bytedance.android.livesdk.livecommerce.model.ECV2HotAtmosphere;
import com.bytedance.android.livesdk.livecommerce.model.ECV2InteractionData;
import com.bytedance.android.livesdk.livecommerce.model.ECV2LotteryInfoList;
import com.bytedance.android.livesdk.livecommerce.model.ECV2PopMsgProductInfo;
import com.bytedance.android.livesdk.livecommerce.model.ECV2PopupInfo;
import com.bytedance.android.livesdk.livecommerce.model.ECV2ProductInfo;
import com.bytedance.android.livesdk.livecommerce.model.ECV2RedirectData;
import com.bytedance.android.livesdk.livecommerce.model.ECV2RedpackActivityInfo;
import com.bytedance.android.livesdk.livecommerce.model.ECV2RoomTagOfflineInfo;
import com.bytedance.android.livesdk.livecommerce.model.ECV2SkuInfo;
import com.bytedance.android.livesdk.livecommerce.model.ECV2TaskInfo;
import com.bytedance.android.livesdk.livecommerce.model.ECV2UpdatedCampaignInfo;
import com.bytedance.android.livesdk.livecommerce.model.ECV2UpdatedCommentaryVideoInfo;
import com.bytedance.android.livesdk.livecommerce.model.ECV2UpdatedCouponInfo;
import com.bytedance.android.livesdk.livecommerce.model.ECV2UpdatedGroupInfo;
import com.bytedance.android.livesdk.livecommerce.model.ECV2UpdatedProductInfo;
import com.bytedance.android.livesdk.livecommerce.model.ECV2UpdatedSkuInfo;
import com.bytedance.android.livesdk.livecommerce.model.ECV2WinLotteryAlert;
import com.bytedance.android.livesdk.livecommerce.model.ECV2WinLotteryInfo;
import com.bytedance.android.livesdk.livecommerce.model.EndTimeRefreshInfo;
import com.bytedance.android.livesdk.livecommerce.model.JumpUrl;
import com.bytedance.android.livesdk.livecommerce.model.LiveCommonMessage;
import com.bytedance.android.livesdk.livecommerce.model.LiveHighHeatMessage;
import com.bytedance.android.livesdk.livecommerce.model.LiveInteractionMessage;
import com.bytedance.android.livesdk.livecommerce.model.LiveMarketingMessage;
import com.bytedance.android.livesdk.livecommerce.model.LivePopMessage;
import com.bytedance.android.livesdk.livecommerce.model.LiveSellerMessage;
import com.bytedance.android.livesdk.livecommerce.model.ProductInfo;
import com.bytedance.android.livesdk.livecommerce.model.ProductRefreshMessage;
import com.bytedance.android.livesdk.livecommerce.model.ProductUpdateMessage;
import com.bytedance.android.livesdk.livecommerce.model.Request;
import com.bytedance.android.livesdk.livecommerce.model.RequestInfo;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0A3B, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A3B extends AbstractC21246917ya {
    public static final C09UO LJ;
    public static final C0A3B LJFF = new C0A3B();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{AuctionUpdateMessage.class, EndTimeRefreshInfo.class, ECV2AuctionInfo.class, ECV2AuctionInfo.ECV2AuctionUserInfo.class, ECV2AuctionInfo.ECV2AuctionIncrPrice.class, ECV2AuctionInfo.ECV2AuctionImg.class, ECV2AuctionSuccess.class, ECV2AuthorListRoomStatsData.class, ECV2AuthorOrderLimitInfo.class, ECV2AuthorOrderLimitInfo.ICON.class, ECV2BarrageBuyInfo.class, ECV2BidInfo.class, ECV2BrowseInfo.class, ECV2CouponActivityData.class, ECV2CouponInfo.class, ECV2CouponMeta.class, ECV2DelayParam.class, ECV2FilterSwitchChangeData.class, ECV2FilterSwitchChangeData.UpIcon.class, ECV2GMVData.class, ECV2HotAtmosphere.class, ECV2InteractionData.class, ECV2InteractionData.InteractionContent.class, ECV2InteractionData.InteractionContentCheck.class, ECV2InteractionData.InteractionElement.class, ECV2InteractionData.InteractionAvatar.class, ECV2InteractionData.MessageProduct.class, ECV2InteractionData.ProductCover.class, ECV2InteractionData.ListTopInteractionRow.class, ECV2InteractionData.ListAction.class, ECV2InteractionData.BizActionMeta.class, ECV2InteractionData.JumpActionMeta.class, ECV2InteractionData.ElementText.class, ECV2InteractionData.ElementBlank.class, ECV2InteractionData.ElementAvatar.class, ECV2InteractionData.UrlImage.class, ECV2InteractionData.ElementImage.class, ECV2InteractionData.ElementImageBubble.class, ECV2InteractionData.ElementLoopText.class, ECV2LotteryInfoList.class, ECV2PopMsgProductInfo.class, ECV2PopupInfo.class, JumpUrl.class, ECV2ProductInfo.class, ECV2RedirectData.class, ECV2RedpackActivityInfo.class, ECV2RoomTagOfflineInfo.class, ECV2SkuInfo.class, ECV2TaskInfo.class, ECV2UpdatedCampaignInfo.class, ECV2UpdatedCommentaryVideoInfo.class, ECV2UpdatedCouponInfo.class, ECV2UpdatedGroupInfo.class, ECV2UpdatedProductInfo.class, ECV2UpdatedSkuInfo.class, ECV2WinLotteryAlert.class, ECV2WinLotteryInfo.class, C2575009wH.class, LiveCommonMessage.class, LiveHighHeatMessage.class, LiveInteractionMessage.class, LiveMarketingMessage.class, LivePopMessage.class, LiveSellerMessage.class, C2574909wG.class, CategoryRefreshMessage.class, CategoryInfo.class, C2575209wJ.class, ProductRefreshMessage.class, RequestInfo.class, Request.class, ProductInfo.class, AuctionInfo.class, AuctionUser.class, AuctionAtmosphere.class, CountdownAtmosphere.class, DigitalAtmosphere.class, AtmosphereData.class, ProductUpdateMessage.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"live.AuctionUpdateMessage", "live.AuctionUpdateMessage.EndTimeRefreshInfo", "live.AuctionInfo", "live.CurrentUserInfo", "live.IncrPriceList", "live.Img", "live.AuctionSuccess", "live.StatsData", "live.AuthorOrderLimitInfo", "live.ICON", "live.BarrageBuyInfo", "live.BidInfo", "live.BrowseInfo", "live.CouponActivityInfoMessage", "live.CouponInfo", "live.CouponMetaInfoMessage", "live.DelayParam", "live.FilterSwitchChangeData", "live.UpIcon", "live.GMVData", "live.HotAtmosphere", "live.InteractionData", "live.InteractionContent", "live.InteractionContentCheck", "live.InteractionElement", "live.InteractionAvatar", "live.MessageProduct", "live.ProductCover", "live.ListTopInteractionRow", "live.ListAction", "live.BizActionMeta", "live.JumpActionMeta", "live.ElementText", "live.ElementBlank", "live.ElementAvatar", "live.UrlImage", "live.ElementImage", "live.ElementImageBubble", "live.ElementLoopText", "live.LotteryInfoList", "live.PopProductInfo", "live.PopupInfo", "live.JumpUrl", "live.ProductInfo", "live.RedirectData", "live.RedpackActivityInfo", "live.RoomTagOfflineInfo", "live.SkuInfo", "live.TaskInfo", "live.UpdatedCampaignInfo", "live.UpdatedCommentaryVideoInfo", "live.UpdatedCouponInfo", "live.UpdatedGroupInfo", "live.UpdatedProductInfo", "live.UpdatedSkuInfo", "live.WinLotteryAlert", "live.WinLotteryInfo", "live.AuthorConnectMessage", "live.LiveCommonMessage", "live.LiveHighHeatMessage", "live.LiveInteractionMessage", "live.LiveMarketingMessage", "live.LivePopMessage", "live.LiveSellerMessage", "live.LiveTargetFlashMessage", "live.CategoryRefreshMessage", "live.CategoryRefreshMessage.CategoryInfo", "live.ProductListRefreshMessage", "live.ProductRefreshMessage", "live.ProductRefreshMessage.RequestInfo", "live.ProductRefreshMessage.RequestInfo.Request", "live.ProductRefreshMessage.ProductInfo", "live.ProductRefreshMessage.AuctionInfo", "live.ProductRefreshMessage.AuctionInfo.AuctionUser", "live.AuctionAtmosphere", "live.CountdownAtmosphere", "live.DigitalAtmosphere", "live.AtmosphereData", "live.ProductUpdateMessage"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.09UO] */
    static {
        final int i = 0;
        LJ = new AbstractC21247017yb(i) { // from class: X.09UO
            @Override // X.AbstractC21247017yb
            public final AbstractC21246917ya LIZ() {
                return C0A3B.LJFF;
            }
        };
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        EndTimeRefreshInfo.Companion.getClass();
        ECV2AuctionInfo.Companion.getClass();
        ECV2AuctionInfo.ECV2AuctionUserInfo.Companion.getClass();
        ECV2AuctionInfo.ECV2AuctionIncrPrice.Companion.getClass();
        ECV2AuctionInfo.ECV2AuctionImg.Companion.getClass();
        ECV2AuctionSuccess.Companion.getClass();
        ECV2AuthorListRoomStatsData.Companion.getClass();
        ECV2AuthorOrderLimitInfo.Companion.getClass();
        ECV2AuthorOrderLimitInfo.ICON.Companion.getClass();
        ECV2BarrageBuyInfo.Companion.getClass();
        ECV2BidInfo.Companion.getClass();
        ECV2BrowseInfo.Companion.getClass();
        ECV2CouponActivityData.Companion.getClass();
        ECV2CouponInfo.Companion.getClass();
        ECV2CouponMeta.Companion.getClass();
        ECV2DelayParam.Companion.getClass();
        ECV2FilterSwitchChangeData.Companion.getClass();
        ECV2FilterSwitchChangeData.UpIcon.Companion.getClass();
        ECV2GMVData.Companion.getClass();
        ECV2HotAtmosphere.Companion.getClass();
        ECV2InteractionData.Companion.getClass();
        ECV2InteractionData.InteractionContent.Companion.getClass();
        ECV2InteractionData.InteractionContentCheck.Companion.getClass();
        ECV2InteractionData.InteractionElement.Companion.getClass();
        ECV2InteractionData.InteractionAvatar.Companion.getClass();
        ECV2InteractionData.MessageProduct.Companion.getClass();
        ECV2InteractionData.ProductCover.Companion.getClass();
        ECV2InteractionData.ListTopInteractionRow.Companion.getClass();
        ECV2InteractionData.ListAction.Companion.getClass();
        ECV2InteractionData.BizActionMeta.Companion.getClass();
        ECV2InteractionData.JumpActionMeta.Companion.getClass();
        ECV2InteractionData.ElementText.Companion.getClass();
        ECV2InteractionData.ElementBlank.Companion.getClass();
        ECV2InteractionData.ElementAvatar.Companion.getClass();
        ECV2InteractionData.UrlImage.Companion.getClass();
        ECV2InteractionData.ElementImage.Companion.getClass();
        ECV2InteractionData.ElementImageBubble.Companion.getClass();
        ECV2InteractionData.ElementLoopText.Companion.getClass();
        ECV2LotteryInfoList.Companion.getClass();
        ECV2PopMsgProductInfo.Companion.getClass();
        ECV2PopupInfo.Companion.getClass();
        JumpUrl.Companion.getClass();
        ECV2ProductInfo.Companion.getClass();
        ECV2RedirectData.Companion.getClass();
        ECV2RedpackActivityInfo.Companion.getClass();
        ECV2RoomTagOfflineInfo.Companion.getClass();
        ECV2SkuInfo.Companion.getClass();
        ECV2TaskInfo.Companion.getClass();
        ECV2UpdatedCampaignInfo.Companion.getClass();
        ECV2UpdatedCommentaryVideoInfo.Companion.getClass();
        ECV2UpdatedCouponInfo.Companion.getClass();
        ECV2UpdatedGroupInfo.Companion.getClass();
        ECV2UpdatedProductInfo.Companion.getClass();
        ECV2UpdatedSkuInfo.Companion.getClass();
        ECV2WinLotteryAlert.Companion.getClass();
        ECV2WinLotteryInfo.Companion.getClass();
        CategoryInfo.Companion.getClass();
        RequestInfo.Companion.getClass();
        Request.Companion.getClass();
        ProductInfo.Companion.getClass();
        AuctionInfo.Companion.getClass();
        AuctionUser.Companion.getClass();
        AuctionAtmosphere.Companion.getClass();
        CountdownAtmosphere.Companion.getClass();
        DigitalAtmosphere.Companion.getClass();
        AtmosphereData.Companion.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(AuctionUpdateMessage.class, AuctionUpdateMessage.i), TuplesKt.to(EndTimeRefreshInfo.class, EndTimeRefreshInfo.META), TuplesKt.to(ECV2AuctionInfo.class, ECV2AuctionInfo.META), TuplesKt.to(ECV2AuctionInfo.ECV2AuctionUserInfo.class, ECV2AuctionInfo.ECV2AuctionUserInfo.META), TuplesKt.to(ECV2AuctionInfo.ECV2AuctionIncrPrice.class, ECV2AuctionInfo.ECV2AuctionIncrPrice.META), TuplesKt.to(ECV2AuctionInfo.ECV2AuctionImg.class, ECV2AuctionInfo.ECV2AuctionImg.META), TuplesKt.to(ECV2AuctionSuccess.class, ECV2AuctionSuccess.META), TuplesKt.to(ECV2AuthorListRoomStatsData.class, ECV2AuthorListRoomStatsData.META), TuplesKt.to(ECV2AuthorOrderLimitInfo.class, ECV2AuthorOrderLimitInfo.META), TuplesKt.to(ECV2AuthorOrderLimitInfo.ICON.class, ECV2AuthorOrderLimitInfo.ICON.META), TuplesKt.to(ECV2BarrageBuyInfo.class, ECV2BarrageBuyInfo.META), TuplesKt.to(ECV2BidInfo.class, ECV2BidInfo.META), TuplesKt.to(ECV2BrowseInfo.class, ECV2BrowseInfo.META), TuplesKt.to(ECV2CouponActivityData.class, ECV2CouponActivityData.META), TuplesKt.to(ECV2CouponInfo.class, ECV2CouponInfo.META), TuplesKt.to(ECV2CouponMeta.class, ECV2CouponMeta.META), TuplesKt.to(ECV2DelayParam.class, ECV2DelayParam.META), TuplesKt.to(ECV2FilterSwitchChangeData.class, ECV2FilterSwitchChangeData.META), TuplesKt.to(ECV2FilterSwitchChangeData.UpIcon.class, ECV2FilterSwitchChangeData.UpIcon.META), TuplesKt.to(ECV2GMVData.class, ECV2GMVData.META), TuplesKt.to(ECV2HotAtmosphere.class, ECV2HotAtmosphere.META), TuplesKt.to(ECV2InteractionData.class, ECV2InteractionData.META), TuplesKt.to(ECV2InteractionData.InteractionContent.class, ECV2InteractionData.InteractionContent.META), TuplesKt.to(ECV2InteractionData.InteractionContentCheck.class, ECV2InteractionData.InteractionContentCheck.META), TuplesKt.to(ECV2InteractionData.InteractionElement.class, ECV2InteractionData.InteractionElement.META), TuplesKt.to(ECV2InteractionData.InteractionAvatar.class, ECV2InteractionData.InteractionAvatar.META), TuplesKt.to(ECV2InteractionData.MessageProduct.class, ECV2InteractionData.MessageProduct.META), TuplesKt.to(ECV2InteractionData.ProductCover.class, ECV2InteractionData.ProductCover.META), TuplesKt.to(ECV2InteractionData.ListTopInteractionRow.class, ECV2InteractionData.ListTopInteractionRow.META), TuplesKt.to(ECV2InteractionData.ListAction.class, ECV2InteractionData.ListAction.META), TuplesKt.to(ECV2InteractionData.BizActionMeta.class, ECV2InteractionData.BizActionMeta.META), TuplesKt.to(ECV2InteractionData.JumpActionMeta.class, ECV2InteractionData.JumpActionMeta.META), TuplesKt.to(ECV2InteractionData.ElementText.class, ECV2InteractionData.ElementText.META), TuplesKt.to(ECV2InteractionData.ElementBlank.class, ECV2InteractionData.ElementBlank.META), TuplesKt.to(ECV2InteractionData.ElementAvatar.class, ECV2InteractionData.ElementAvatar.META), TuplesKt.to(ECV2InteractionData.UrlImage.class, ECV2InteractionData.UrlImage.META), TuplesKt.to(ECV2InteractionData.ElementImage.class, ECV2InteractionData.ElementImage.META), TuplesKt.to(ECV2InteractionData.ElementImageBubble.class, ECV2InteractionData.ElementImageBubble.META), TuplesKt.to(ECV2InteractionData.ElementLoopText.class, ECV2InteractionData.ElementLoopText.META), TuplesKt.to(ECV2LotteryInfoList.class, ECV2LotteryInfoList.META), TuplesKt.to(ECV2PopMsgProductInfo.class, ECV2PopMsgProductInfo.META), TuplesKt.to(ECV2PopupInfo.class, ECV2PopupInfo.META), TuplesKt.to(JumpUrl.class, JumpUrl.META), TuplesKt.to(ECV2ProductInfo.class, ECV2ProductInfo.META), TuplesKt.to(ECV2RedirectData.class, ECV2RedirectData.META), TuplesKt.to(ECV2RedpackActivityInfo.class, ECV2RedpackActivityInfo.META), TuplesKt.to(ECV2RoomTagOfflineInfo.class, ECV2RoomTagOfflineInfo.META), TuplesKt.to(ECV2SkuInfo.class, ECV2SkuInfo.META), TuplesKt.to(ECV2TaskInfo.class, ECV2TaskInfo.META), TuplesKt.to(ECV2UpdatedCampaignInfo.class, ECV2UpdatedCampaignInfo.META), TuplesKt.to(ECV2UpdatedCommentaryVideoInfo.class, ECV2UpdatedCommentaryVideoInfo.META), TuplesKt.to(ECV2UpdatedCouponInfo.class, ECV2UpdatedCouponInfo.META), TuplesKt.to(ECV2UpdatedGroupInfo.class, ECV2UpdatedGroupInfo.META), TuplesKt.to(ECV2UpdatedProductInfo.class, ECV2UpdatedProductInfo.META), TuplesKt.to(ECV2UpdatedSkuInfo.class, ECV2UpdatedSkuInfo.META), TuplesKt.to(ECV2WinLotteryAlert.class, ECV2WinLotteryAlert.META), TuplesKt.to(ECV2WinLotteryInfo.class, ECV2WinLotteryInfo.META), TuplesKt.to(C2575009wH.class, C2575009wH.f), TuplesKt.to(LiveCommonMessage.class, LiveCommonMessage.h), TuplesKt.to(LiveHighHeatMessage.class, LiveHighHeatMessage.e), TuplesKt.to(LiveInteractionMessage.class, LiveInteractionMessage.f), TuplesKt.to(LiveMarketingMessage.class, LiveMarketingMessage.l), TuplesKt.to(LivePopMessage.class, LivePopMessage.h), TuplesKt.to(LiveSellerMessage.class, LiveSellerMessage.g), TuplesKt.to(C2574909wG.class, C2574909wG.f), TuplesKt.to(CategoryRefreshMessage.class, CategoryRefreshMessage.f), TuplesKt.to(CategoryInfo.class, CategoryInfo.META), TuplesKt.to(C2575209wJ.class, C2575209wJ.e), TuplesKt.to(ProductRefreshMessage.class, ProductRefreshMessage.f6824m), TuplesKt.to(RequestInfo.class, RequestInfo.META), TuplesKt.to(Request.class, Request.META), TuplesKt.to(ProductInfo.class, ProductInfo.META), TuplesKt.to(AuctionInfo.class, AuctionInfo.META), TuplesKt.to(AuctionUser.class, AuctionUser.META), TuplesKt.to(AuctionAtmosphere.class, AuctionAtmosphere.META), TuplesKt.to(CountdownAtmosphere.class, CountdownAtmosphere.META), TuplesKt.to(DigitalAtmosphere.class, DigitalAtmosphere.META), TuplesKt.to(AtmosphereData.class, AtmosphereData.META), TuplesKt.to(ProductUpdateMessage.class, ProductUpdateMessage.q));
    }
}
