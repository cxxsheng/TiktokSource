package com.bytedance.android.ec.common.impl.sku.presenter;

import X.C348120De3;
import Y.ACListenerS17S0200000_3;
import Y.AObjectS147S0100000_7;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.android.ec.common.impl.sku.model.SkuInfoVO;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.utils.CarModelInfoHelper;
import com.bytedance.android.ec.core.utils.CarModelSelectInfo;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.RefreshSelectedCarModelEvent;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.sku.CarAdaptComponent;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes53.dex */
public final class CarModelPresenter extends QFragmentPresenter {
    public SkuViewModel a;
    public boolean b;
    public Function1<? super String, Unit> c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        CarModelInfoHelper carModelInfoHelper = CarModelInfoHelper.INSTANCE;
        ECLiveHybridUtil.unregisterJsEventSubscriber("updateSelectedCarModel", carModelInfoHelper.getJsEventSubscriber());
        carModelInfoHelper.clearCarData();
        EventBusWrapper.unregister(this);
        super.onUnBind();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCarModelUpdated(RefreshSelectedCarModelEvent event) {
        String id;
        Intrinsics.checkNotNullParameter(event, "event");
        CarModelSelectInfo carModelInfo = event.getCarModelInfo();
        SkuViewModel skuViewModel = this.a;
        SkuViewModel skuViewModel2 = null;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        SkuParams skuParams = skuViewModel.b;
        if (carModelInfo != null) {
            id = carModelInfo.getId();
        } else {
            id = null;
        }
        skuParams.setSelectCarId(id);
        SkuViewModel skuViewModel3 = this.a;
        if (skuViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            skuViewModel2 = skuViewModel3;
        }
        skuViewModel2.ol1();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarModelPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.b = true;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 28));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 30));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 27));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 25));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 29));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 24));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 26));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        CarAdaptComponent carAdaptComponent;
        SkuViewModel skuViewModel = (SkuViewModel) getQContext().vmOfFragment(SkuViewModel.class);
        this.a = skuViewModel;
        SkuViewModel skuViewModel2 = null;
        if (skuViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            skuViewModel = null;
        }
        SkuInfoVO value = skuViewModel.a.getValue();
        if (value != null) {
            carAdaptComponent = value.getCarAdaptComponent();
        } else {
            carAdaptComponent = null;
        }
        LLJJL(carAdaptComponent);
        if (this.b) {
            SkuViewModel skuViewModel3 = this.a;
            if (skuViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                skuViewModel2 = skuViewModel3;
            }
            skuViewModel2.w.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 72));
            ECLiveHybridUtil.registerJsEventSubscriber("updateSelectedCarModel", CarModelInfoHelper.INSTANCE.getJsEventSubscriber());
            EventBusWrapper.register(this);
            this.b = false;
        }
    }

    public final void LLJJL(CarAdaptComponent carAdaptComponent) {
        CarAdaptComponent carAdaptComponent2;
        String str;
        String carDesc;
        SkuViewModel skuViewModel = null;
        if (carAdaptComponent == null) {
            SkuViewModel skuViewModel2 = this.a;
            if (skuViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                skuViewModel2 = null;
            }
            SkuInfoVO value = skuViewModel2.a.getValue();
            if (value == null || (carAdaptComponent2 = value.getCarAdaptComponent()) == null) {
                return;
            }
        } else {
            carAdaptComponent2 = carAdaptComponent;
        }
        SkuViewModel skuViewModel3 = this.a;
        if (skuViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            skuViewModel = skuViewModel3;
        }
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("module_name", "adaptation");
        boolean z = true;
        pairArr[1] = TuplesKt.to("module_location", "2");
        if (carAdaptComponent != null && (carDesc = carAdaptComponent.getCarDesc()) != null && carDesc.length() != 0) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        pairArr[2] = TuplesKt.to("module_status", str);
        SkuViewModel.hl1(skuViewModel, "pd_page_module_show", pairArr, null, null, null, 28);
        ECUrlModel icon = carAdaptComponent2.getIcon();
        if (icon != null) {
            ECFrescoHelper.bindImage((GenericDraweeView) this.g.getValue(), icon);
        }
        ((TextView) this.h.getValue()).setText(carAdaptComponent2.getAdaptResult());
        View view = (View) this.j.getValue();
        String carDesc2 = carAdaptComponent2.getCarDesc();
        if (carDesc2 != null && carDesc2.length() != 0) {
            z = false;
        }
        C348120De3.LIZLLL(view, z);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.i.getValue(), new ACListenerS17S0200000_3(this, carAdaptComponent2, 2));
        this.c = new ALambdaS480S0200000_7(this, carAdaptComponent, 3);
        if (StringUtilsKt.isNonNullOrEmpty(carAdaptComponent2.getCarDesc())) {
            ((TextView) this.d.getValue()).setText(carAdaptComponent2.getCarDesc());
            ((View) this.d.getValue()).setVisibility(0);
            View view2 = (View) this.e.getValue();
            view2.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS17S0200000_3(this, carAdaptComponent2, 3));
            ImageView imageView = (ImageView) this.f.getValue();
            imageView.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS17S0200000_3(this, carAdaptComponent2, 4));
            return;
        }
        ((View) this.d.getValue()).setVisibility(8);
        ((ImageView) this.f.getValue()).setVisibility(8);
        ((View) this.e.getValue()).setVisibility(8);
    }
}
