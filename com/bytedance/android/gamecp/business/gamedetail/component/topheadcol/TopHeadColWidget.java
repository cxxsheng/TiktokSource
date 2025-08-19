package com.bytedance.android.gamecp.business.gamedetail.component.topheadcol;

import X.C0WPS;
import X.C19619511ig;
import X.C19626811jr;
import X.C19638211lh;
import X.C19650911nk;
import X.C19670511qu;
import X.C826900WPd;
import X.C969550bEE;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.ies.sve_core.PureWidget;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes35.dex */
public final class TopHeadColWidget extends BaseGameDetailWidget<C969550bEE> {
    public final PureWidget<DetailPageViewItemProps> n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final Lazy r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f5475t;
    public FrameLayout u;
    public float v;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1443;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        super.onMount();
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jwh);
        this.u = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jwi);
        PureWidget<DetailPageViewItemProps> pureWidget = this.n;
        if (pureWidget != null) {
            Integer numValueOf = Integer.valueOf(R.id.jwi);
            View view = this.contentView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            pureWidget.load(this, numValueOf, (ViewGroup) view);
        }
        View view2 = this.s;
        if (view2 != null) {
            C19670511qu.LJII(C826900WPd.LIZIZ(44.0f) + ((Number) this.r.getValue()).intValue(), view2);
        }
        if (this.p) {
            View view3 = this.s;
            if (view3 != null) {
                view3.setAlpha(0.0f);
                return;
            }
            return;
        }
        View view4 = this.s;
        if (view4 == null) {
            return;
        }
        view4.setAlpha(1.0f);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Jh, reason: merged with bridge method [inline-methods] */
    public final void J4(C969550bEE props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.topheadcol.TopHeadColWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C969550bEE) obj).LIZIZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 259));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.topheadcol.TopHeadColWidget$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C969550bEE) obj).LIZJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 260));
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public TopHeadColWidget(C19619511ig c19619511ig, C19626811jr c19626811jr, PureWidget pureWidget) {
        C19638211lh c19638211lhLIZJ;
        C19638211lh c19638211lhLIZJ2;
        C19650911nk c19650911nkLIZIZ;
        super(null, null, null, 4);
        this.n = pureWidget;
        if (c19619511ig != null) {
            c19619511ig.LIZJ();
        }
        this.o = !C0WPS.LIZ();
        boolean zAreEqual = false;
        this.p = (c19626811jr == null || (c19638211lhLIZJ2 = c19626811jr.LIZJ()) == null || (c19650911nkLIZIZ = c19638211lhLIZJ2.LIZIZ()) == null || !c19650911nkLIZIZ.LJ()) ? false : true;
        if (c19626811jr != null && (c19638211lhLIZJ = c19626811jr.LIZJ()) != null) {
            zAreEqual = Intrinsics.areEqual(c19638211lhLIZJ.LJ(), Boolean.TRUE);
        }
        this.q = zAreEqual;
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(120));
        this.f5475t = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 119));
        this.v = -1.0f;
    }
}
