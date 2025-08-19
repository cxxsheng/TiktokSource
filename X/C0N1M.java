package X;

import Y.ACListenerS51S0100000_14;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.shopping.mall.homepage.card.common.ECRoundedFrameLayout;
import com.bytedance.android.shopping.mall.homepage.card.flexible.ECMallFlexibleNativeCard;
import com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.NegFeedBackComponent;
import com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.WindVaneComponent;
import com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponent;
import com.bytedance.android.shopping.mall.homepage.card.flexible.model.AdData;
import com.bytedance.android.shopping.mall.homepage.card.flexible.model.FlexibleNativeCardData;
import com.bytedance.android.shopping.mall.homepage.card.flexible.model.ProductSpecialData;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N1M, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N1M extends ECMallFlexibleNativeCard {
    public static final /* synthetic */ int E = 0;
    public final ViewGroup A;
    public final C588810MwO B;
    public boolean C;
    public long D;

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onShow() {
        super.onShow();
        this.D = System.currentTimeMillis();
        q2();
        this.C = true;
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onHide() {
        super.onHide();
        r2("feed_ad_show_over");
        this.D = System.currentTimeMillis();
        this.C = false;
    }

    public final void q2() {
        if (this.y) {
            C591790N2w.LIZ(this, "feed_ad_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_ad_product_card", 1)));
        }
    }

    @Override // com.bytedance.android.shopping.mall.homepage.card.flexible.ECMallFlexibleNativeCard
    public final void m2() {
        View view;
        boolean zAreEqual;
        ViewGroup viewGroup;
        ProductSpecialData specialData;
        AdData ad;
        View view2;
        C0N1O c0n1o = (C0N1O) ((LinkedHashMap) this.u).get("main_container");
        if (c0n1o != null && (view2 = c0n1o.getView()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS51S0100000_14(this, 15));
        }
        FlexibleNativeCardData flexibleNativeCardData = this.f7171t;
        if (flexibleNativeCardData != null) {
            C0N1O c0n1o2 = this.s;
            if (c0n1o2 != null && (view = c0n1o2.getView()) != null) {
                FlexibleNativeCardData flexibleNativeCardData2 = this.f7171t;
                int i = 0;
                if (flexibleNativeCardData2 != null && (specialData = flexibleNativeCardData2.getSpecialData()) != null && (ad = specialData.getAd()) != null) {
                    zAreEqual = Intrinsics.areEqual(ad.getShowPot(), Boolean.TRUE);
                } else {
                    zAreEqual = false;
                }
                View view3 = null;
                for (View view4 : C589700Mxp.LIZJ(view)) {
                    if (Intrinsics.areEqual(view4.getTag(R.id.qgq), "ad_view")) {
                        view3 = view4;
                    }
                }
                if (view3 != null) {
                    if (!zAreEqual) {
                        i = 8;
                    }
                    view3.setVisibility(i);
                } else {
                    View view5 = new View(view.getContext());
                    view5.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                    view5.setTag(R.id.qgq, "ad_view");
                    ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
                    Double dValueOf = Double.valueOf(0.5d);
                    Context context = view.getContext();
                    eCDensityUtil.getClass();
                    int iLIZJ = ECDensityUtil.LIZJ(dValueOf, context, true);
                    int iLIZJ2 = ECDensityUtil.LIZJ(12, view.getContext(), true);
                    if (view instanceof LinearLayout) {
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iLIZJ, iLIZJ);
                        layoutParams.gravity = 8388613;
                        layoutParams.setMargins(0, 0, iLIZJ2, 0);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view5, layoutParams);
                    } else if (view instanceof FrameLayout) {
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iLIZJ, iLIZJ);
                        layoutParams2.gravity = 8388613;
                        layoutParams2.setMargins(0, 0, iLIZJ2, 0);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view5, layoutParams2);
                    }
                    if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                        viewGroup.addView(view5);
                    }
                }
            }
            Iterator it = ((LinkedHashMap) this.u).keySet().iterator();
            while (it.hasNext()) {
                C0N1O c0n1o3 = (C0N1O) ((LinkedHashMap) this.u).get(it.next());
                if (c0n1o3 instanceof NegFeedBackComponent) {
                    ((BaseComponent) c0n1o3).updateData(new NegFeedBackComponent.Companion.ProductNegFeedBackData(this, this.B.LIZJ));
                } else if (c0n1o3 instanceof WindVaneComponent) {
                    ((BaseComponent) c0n1o3).updateData(flexibleNativeCardData);
                } else if (c0n1o3 instanceof C0N1I) {
                    ((BaseComponent) c0n1o3).updateData(flexibleNativeCardData.getInstantRecommendData());
                }
            }
        }
        super.m2();
    }

    @Override // com.bytedance.android.shopping.mall.homepage.card.flexible.ECMallFlexibleNativeCard
    public final void l2(List<String> eventNames) {
        Intrinsics.checkNotNullParameter(eventNames, "eventNames");
        Iterator<T> it = eventNames.iterator();
        while (it.hasNext()) {
            r2((String) it.next());
        }
    }

    public final void r2(String str) {
        if (this.y) {
            C591790N2w.LIZ(this, str, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("duration", Long.valueOf(System.currentTimeMillis() - this.D)), TuplesKt.to("is_ad_product_card", 1L)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0N1M(ECRoundedFrameLayout parent, C588810MwO config) {
        super(parent, config);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(config, "config");
        this.A = parent;
        this.B = config;
        this.C = true;
        this.D = System.currentTimeMillis();
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onPageVisibleChange(boolean z, String source, String pageSource) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(pageSource, "pageSource");
        super.onPageVisibleChange(z, source, pageSource);
        if (z) {
            if (!this.C) {
                this.D = System.currentTimeMillis();
                q2();
                this.C = true;
                return;
            }
            return;
        }
        r2("feed_ad_show_over");
        this.D = System.currentTimeMillis();
        this.C = false;
    }
}
