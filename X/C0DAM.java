package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductAuthorEntriesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductShopEntryStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.view.ShopTitleView;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0DAM, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DAM extends FrameLayout {
    public static final /* synthetic */ int k = 0;
    public C340890DHw a;
    public final View b;
    public final ECDraweeView c;
    public final ECDraweeView d;
    public final TextView e;
    public final View f;
    public final View g;
    public final ShopTitleView h;
    public final View i;
    public C0DE8 j;

    public final void LIZ() {
        String enterFrom;
        String strLIZLLL;
        C0DHV c0dhvLJIIIIZZ;
        C0DCO c0dcoLJIIJJI;
        List<Promotion> listLJII;
        Promotion promotion;
        PromotionProductStruct promotionInfo;
        PromotionProductAuthorEntriesStruct entryInfo;
        PromotionProductShopEntryStruct shopEntry;
        String shopAuthorId;
        ProductFeedViewModel productFeedViewModel;
        AnchorV3Param anchorV3ParamAl1;
        String entranceInfo;
        JSONObject jSONObjectLJIJI;
        ProductFeedViewModel productFeedViewModel2;
        AnchorV3Param anchorV3ParamAl12;
        ECLogExtraData logExtraData;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b7365.c87897.d66964", Boolean.FALSE);
        btmItemBuilder.withView(this);
        String strCreateBtmId = btmSDK.createBtmId(btmItemBuilder.build());
        PageFinder pageFinderVia = PageFinder.via((View) this);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        String strOptString = null;
        String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken("c87897.d66964", pageFinderVia, null);
        C0DE8 c0de8 = this.j;
        if (c0de8 != null) {
            FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
            Boolean bool = Boolean.FALSE;
            feedProductEventTracker.getClass();
            FeedProductEventTracker.LJIIJJI(c0de8, "store_entrance", null, null, bool, null, strCreateBtmId);
        }
        C0D9I c0d9i = new C0D9I();
        c0d9i.c = "product_flow_page_store_card";
        C0DE8 c0de82 = this.j;
        String str = "";
        if (c0de82 == null || (productFeedViewModel2 = c0de82.LJIJ) == null || (anchorV3ParamAl12 = productFeedViewModel2.al1()) == null || (logExtraData = anchorV3ParamAl12.getLogExtraData()) == null || (enterFrom = logExtraData.getEnterFrom()) == null) {
            enterFrom = "";
        }
        c0d9i.e = enterFrom;
        C0DE8 c0de83 = this.j;
        if (c0de83 != null && (productFeedViewModel = c0de83.LJIJ) != null && (anchorV3ParamAl1 = productFeedViewModel.al1()) != null && (entranceInfo = anchorV3ParamAl1.getEntranceInfo()) != null && (jSONObjectLJIJI = C337620D5h.LJIJI(entranceInfo)) != null) {
            strOptString = jSONObjectLJIJI.optString("source_method", "");
        }
        c0d9i.f = strOptString;
        c0d9i.g = UGCMonitor.TYPE_VIDEO;
        c0d9i.a = "shop";
        C0DE8 c0de84 = this.j;
        if (c0de84 != null && (c0dhvLJIIIIZZ = c0de84.LJIIIIZZ()) != null && (c0dcoLJIIJJI = c0dhvLJIIIIZZ.LJIIJJI()) != null && (listLJII = c0dcoLJIIJJI.LJII()) != null && (promotion = (Promotion) CollectionsKt___CollectionsKt.firstOrNull((List) listLJII)) != null && (promotionInfo = promotion.getPromotionInfo()) != null && (entryInfo = promotionInfo.getEntryInfo()) != null && (shopEntry = entryInfo.getShopEntry()) != null && (shopAuthorId = shopEntry.getShopAuthorId()) != null) {
            str = shopAuthorId;
        }
        c0d9i.d = str;
        c0d9i.post(null, null);
        C340890DHw c340890DHw = this.a;
        if (c340890DHw != null && (strLIZLLL = c340890DHw.LIZLLL()) != null) {
            ECRouterService.INSTANCE.openSchema(getContext(), C0DA5.LIZ(C0DAK.LIZJ(this.j, strLIZLLL), strCreateJumpSourceBtmToken));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        String enterFrom;
        String strOptString;
        C0DHV c0dhvLJIIIIZZ;
        C0DCO c0dcoLJIIJJI;
        List<Promotion> listLJII;
        Promotion promotion;
        PromotionProductStruct promotionInfo;
        PromotionProductAuthorEntriesStruct entryInfo;
        PromotionProductShopEntryStruct shopEntry;
        String shopAuthorId;
        ProductFeedViewModel productFeedViewModel;
        AnchorV3Param anchorV3ParamAl1;
        String entranceInfo;
        JSONObject jSONObjectLJIJI;
        ProductFeedViewModel productFeedViewModel2;
        AnchorV3Param anchorV3ParamAl12;
        ECLogExtraData logExtraData;
        super.onAttachedToWindow();
        C0DAN c0dan = new C0DAN();
        c0dan.b = "product_flow_page_store_card";
        C0DE8 c0de8 = this.j;
        String str = "";
        if (c0de8 == null || (productFeedViewModel2 = c0de8.LJIJ) == null || (anchorV3ParamAl12 = productFeedViewModel2.al1()) == null || (logExtraData = anchorV3ParamAl12.getLogExtraData()) == null || (enterFrom = logExtraData.getEnterFrom()) == null) {
            enterFrom = "";
        }
        c0dan.d = enterFrom;
        C0DE8 c0de82 = this.j;
        if (c0de82 != null && (productFeedViewModel = c0de82.LJIJ) != null && (anchorV3ParamAl1 = productFeedViewModel.al1()) != null && (entranceInfo = anchorV3ParamAl1.getEntranceInfo()) != null && (jSONObjectLJIJI = C337620D5h.LJIJI(entranceInfo)) != null) {
            strOptString = jSONObjectLJIJI.optString("source_method", "");
        } else {
            strOptString = null;
        }
        c0dan.e = strOptString;
        c0dan.f = UGCMonitor.TYPE_VIDEO;
        c0dan.a = "shop";
        C0DE8 c0de83 = this.j;
        if (c0de83 != null && (c0dhvLJIIIIZZ = c0de83.LJIIIIZZ()) != null && (c0dcoLJIIJJI = c0dhvLJIIIIZZ.LJIIJJI()) != null && (listLJII = c0dcoLJIIJJI.LJII()) != null && (promotion = (Promotion) CollectionsKt___CollectionsKt.firstOrNull((List) listLJII)) != null && (promotionInfo = promotion.getPromotionInfo()) != null && (entryInfo = promotionInfo.getEntryInfo()) != null && (shopEntry = entryInfo.getShopEntry()) != null && (shopAuthorId = shopEntry.getShopAuthorId()) != null) {
            str = shopAuthorId;
        }
        c0dan.c = str;
        c0dan.post(null, null);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.res8.v.ShopNodeView", "com_bytedance_android_shopping_feed_resourcecard_view_ShopNodeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DAM(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0de3, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x9s);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x9u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ECDraweeView eCDraweeView = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.c = eCDraweeView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pbh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.h5e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o40);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.g00);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x_d_res_0x7f0a9e35);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        ShopTitleView shopTitleView = (ShopTitleView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.h = shopTitleView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x9r);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, new ACListenerS40S0100000_2(this, 873));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(shopTitleView, new ACListenerS40S0100000_2(this, 874));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 875));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(eCDraweeView, new ACListenerS40S0100000_2(this, 876));
    }
}
