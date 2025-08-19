package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.shopping.anchorv4.dto.ConfigModel;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.VO;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.log.VisibleLogManager;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.ComponentIDs;
import com.bytedance.android.shopping.utils.LargeFontModeUtil;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cjf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C326120Cjf extends C0D60<C0CZY> implements InterfaceC327120ClH {
    public final ViewGroup b;
    public final VisibleLogManager c;
    public final AnchorV4VM d;

    @Override // X.InterfaceC327120ClH
    public final void onScan() {
    }

    @Override // X.C0D60, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC327120ClH
    public final void onVisible() {
    }

    @Override // X.InterfaceC327120ClH
    public final View LJJIIZ() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    @Override // X.InterfaceC327120ClH
    public final int c0() {
        return C357840Dtj.LIZIZ(60);
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder
    public final void onDestroy() {
        C326160Cjj c326160Cjj;
        IECLiveHybridComponent iECLiveHybridComponent;
        super.onDestroy();
        View view = this.itemView;
        if ((view instanceof C326160Cjj) && (c326160Cjj = (C326160Cjj) view) != null && (iECLiveHybridComponent = c326160Cjj.b) != null) {
            iECLiveHybridComponent.release();
        }
    }

    public final void h2(Object obj) {
        C326160Cjj c326160Cjj;
        IECLiveHybridComponent iECLiveHybridComponent;
        View view = this.itemView;
        if ((view instanceof C326160Cjj) && (c326160Cjj = (C326160Cjj) view) != null && obj != null && (iECLiveHybridComponent = c326160Cjj.b) != null) {
            iECLiveHybridComponent.sendJsEvent("__updateData", obj);
        }
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(Object obj) {
        String componentId;
        VO vo;
        ConfigModel config;
        float fLIZ;
        float fLJFF;
        int dp;
        VO vo2;
        ConfigModel config2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C0CZY item = (C0CZY) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.lynx.AnchorV4LynxNodeView");
        ((C326160Cjj) view).LIZ(item, this.d);
        ComponentDTO componentDTO = item.f;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
        if (componentDTO != null) {
            componentId = componentDTO.getComponentId();
        } else {
            componentId = null;
        }
        if (!Intrinsics.areEqual(componentId, ComponentIDs.SHOP_COUPONS.getId()) && !Intrinsics.areEqual(componentId, ComponentIDs.SHOP_CONFIGURED_GOODS.getId())) {
            ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = C357840Dtj.LIZIZ(0);
                marginLayoutParams.bottomMargin = C357840Dtj.LIZIZ(0);
            } else {
                View view2 = this.itemView;
                ViewGroup.MarginLayoutParams marginLayoutParams3 = new ViewGroup.MarginLayoutParams(-1, -2);
                marginLayoutParams3.topMargin = C357840Dtj.LIZIZ(0);
                marginLayoutParams3.bottomMargin = C357840Dtj.LIZIZ(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams3);
            }
        } else {
            ViewGroup.LayoutParams layoutParams2 = this.itemView.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            }
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.topMargin = -C357840Dtj.LIZIZ(8);
                marginLayoutParams2.bottomMargin = C357840Dtj.LIZIZ(12);
            } else {
                View view3 = this.itemView;
                ViewGroup.MarginLayoutParams marginLayoutParams4 = new ViewGroup.MarginLayoutParams(-1, -2);
                marginLayoutParams4.topMargin = -C357840Dtj.LIZIZ(8);
                marginLayoutParams4.bottomMargin = C357840Dtj.LIZIZ(12);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, marginLayoutParams4);
            }
        }
        ComponentDTO componentDTO2 = item.f;
        if (componentDTO2 != null && (vo = componentDTO2.getVo()) != null && (config = vo.getConfig()) != null && config.getClientScale()) {
            ComponentDTO componentDTO3 = item.f;
            if (componentDTO3 != null && (vo2 = componentDTO3.getVo()) != null && (config2 = vo2.getConfig()) != null && config2.getFontScale()) {
                fLIZ = LargeFontModeUtil.LIZ();
            } else {
                fLIZ = 1.0f;
            }
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            CommonMeta commonMetaBl1 = this.d.bl1();
            if (commonMetaBl1 != null) {
                fLJFF = C328180Cmz.LJFF(commonMetaBl1);
            } else {
                fLJFF = 375.0f;
            }
            ViewGroup.LayoutParams layoutParams3 = itemView.getLayoutParams();
            if (fLIZ > 0.0f) {
                dp = (int) (ECDensityUtil.INSTANCE.getDp(Float.valueOf(fLJFF)) / fLIZ);
            } else {
                dp = ECDensityUtil.INSTANCE.getDp(Float.valueOf(fLJFF));
            }
            layoutParams3.width = dp;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemView, layoutParams3);
            float screenWidth = (ScreenUtils.getScreenWidth(itemView.getContext()) / fLJFF) * fLIZ;
            itemView.setPivotX(0.0f);
            itemView.setPivotY(0.0f);
            itemView.setScaleX(screenWidth);
            itemView.setScaleY(screenWidth);
        }
        VisibleLogManager.LIZ(this.c, this, item);
        this.d.bm1(new ALambdaS891S0100000_7(this, 267));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C326120Cjf(ViewGroup viewGroup, VisibleLogManager logManager, FragmentActivity context, AnchorV4VM viewModel) {
        super(new C326160Cjj(viewGroup.getContext(), viewModel.C2), true);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(logManager, "logManager");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.b = viewGroup;
        this.c = logManager;
        this.d = viewModel;
    }
}
