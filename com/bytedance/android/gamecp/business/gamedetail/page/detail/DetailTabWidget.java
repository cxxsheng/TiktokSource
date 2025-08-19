package com.bytedance.android.gamecp.business.gamedetail.page.detail;

import X.AnonymousClass1208;
import X.C1478570oTE;
import X.C19601711fo;
import X.C19620011il;
import X.C19626811jr;
import X.C19638211lh;
import X.C19650911nk;
import X.C19656911oi;
import X.InterfaceC19657211ol;
import X.InterfaceC673990QPa;
import Y.AConsumerS126S0100000_39;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget;
import com.bytedance.android.gamecp.business.gamedetail.view.NestedChildRecyclerView;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.ies.sve_core.PureWidget;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes35.dex */
public final class DetailTabWidget extends BaseGameDetailTabWidget<C19656911oi> {
    public final C19626811jr i;
    public final Function1<String, PureWidget<DetailPageViewItemProps>> j;
    public final Function1<PureWidget<C19656911oi>, Unit> k;
    public PureWidget<DetailPageViewItemProps> l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f5476m;
    public boolean n;
    public long o;
    public View p;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d13ec;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorPagerItemWidget, com.bytedance.ies.viewpager.PagerItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.sve_core.PureWidget
    public final void onUnMount() {
        super.onUnMount();
        Disposable disposable = this.f5476m;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget, com.bytedance.ies.viewpager.PagerItemWidget
    public final void uh() {
        sendIntent(new C19620011il("tab_game_detail"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget
    public final String xh() {
        String str;
        C19656911oi c19656911oi = (C19656911oi) props();
        if (c19656911oi == null || (str = c19656911oi.LIZ) == null) {
            return "tab_game_detail";
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget
    public final String zh() {
        String str;
        C19656911oi c19656911oi = (C19656911oi) props();
        if (c19656911oi == null || (str = c19656911oi.LIZIZ) == null) {
            return "详情";
        }
        return str;
    }

    @Override // X.InterfaceC19657211ol
    public final NestedChildRecyclerView Zb() {
        LifecycleOwner lifecycleOwner = this.l;
        if (lifecycleOwner instanceof InterfaceC19657211ol) {
            Intrinsics.checkNotNull(lifecycleOwner, "null cannot be cast to non-null type com.bytedance.android.gamecp.business.gamedetail.view.INestedChildRecyclerViewProvider");
            return ((InterfaceC19657211ol) lifecycleOwner).Zb();
        }
        return null;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        C19638211lh c19638211lhLIZJ;
        C19650911nk c19650911nkLIZIZ;
        View view;
        super.onMount();
        Function1<PureWidget<C19656911oi>, Unit> function1 = this.k;
        if (function1 != null) {
            function1.invoke(this);
        }
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._0zy_res_0x7f0aaf8e);
        C19626811jr c19626811jr = this.i;
        if (c19626811jr != null && (c19638211lhLIZJ = c19626811jr.LIZJ()) != null && (c19650911nkLIZIZ = c19638211lhLIZJ.LIZIZ()) != null && c19650911nkLIZIZ.LIZJ() != 0 && (view = this.p) != null) {
            UtilityKotlinExtentionsKt.LJIIJ(view);
        }
        Observable observableLIZJ = C1478570oTE.LIZ().LIZJ(C19601711fo.class);
        Intrinsics.checkNotNullExpressionValue(observableLIZJ, "register(...)");
        this.f5476m = AnonymousClass1208.LIZIZ(observableLIZJ).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 270), 57));
    }

    @Override // com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorPagerItemWidget, X.InterfaceC19672311rC
    public final void J4(InterfaceC673990QPa props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.page.detail.DetailTabWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19656911oi) obj).LIZLLL;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 271));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetailTabWidget(C19626811jr c19626811jr, Function1 factory, Function1 function1) {
        super(null);
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.i = c19626811jr;
        this.j = factory;
        this.k = function1;
        this.n = true;
    }
}
