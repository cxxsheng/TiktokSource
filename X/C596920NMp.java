package X;

import Y.AObjectS11S0500000_14;
import Y.AObjectS68S0200000_7;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.store.status.DefaultStoreTadLoadingStatusView;
import com.bytedance.android.ec.store.status.LazyStatusView;
import com.bytedance.android.shopping.store.aggregate.AggregatePageTypes;
import com.bytedance.android.shopping.store.aggregate.ShopAggregateParam;
import com.bytedance.android.shopping.store.aggregate.viewmodel.ShopAggregatePageProductViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0NMp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C596920NMp extends QFragmentPresenter implements ByteXGenericLifecycleObserver {
    public ShopAggregatePageProductViewModel a;
    public boolean b;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C596920NMp(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, android.view.View] */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        String tagData;
        String pageType;
        this.a = (ShopAggregatePageProductViewModel) getQContext().vmOfFragment(ShopAggregatePageProductViewModel.class);
        ShopAggregatePageProductViewModel shopAggregatePageProductViewModel = null;
        Context contextPluginContext = PluginResourcesKt.pluginContext(getQContext().context(), true);
        ViewGroup viewGroup = (ViewGroup) getQuery().find(R.id._3sb_res_0x7f0ac142).view();
        LazyStatusView lazyStatusView = new LazyStatusView(contextPluginContext, null);
        viewGroup.addView(lazyStatusView);
        lazyStatusView.setCreators(MapsKt__MapsKt.mapOf(TuplesKt.to(C0NMG.LIZ, new C0NLQ(6, new ALambdaS539S0200000_14(this, viewGroup, 83), null)), TuplesKt.to(C0NMH.LIZ, new C0NLQ(6, new ALambdaS532S0200000_7(this, viewGroup, 202), null))));
        lazyStatusView.LIZ(new DefaultStoreTadLoadingStatusView(contextPluginContext).LIZ());
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = getQuery().find(R.id._3sd_res_0x7f0ac144).view();
        ShopAggregatePageProductViewModel shopAggregatePageProductViewModel2 = this.a;
        if (shopAggregatePageProductViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopAggregatePageProductViewModel2 = null;
        }
        shopAggregatePageProductViewModel2.e.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS11S0500000_14(viewGroup, this, lazyStatusView, contextPluginContext, objectRef, 0));
        ShopAggregatePageProductViewModel shopAggregatePageProductViewModel3 = this.a;
        if (shopAggregatePageProductViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopAggregatePageProductViewModel3 = null;
        }
        ShopAggregateParam shopAggregateParamZk1 = shopAggregatePageProductViewModel3.Zk1();
        if (shopAggregateParamZk1 != null && (tagData = shopAggregateParamZk1.getTagData()) != null) {
            try {
                List list = (List) new Gson().fromJson(tagData, new TypeToken<List<? extends C597300NOb>>() { // from class: X.0NMq
                }.getType());
                if (list != null) {
                    ShopAggregatePageProductViewModel shopAggregatePageProductViewModel4 = this.a;
                    if (shopAggregatePageProductViewModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        shopAggregatePageProductViewModel4 = null;
                    }
                    ShopAggregateParam shopAggregateParamZk12 = shopAggregatePageProductViewModel4.Zk1();
                    if (shopAggregateParamZk12 != null) {
                        pageType = shopAggregateParamZk12.getPageType();
                    } else {
                        pageType = null;
                    }
                    if (Intrinsics.areEqual(pageType, AggregatePageTypes.FULL_DISCOUNT.getType()) && list.size() > 1) {
                        C0DU9.LJ(getQuery().find(R.id.y8f).view(), false, 0, 0, 0, 0);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.agg.pre.sho118", "gtagdli", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        ShopAggregatePageProductViewModel shopAggregatePageProductViewModel5 = this.a;
        if (shopAggregatePageProductViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopAggregatePageProductViewModel5 = null;
        }
        if (Intrinsics.areEqual(shopAggregatePageProductViewModel5.Zk1().getPageType(), AggregatePageTypes.LIVE_STORE.getType())) {
            View view = getQuery().find(R.id.y7a).view();
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = getQuery().find(R.id.y6__res_0x7f0aa408).view();
            view2.setVisibility(0);
            ShopAggregatePageProductViewModel shopAggregatePageProductViewModel6 = this.a;
            if (shopAggregatePageProductViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                shopAggregatePageProductViewModel6 = null;
            }
            shopAggregatePageProductViewModel6.u.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS68S0200000_7(view2, this, 5), false);
        }
        ShopAggregatePageProductViewModel shopAggregatePageProductViewModel7 = this.a;
        if (shopAggregatePageProductViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            shopAggregatePageProductViewModel = shopAggregatePageProductViewModel7;
        }
        if (Intrinsics.areEqual(shopAggregatePageProductViewModel.Zk1().getPageType(), AggregatePageTypes.CLASSIFICATION.getType())) {
            View view3 = getQuery().find(R.id.waf).view();
            int i = C0NMQ.C;
            GradientDrawable gradientDrawableLIZ = C596910NMo.LIZ(16);
            Intrinsics.checkNotNullParameter(view3, "<this>");
            view3.setBackground(gradientDrawableLIZ);
        }
    }
}
