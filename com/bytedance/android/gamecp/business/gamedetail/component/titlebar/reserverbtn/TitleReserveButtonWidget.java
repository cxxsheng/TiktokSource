package com.bytedance.android.gamecp.business.gamedetail.component.titlebar.reserverbtn;

import X.C19649311nU;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.AudienceReverseBtnConfig;
import com.bytedance.android.gamecp.base.gamedetail.AudienceReverseUnsupportBtnConfig;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.business.gamedetail.view.ReserveButton;
import com.bytedance.ies.sve_list.RecyclerViewItemWidget;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes35.dex */
public final class TitleReserveButtonWidget extends BaseGameDetailWidget<C19649311nU> {
    public final AudienceReverseUnsupportBtnConfig.BtnUIStyle n;
    public final AudienceReverseBtnConfig.BtnUIStyle o;
    public final boolean p;
    public ReserveButton q;
    public boolean r;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d13f7;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        ReserveButton reserveButton;
        super.onMount();
        View view = this.contentView;
        if (view != null) {
            reserveButton = (ReserveButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cl__res_0x7f0a157e);
        } else {
            reserveButton = null;
        }
        this.q = reserveButton;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Jh, reason: merged with bridge method [inline-methods] */
    public final void J4(C19649311nU props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.titlebar.reserverbtn.TitleReserveButtonWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19649311nU) obj).LIZLLL;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 254));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.titlebar.reserverbtn.TitleReserveButtonWidget$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19649311nU) obj).LIZIZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(this, props, 98));
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public final void Kh(boolean z, boolean z2, AudienceReverseBtnConfig.BtnUIStyle btnUIStyle) {
        AudienceReverseBtnConfig.State state;
        if (z2) {
            if (z) {
                ReserveButton reserveButton = this.q;
                if (reserveButton != null) {
                    reserveButton.setConfig(new AudienceReverseBtnConfig(AudienceReverseBtnConfig.State.CANCEL_RESERVE, btnUIStyle));
                    return;
                }
                return;
            }
            ReserveButton reserveButton2 = this.q;
            if (reserveButton2 == null) {
                return;
            }
            if (this.p) {
                state = AudienceReverseBtnConfig.State.RESERVE;
            } else {
                state = AudienceReverseBtnConfig.State.IMMEDIATE_RESERVE;
            }
            reserveButton2.setConfig(new AudienceReverseBtnConfig(state, btnUIStyle));
            return;
        }
        ReserveButton reserveButton3 = this.q;
        if (reserveButton3 == null) {
            return;
        }
        reserveButton3.setConfig(new AudienceReverseUnsupportBtnConfig(AudienceReverseUnsupportBtnConfig.Location.AUDIENCE_DETAIL_TITLE_BAR, this.n));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TitleReserveButtonWidget(AudienceReverseUnsupportBtnConfig.BtnUIStyle unsupportBtnStyle, AudienceReverseBtnConfig.BtnUIStyle uiStyle, boolean z, Function1<? super RecyclerViewItemWidget<C19649311nU>, ? extends Object> function1) {
        super(null, function1, null, 4);
        Intrinsics.checkNotNullParameter(unsupportBtnStyle, "unsupportBtnStyle");
        Intrinsics.checkNotNullParameter(uiStyle, "uiStyle");
        this.n = unsupportBtnStyle;
        this.o = uiStyle;
        this.p = z;
    }
}
