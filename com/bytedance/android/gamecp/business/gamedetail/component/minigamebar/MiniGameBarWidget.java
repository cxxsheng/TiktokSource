package com.bytedance.android.gamecp.business.gamedetail.component.minigamebar;

import X.C0WPS;
import X.C19626811jr;
import X.C19629711kK;
import X.C826900WPd;
import X.C969620bEL;
import X.InterfaceC19625111ja;
import X.InterfaceC19675511ri;
import android.text.TextPaint;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.ItemViewLayoutStyle;
import com.bytedance.android.gamecp.business.gamedetail.base.config.ImmediatePlayBtnConfig;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.bytedance.ies.sve_core.PureWidget;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes35.dex */
public final class MiniGameBarWidget extends BaseGameDetailWidget<C969620bEL> {
    public final C19629711kK n;
    public final InterfaceC19625111ja o;
    public final boolean p;
    public final C19626811jr q;
    public ConstraintLayout r;
    public TextView s;

    /* renamed from: t, reason: collision with root package name */
    public HSImageView f5442t;
    public int u;
    public final boolean v;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d13d6;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        TextView textView;
        HSImageView hSImageView;
        TextView textView2;
        TextPaint paint;
        FrameLayout.LayoutParams layoutParams;
        ItemViewLayoutStyle itemViewLayoutStyle;
        super.onMount();
        ConstraintLayout constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.dpx);
        this.r = constraintLayout;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (constraintLayout != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id._2j8_res_0x7f0ab9a4);
        } else {
            textView = null;
        }
        this.s = textView;
        ConstraintLayout constraintLayout2 = this.r;
        if (constraintLayout2 != null) {
            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout2, R.id.m78);
        } else {
            hSImageView = null;
        }
        this.f5442t = hSImageView;
        ConstraintLayout constraintLayout3 = this.r;
        if (constraintLayout3 != null) {
            layoutParams2 = constraintLayout3.getLayoutParams();
        }
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null && ((itemViewLayoutStyle = this.n.LIZ) == ItemViewLayoutStyle.TwoButtonLayout || itemViewLayoutStyle == ItemViewLayoutStyle.InRowTwoButton || itemViewLayoutStyle == ItemViewLayoutStyle.InRowSingleButton)) {
            layoutParams.leftMargin = 0;
            layoutParams.setMarginStart(0);
            layoutParams.rightMargin = 0;
            layoutParams.setMarginEnd(0);
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = 0;
            ConstraintLayout constraintLayout4 = this.r;
            if (constraintLayout4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout4, layoutParams);
            }
        }
        sendIntent(new InterfaceC19675511ri() { // from class: X.11jv
            @Override // X.InterfaceC19675511ri
            public final boolean isGlobal() {
                return false;
            }
        });
        ImmediatePlayBtnConfig immediatePlayBtnConfig = new ImmediatePlayBtnConfig(ImmediatePlayBtnConfig.Type.MiniGame, this.o);
        ConstraintLayout constraintLayout5 = this.r;
        if (constraintLayout5 != null) {
            constraintLayout5.setBackgroundResource(immediatePlayBtnConfig.LIZIZ.LIZ(immediatePlayBtnConfig.LIZ));
        }
        TextView textView3 = this.s;
        if (textView3 != null) {
            textView3.setTextColor(C826900WPd.LIZJ(immediatePlayBtnConfig.LIZ()));
        }
        if (this.p && (textView2 = this.s) != null && (paint = textView2.getPaint()) != null) {
            paint.setFakeBoldText(true);
        }
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Jh, reason: merged with bridge method [inline-methods] */
    public final void J4(C969620bEL props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.minigamebar.MiniGameBarWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C969620bEL) obj).LIZJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 156));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.minigamebar.MiniGameBarWidget$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C969620bEL) obj).LIZIZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 157));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.minigamebar.MiniGameBarWidget$onUpdate$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C969620bEL) obj).LIZLLL;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS900S0100000_16(this, 4));
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniGameBarWidget(C19629711kK itemLayoutStyle, InterfaceC19625111ja buttonUIStyle, boolean z, C19626811jr c19626811jr, Function1<? super PureWidget<C969620bEL>, Unit> function1) {
        super(null, function1, null, 4);
        Intrinsics.checkNotNullParameter(itemLayoutStyle, "itemLayoutStyle");
        Intrinsics.checkNotNullParameter(buttonUIStyle, "buttonUIStyle");
        this.n = itemLayoutStyle;
        this.o = buttonUIStyle;
        this.p = z;
        this.q = c19626811jr;
        this.v = !C0WPS.LIZ();
    }
}
