package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.shopfeed.list.AbsShopFeedLynxCardView;
import com.bytedance.android.shopping.store.shopfeed.list.ShopFeedItemCard;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NK3, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NK3 extends AbsShopFeedLynxCardView {
    public double e;

    public final double getShowPercent() {
        return this.e;
    }

    public final void setShowPercent(double d) {
        this.e = d;
    }

    @Override // com.bytedance.android.shopping.store.shopfeed.list.AbsShopFeedLynxCardView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.shopfeed.lis.ShopFlowLynxCardView", "com_bytedance_android_shopping_store_shopfeed_list_ShopFlowLynxCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NK3(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        int screenHeight = (ScreenUtils.getScreenHeight(context) * 9) / 10;
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0e47, this, true);
        setLoadingImageView((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x8k));
        setLynxContainer((FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x8l));
        ImageView loadingImageView = getLoadingImageView();
        if (loadingImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(loadingImageView, new FrameLayout.LayoutParams(-1, screenHeight));
        }
    }

    @Override // com.bytedance.android.shopping.store.shopfeed.list.AbsShopFeedLynxCardView
    public final Map LIZIZ(ShopFeedItemCard card, String passThroughParams, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(passThroughParams, "passThroughParams");
        if (ScreenUtils.getScreenHeight2Dp() < 790) {
            i = 3;
        } else {
            i = 4;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("product_num", String.valueOf(i));
        linkedHashMap.put("is_top", Integer.valueOf(z ? 1 : 0));
        return linkedHashMap;
    }
}
