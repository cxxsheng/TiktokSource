package X;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Space;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.ICommerceInteractiveLayout;
import com.bytedance.android.shopping.api.ICommerceInteractiveListener;
import com.bytedance.android.shopping.api.ShowArea;
import com.bytedance.android.shopping.fullscreen.CommerceInteractiveHandler;
import com.bytedance.android.shopping.inflow.cardui.mixed.productcard.pricesale.MixedProductCardPriceView;
import com.bytedance.android.shopping.inflow.cardui.mixed.productcard.recreason.MixedProductCardRecReason;
import com.bytedance.android.shopping.inflow.cardui.mixed.productcard.title.MixedProductCardTitleView;
import com.bytedance.android.shopping.inflow.cardui.product.abilitybar.ProductCardAbilityAddCart;
import com.bytedance.android.shopping.inflow.cardui.product.abilitybar.ProductCardAbilityBar;
import com.bytedance.android.shopping.inflow.cardui.product.abilitybar.ProductCardAbilityBuyAndCart;
import com.bytedance.android.shopping.inflow.cardui.product.abilitybar.entry.ProductCardAbilityCollect;
import com.bytedance.android.shopping.inflow.cardui.product.abilitybar.entry.ProductCardAbilityComment;
import com.bytedance.android.shopping.inflow.cardui.product.abilitybar.entry.ProductCardAbilityShare;
import com.bytedance.android.shopping.inflow.cardui.product.abilitybar.entry.ProductCardAbilityShop;
import com.bytedance.android.shopping.inflow.common.utils.Contants$InflowType;
import com.bytedance.android.shopping.model.CommerceInteractiveLogData;
import com.bytedance.android.shopping.model.FeedCardProduct;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0DMb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C341980DMb extends FrameLayout implements ICommerceInteractiveLayout {
    public final MixedProductCardPriceView a;
    public final MixedProductCardTitleView b;
    public final MixedProductCardRecReason c;
    public final ProductCardAbilityBar d;
    public final CommerceInteractiveHandler e;

    @Override // com.bytedance.android.shopping.api.ICommerceInteractiveLayout
    public View getView() {
        return this;
    }

    public final ProductCardAbilityBar getAbilityBar() {
        return this.d;
    }

    public final MixedProductCardPriceView getPrice() {
        return this.a;
    }

    public final MixedProductCardRecReason getRecReason() {
        return this.c;
    }

    public final MixedProductCardTitleView getTitle() {
        return this.b;
    }

    @Override // com.bytedance.android.shopping.api.ICommerceInteractiveLayout
    public final void enterProductDetail() {
        CommerceInteractiveHandler commerceInteractiveHandler = this.e;
        commerceInteractiveHandler.getClass();
        commerceInteractiveHandler.LIZ(new ALambdaS838S0100000_7(commerceInteractiveHandler, 586));
    }

    @Override // com.bytedance.android.shopping.api.ICommerceInteractiveLayout
    public final void onViewSelected() {
        CommerceInteractiveHandler commerceInteractiveHandler = this.e;
        C0DMZ c0dmz = commerceInteractiveHandler.e;
        C0DMX c0dmx = new C0DMX(commerceInteractiveHandler.a, commerceInteractiveHandler.b);
        c0dmz.getClass();
        c0dmz.a = c0dmx;
    }

    @Override // com.bytedance.android.shopping.api.ICommerceInteractiveLayout
    public List<ShowArea> getShowAreaList() {
        ProductCardAbilityBuyAndCart abilityBuyAndCart;
        ProductCardAbilityAddCart abilityAddCart;
        ProductCardAbilityCollect abilityCollect;
        ProductCardAbilityShare abilityShare;
        ProductCardAbilityComment abilityComment;
        ProductCardAbilityShop abilityShop;
        CommerceInteractiveHandler commerceInteractiveHandler = this.e;
        commerceInteractiveHandler.getClass();
        ArrayList arrayList = new ArrayList();
        ProductCardAbilityBar productCardAbilityBar = commerceInteractiveHandler.c;
        if (productCardAbilityBar != null && (abilityShop = productCardAbilityBar.getAbilityShop()) != null && abilityShop.getVisibility() == 0) {
            arrayList.add(ShowArea.SHOP);
        }
        ProductCardAbilityBar productCardAbilityBar2 = commerceInteractiveHandler.c;
        if (productCardAbilityBar2 != null && (abilityComment = productCardAbilityBar2.getAbilityComment()) != null && abilityComment.getVisibility() == 0) {
            arrayList.add(ShowArea.COMMENT);
        }
        ProductCardAbilityBar productCardAbilityBar3 = commerceInteractiveHandler.c;
        if (productCardAbilityBar3 != null && (abilityShare = productCardAbilityBar3.getAbilityShare()) != null && abilityShare.getVisibility() == 0) {
            arrayList.add(ShowArea.SHARE);
        }
        ProductCardAbilityBar productCardAbilityBar4 = commerceInteractiveHandler.c;
        if (productCardAbilityBar4 != null && (abilityCollect = productCardAbilityBar4.getAbilityCollect()) != null && abilityCollect.getVisibility() == 0) {
            arrayList.add(ShowArea.COLLECT);
        }
        ProductCardAbilityBar productCardAbilityBar5 = commerceInteractiveHandler.c;
        if (productCardAbilityBar5 != null && (abilityBuyAndCart = productCardAbilityBar5.getAbilityBuyAndCart()) != null && (abilityAddCart = abilityBuyAndCart.getAbilityAddCart()) != null && abilityAddCart.getVisibility() == 0) {
            arrayList.add(ShowArea.ADD_CART);
        }
        return arrayList;
    }

    @Override // com.bytedance.android.shopping.api.ICommerceInteractiveLayout
    public void setListener(ICommerceInteractiveListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        CommerceInteractiveHandler commerceInteractiveHandler = this.e;
        commerceInteractiveHandler.getClass();
        commerceInteractiveHandler.f = listener;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ful5.CommerceInteractiveLayout", "com_bytedance_android_shopping_fullscreen_CommerceInteractiveLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.shopping.api.ICommerceInteractiveLayout
    public final void bindData(FeedCardProduct feedProduct, CommerceInteractiveLogData logData) {
        Intrinsics.checkNotNullParameter(feedProduct, "feedProduct");
        Intrinsics.checkNotNullParameter(logData, "logData");
        CommerceInteractiveHandler commerceInteractiveHandler = this.e;
        commerceInteractiveHandler.getClass();
        commerceInteractiveHandler.g = feedProduct;
        commerceInteractiveHandler.h = logData;
        PromotionProductStruct product = feedProduct.getProduct();
        if (product == null) {
            return;
        }
        C338820D9x c338820D9xLIZ = C338810D9w.LIZ(product);
        this.a.LIZ(c338820D9xLIZ, feedProduct.getDiscountContent());
        this.b.LIZ(product, c338820D9xLIZ);
        this.c.LIZ(feedProduct);
        this.d.LIZ(product, false, Contants$InflowType.MIXED_INFLOW_PRODUCT);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C341980DMb(Activity activity, Fragment fragment) throws Throwable {
        ViewGroup.LayoutParams layoutParams;
        super(activity, null, 0);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3426, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qgn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (MixedProductCardPriceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e0z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (MixedProductCardTitleView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.q_l_res_0x7f0a7268);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (MixedProductCardRecReason) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        ProductCardAbilityBar abilityBar = (ProductCardAbilityBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.d = abilityBar;
        CommerceInteractiveHandler commerceInteractiveHandler = new CommerceInteractiveHandler(activity, fragment);
        this.e = commerceInteractiveHandler;
        Intrinsics.checkNotNullParameter(abilityBar, "abilityBar");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(abilityBar.getAbilityShop(), commerceInteractiveHandler);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(abilityBar.getAbilityComment(), commerceInteractiveHandler);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(abilityBar.getAbilityShare(), commerceInteractiveHandler);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(abilityBar.getAbilityCollect(), commerceInteractiveHandler);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(abilityBar.getAbilityBuyAndCart().getAbilityBuy(), commerceInteractiveHandler);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(abilityBar.getAbilityBuyAndCart().getAbilityAddCart(), commerceInteractiveHandler);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, commerceInteractiveHandler);
        commerceInteractiveHandler.c = abilityBar;
        commerceInteractiveHandler.d = this;
        ProductCardAbilityBuyAndCart abilityBuyAndCart = abilityBar.getAbilityBuyAndCart();
        ProductCardAbilityAddCart abilityAddCart = abilityBuyAndCart != null ? abilityBuyAndCart.getAbilityAddCart() : null;
        int iLIZIZ = C357840Dtj.LIZIZ(48);
        if (abilityAddCart != null && (layoutParams = abilityAddCart.getLayoutParams()) != null) {
            layoutParams.width = iLIZIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(abilityAddCart, layoutParams);
        }
        ProductCardAbilityBuyAndCart abilityBuyAndCart2 = abilityBar.getAbilityBuyAndCart();
        if (abilityBuyAndCart2 != null) {
            TimonTransmit.android_view_View_post(abilityBuyAndCart2, new Runnable() { // from class: X.0DMc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup.LayoutParams layoutParams2;
                    int measuredWidth = this.a.getAbilityBar().getAbilityBuyAndCart().getMeasuredWidth();
                    if (measuredWidth > C357840Dtj.LIZIZ(136)) {
                        Space spaceEntries = this.a.getAbilityBar().getSpaceEntries();
                        int measuredWidth2 = (this.a.getAbilityBar().getSpaceEntries().getMeasuredWidth() + measuredWidth) - C357840Dtj.LIZIZ(136);
                        if (spaceEntries != null && (layoutParams2 = spaceEntries.getLayoutParams()) != null) {
                            layoutParams2.width = measuredWidth2;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(spaceEntries, layoutParams2);
                        }
                    }
                }
            });
        }
    }
}
