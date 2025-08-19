package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.bst.api.BstItemBuilder;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.bst.api.IBstReporter;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DCL, reason: invalid class name */
/* loaded from: classes53.dex */
public class C0DCL extends FrameLayout {
    public C0DE8 a;
    public Promotion b;
    public Integer c;
    public final Set<String> d;

    public final C0DE8 getAnchorInflowFeedItem() {
        return this.a;
    }

    public final Integer getPos() {
        return this.c;
    }

    public final Promotion getPromotion() {
        return this.b;
    }

    private final String getBtmIdForProduct() {
        String productBtm = getProductBtm();
        if (productBtm == null) {
            return null;
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(productBtm, null);
        btmItemBuilder.withView(this);
        return btmSDK.obtainEventBtmParams(btmItemBuilder.build());
    }

    private final String getProductBtm() {
        C0DHV c0dhvLJIIIIZZ;
        Integer numValueOf;
        C0DE8 c0de8 = this.a;
        if (c0de8 != null && (c0dhvLJIIIIZZ = c0de8.LJIIIIZZ()) != null && (numValueOf = Integer.valueOf(c0dhvLJIIIIZZ.LJIIZILJ())) != null) {
            if (numValueOf.intValue() == 1) {
                return "a1.b7365.c87897.d116400";
            }
            if (numValueOf.intValue() != 7 && numValueOf.intValue() != 9) {
                if (numValueOf.intValue() == 12) {
                    return "a1.b7365.c870003.d993139";
                }
            } else {
                return "a1.b7365.c2695.d3104";
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        Promotion promotion;
        PromotionProductStruct promotionInfo;
        PromotionProductBaseStruct baseInfo;
        String productId;
        super.onAttachedToWindow();
        C0DE8 c0de8 = this.a;
        if (c0de8 == null) {
            return;
        }
        C0DHV c0dhvLJIIIIZZ = c0de8.LJIIIIZZ();
        if ((c0dhvLJIIIIZZ != null && c0dhvLJIIIIZZ.LJIIZILJ() == 1) || (promotion = this.b) == null || (promotionInfo = promotion.getPromotionInfo()) == null || (baseInfo = promotionInfo.getBaseInfo()) == null || (productId = baseInfo.getProductId()) == null || this.d.contains(productId)) {
            return;
        }
        this.d.add(productId);
        BtmModel btmModel = new BtmModel();
        String productBtm = getProductBtm();
        String str = "";
        if (productBtm == null) {
            productBtm = "";
        }
        btmModel.setBtm(productBtm);
        PageFinder pageFinderVia = PageFinder.via((View) this);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        btmModel.setPageFinder(pageFinderVia);
        final C0DE8 c0de82 = this.a;
        final Promotion promotion2 = this.b;
        if (C0DCR.LIZIZ()) {
            String btm = btmModel.getBtm();
            BstItemBuilder bstItemBuilder = new BstItemBuilder(this);
            bstItemBuilder.setEvent("show_product");
            bstItemBuilder.setRuleKey("like_shopping");
            bstItemBuilder.setUniqueKey(promotion2);
            if (btm != null) {
                str = btm;
            }
            bstItemBuilder.setBtm(str);
            bstItemBuilder.setReporter(new IBstReporter() { // from class: X.0DCM
                @Override // com.bytedance.android.bst.api.IBstReporter
                public final void report(String eventName, Map<Object, ? extends Object> params) {
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    Intrinsics.checkNotNullParameter(params, "params");
                    FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
                    Context context = this.getContext();
                    C0DE8 c0de83 = c0de82;
                    Promotion promotion3 = promotion2;
                    Map mapLIZIZ = C0DFV.LIZIZ(params);
                    feedProductEventTracker.getClass();
                    FeedProductEventTracker.LJJJJIZL(context, c0de83, promotion3, null, mapLIZIZ);
                }
            });
            BstSDK.INSTANCE.autoShowTrack(bstItemBuilder.build());
            return;
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(btmModel.getBtm(), Boolean.FALSE);
        btmItemBuilder.withPageFinder(btmModel.getPageFinder());
        String strCreateBtmId = btmSDK.createBtmId(btmItemBuilder.build());
        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
        Context context = getContext();
        feedProductEventTracker.getClass();
        FeedProductEventTracker.LJJJJIZL(context, c0de82, promotion2, strCreateBtmId, null);
    }

    public final void setAnchorInflowFeedItem(C0DE8 c0de8) {
        this.a = c0de8;
    }

    public final void setPos(Integer num) {
        this.c = num;
    }

    public final void setPromotion(Promotion promotion) {
        this.b = promotion;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.res8.v.BasePanelView", "com_bytedance_android_shopping_feed_resourcecard_view_BasePanelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void LIZ(C0DE8 anchorInflowFeedItem, int i) {
        Promotion promotion;
        C0DCO c0dcoLJIIJJI;
        List<Promotion> listLJII;
        Intrinsics.checkNotNullParameter(anchorInflowFeedItem, "anchorInflowFeedItem");
        this.a = anchorInflowFeedItem;
        C0DHV c0dhvLJIIIIZZ = anchorInflowFeedItem.LJIIIIZZ();
        if (c0dhvLJIIIIZZ != null && (c0dcoLJIIJJI = c0dhvLJIIIIZZ.LJIIJJI()) != null && (listLJII = c0dcoLJIIJJI.LJII()) != null) {
            promotion = (Promotion) CollectionsKt___CollectionsKt.getOrNull(listLJII, i);
        } else {
            promotion = null;
        }
        this.b = promotion;
        this.c = Integer.valueOf(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DCL(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = new LinkedHashSet();
    }
}
