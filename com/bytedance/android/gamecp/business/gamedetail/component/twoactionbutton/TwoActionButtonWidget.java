package com.bytedance.android.gamecp.business.gamedetail.component.twoactionbutton;

import X.C19626811jr;
import X.C19638211lh;
import X.C19650911nk;
import X.C826900WPd;
import X.C968440bCR;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.ies.sve_core.PureWidget;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes35.dex */
public final class TwoActionButtonWidget extends BaseGameDetailWidget<C968440bCR> {
    public final PureWidget<DetailPageViewItemProps> n;
    public final PureWidget<DetailPageViewItemProps> o;
    public final boolean p;
    public final C19626811jr q;
    public final Function1<PureWidget<C968440bCR>, Unit> r;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d135c;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        C19638211lh c19638211lhLIZJ;
        C19650911nk c19650911nkLIZIZ;
        int iLIZJ;
        super.onMount();
        if (this.n != null) {
            PureWidget<DetailPageViewItemProps> pureWidget = this.n;
            Integer numValueOf = Integer.valueOf(R.id.poy);
            View view = this.contentView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            pureWidget.load(this, numValueOf, (ViewGroup) view);
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.poy);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            UtilityKotlinExtentionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jwu);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            UtilityKotlinExtentionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        if (this.o != null) {
            PureWidget<DetailPageViewItemProps> pureWidget2 = this.o;
            Integer numValueOf2 = Integer.valueOf(R.id.x1f);
            View view2 = this.contentView;
            Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
            pureWidget2.load(this, numValueOf2, (ViewGroup) view2);
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.x1f);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            UtilityKotlinExtentionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jwu);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            UtilityKotlinExtentionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
        }
        if (this.p) {
            this.contentView.setBackgroundResource(R.color.transparent);
            if (this.n != null || this.o != null) {
                this.contentView.setPadding(C826900WPd.LIZIZ(18.0f), 0, C826900WPd.LIZIZ(18.0f), C826900WPd.LIZIZ(8.0f));
            }
        }
        this.r.invoke(this);
        C19626811jr c19626811jr = this.q;
        if (c19626811jr != null && (c19638211lhLIZJ = c19626811jr.LIZJ()) != null && (c19650911nkLIZIZ = c19638211lhLIZJ.LIZIZ()) != null && c19650911nkLIZIZ.LIZJ() == 1) {
            View view3 = this.contentView;
            if (c19650911nkLIZIZ != null) {
                iLIZJ = c19650911nkLIZIZ.LIZ(R.color.white);
            } else {
                iLIZJ = C826900WPd.LIZJ(R.color.white);
            }
            view3.setBackgroundColor(iLIZJ);
        }
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Jh, reason: merged with bridge method [inline-methods] */
    public final void J4(C968440bCR props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.twoactionbutton.TwoActionButtonWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C968440bCR) obj).LIZIZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 262));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.twoactionbutton.TwoActionButtonWidget$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C968440bCR) obj).LIZJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 263));
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TwoActionButtonWidget(PureWidget pureWidget, PureWidget pureWidget2, boolean z, C19626811jr c19626811jr, Function1 widgetAfterLoad) {
        super(null, null, null, 4);
        Intrinsics.checkNotNullParameter(widgetAfterLoad, "widgetAfterLoad");
        this.n = pureWidget;
        this.o = pureWidget2;
        this.p = z;
        this.q = c19626811jr;
        this.r = widgetAfterLoad;
    }
}
