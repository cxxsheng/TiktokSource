package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.feed.widget.FlowTinyProductView;
import com.bytedance.android.shopping.product.flow.view.bottom.ProductFlowCardBuyButton;
import com.bytedance.android.shopping.sameproduct.model.SameProductPageParams;
import com.bytedance.android.shopping.sameproduct.viewmodel.SameProductViewModel;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DAx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C339080DAx extends AbstractC339060DAv<PromotionProductStruct> implements C0D91 {
    public C0DE8 g;

    @Override // X.AbstractC339060DAv, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder
    public final void onDestroy() {
        FlowTinyProductView flowTinyProductView;
        Disposable disposable;
        super.onDestroy();
        View view = this.itemView;
        if ((view instanceof FlowTinyProductView) && (flowTinyProductView = (FlowTinyProductView) view) != null && (disposable = flowTinyProductView.c.c) != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder, com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder
    public final void attachToWindow() {
        String productId;
        String mainProductRecommendInfo;
        String mainProductRequestId;
        String promotionId;
        PromotionProductStruct promotionInfo;
        PromotionProductBaseStruct baseInfo;
        PromotionProductStruct promotionInfo2;
        PromotionProductBaseStruct baseInfo2;
        PromotionProductStruct promotionInfo3;
        PromotionProductBaseStruct baseInfo3;
        super.attachToWindow();
        Context context = this.itemView.getContext();
        SameProductViewModel viewModel = i2();
        C0DE8 c0de8LIZJ = C0DBO.LIZJ((PromotionProductStruct) getItem());
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Promotion promotionLJFF = c0de8LIZJ.LJFF();
        if (promotionLJFF == null || (promotionInfo3 = promotionLJFF.getPromotionInfo()) == null || (baseInfo3 = promotionInfo3.getBaseInfo()) == null || (productId = baseInfo3.getProductId()) == null) {
            productId = "";
        }
        if (!viewModel.n.contains(productId)) {
            viewModel.n.add(productId);
            C340700DHd c340700DHd = new C340700DHd();
            SameProductPageParams sameProductPageParams = viewModel.b;
            Integer promotionSource = null;
            if (sameProductPageParams != null) {
                mainProductRecommendInfo = sameProductPageParams.getMainProductRecommendInfo();
            } else {
                mainProductRecommendInfo = null;
            }
            c340700DHd.f1496t = mainProductRecommendInfo;
            SameProductPageParams sameProductPageParams2 = viewModel.b;
            if (sameProductPageParams2 != null) {
                mainProductRequestId = sameProductPageParams2.getMainProductRequestId();
            } else {
                mainProductRequestId = null;
            }
            c340700DHd.u = mainProductRequestId;
            c340700DHd.p = Integer.valueOf(c0de8LIZJ.LJIL).toString();
            c340700DHd.l = productId;
            Promotion promotionLJFF2 = c0de8LIZJ.LJFF();
            if (promotionLJFF2 != null && (promotionInfo2 = promotionLJFF2.getPromotionInfo()) != null && (baseInfo2 = promotionInfo2.getBaseInfo()) != null) {
                promotionId = baseInfo2.getPromotionId();
            } else {
                promotionId = null;
            }
            c340700DHd.c = promotionId;
            Promotion promotionLJFF3 = c0de8LIZJ.LJFF();
            if (promotionLJFF3 != null && (promotionInfo = promotionLJFF3.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null) {
                promotionSource = baseInfo.getPromotionSource();
            }
            c340700DHd.d = String.valueOf(promotionSource);
            C339100DAz.LIZLLL(c340700DHd, context);
        }
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(Object obj) {
        FlowTinyProductView flowTinyProductView;
        ProductFlowCardBuyButton buyButton;
        FlowTinyProductView flowTinyProductView2;
        PromotionProductStruct item = (PromotionProductStruct) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        C0DE8 c0de8LIZJ = C0DBO.LIZJ(item);
        this.g = c0de8LIZJ;
        this.c = c0de8LIZJ;
        c0de8LIZJ.LJIL = getAdapterPosition();
        C0DE8 c0de8 = this.g;
        if (c0de8 != null) {
            View view = this.itemView;
            if ((view instanceof FlowTinyProductView) && (flowTinyProductView2 = (FlowTinyProductView) view) != null) {
                flowTinyProductView2.LIZIZ(c0de8);
            }
            View view2 = this.itemView;
            if ((view2 instanceof FlowTinyProductView) && (flowTinyProductView = (FlowTinyProductView) view2) != null && (buyButton = flowTinyProductView.getBuyButton()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(buyButton, new AbstractViewOnClickListenerC324150CgU() { // from class: X.0DB5
                    {
                        super(null, "bind_product_flow_card", 1);
                    }

                    @Override // X.AbstractViewOnClickListenerC324150CgU
                    public final void LIZ(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                        C339080DAx c339080DAx = this.g;
                        c339080DAx.e.invoke(c339080DAx.g, Integer.valueOf(c339080DAx.getAdapterPosition()), v);
                    }
                });
            }
            View view3 = this.itemView;
            if ((view3 instanceof FlowTinyProductView) && view3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new AbstractViewOnClickListenerC324150CgU() { // from class: X.0DB8
                    {
                        super(null, "bind_product_flow_card", 1);
                    }

                    @Override // X.AbstractViewOnClickListenerC324150CgU
                    public final void LIZ(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                        C339080DAx c339080DAx = this.g;
                        c339080DAx.f.invoke(Integer.valueOf(c339080DAx.getAdapterPosition()), v);
                    }
                });
            }
        }
    }

    @Override // X.AbstractC339060DAv
    public final void k2(View view) {
        String mainProductRecommendInfo;
        String mainProductRequestId;
        Integer numValueOf;
        String productId;
        String promotionId;
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        PromotionProductBaseStruct baseInfo;
        Promotion promotionLJFF2;
        PromotionProductStruct promotionInfo2;
        PromotionProductBaseStruct baseInfo2;
        Promotion promotionLJFF3;
        PromotionProductStruct promotionInfo3;
        PromotionProductBaseStruct baseInfo3;
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = this.itemView.getContext();
        SameProductViewModel viewModel = i2();
        C0DE8 c0de8 = this.c;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Integer promotionSource = null;
        C340730DHg c340730DHg = new C340730DHg(null);
        SameProductPageParams sameProductPageParams = viewModel.b;
        if (sameProductPageParams != null) {
            mainProductRecommendInfo = sameProductPageParams.getMainProductRecommendInfo();
        } else {
            mainProductRecommendInfo = null;
        }
        c340730DHg.F = mainProductRecommendInfo;
        SameProductPageParams sameProductPageParams2 = viewModel.b;
        if (sameProductPageParams2 != null) {
            mainProductRequestId = sameProductPageParams2.getMainProductRequestId();
        } else {
            mainProductRequestId = null;
        }
        c340730DHg.S = mainProductRequestId;
        if (c0de8 != null) {
            numValueOf = Integer.valueOf(c0de8.LJIL);
        } else {
            numValueOf = null;
        }
        c340730DHg.w = String.valueOf(numValueOf);
        if (c0de8 != null && (promotionLJFF3 = c0de8.LJFF()) != null && (promotionInfo3 = promotionLJFF3.getPromotionInfo()) != null && (baseInfo3 = promotionInfo3.getBaseInfo()) != null) {
            productId = baseInfo3.getProductId();
        } else {
            productId = null;
        }
        c340730DHg.f1492t = productId;
        if (c0de8 != null && (promotionLJFF2 = c0de8.LJFF()) != null && (promotionInfo2 = promotionLJFF2.getPromotionInfo()) != null && (baseInfo2 = promotionInfo2.getBaseInfo()) != null) {
            promotionId = baseInfo2.getPromotionId();
        } else {
            promotionId = null;
        }
        c340730DHg.c = promotionId;
        if (c0de8 != null && (promotionLJFF = c0de8.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null) {
            promotionSource = baseInfo.getPromotionSource();
        }
        c340730DHg.d = String.valueOf(promotionSource);
        C339100DAz.LIZLLL(c340730DHg, context);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01a6  */
    @Override // X.AbstractC339060DAv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(android.view.View r114) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C339080DAx.h2(android.view.View):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C339080DAx(ViewGroup viewGroup, Fragment fragment) {
        FlowTinyProductView flowTinyProductView;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super(new FlowTinyProductView(context, null, 6), fragment);
        View view = this.itemView;
        if ((view instanceof FlowTinyProductView) && (flowTinyProductView = (FlowTinyProductView) view) != null) {
            flowTinyProductView.setStyle(2);
        }
        C0D26 c0d26 = C291270BNa.g;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        c0d26.getClass();
        C0D26.LIZIZ(itemView, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b, new RecyclerView.LayoutParams(-1, -2));
    }
}
