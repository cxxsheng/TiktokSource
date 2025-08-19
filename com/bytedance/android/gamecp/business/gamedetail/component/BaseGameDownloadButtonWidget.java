package com.bytedance.android.gamecp.business.gamedetail.component;

import X.C0WPS;
import X.C19540711Qk;
import X.C19545211Sd;
import X.C19602711fy;
import X.C19619511ig;
import X.C19623911jO;
import X.C19624211jR;
import X.C19626811jr;
import X.C19629711kK;
import X.C19638211lh;
import android.text.TextPaint;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.ItemViewLayoutStyle;
import com.bytedance.android.gamecp.business.gamedetail.view.DetailDownLoadViewV2;
import com.bytedance.ies.sve_list.RecyclerViewItemWidget;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes35.dex */
public abstract class BaseGameDownloadButtonWidget<T extends C19624211jR> extends BaseGameDetailWidget<T> {
    public final C19623911jO n;
    public final C19626811jr o;
    public final C19629711kK p;
    public final boolean q;
    public DetailDownLoadViewV2 r;
    public ConstraintLayout s;

    /* renamed from: t, reason: collision with root package name */
    public C19545211Sd f5400t;
    public final Lazy u;
    public final boolean v;

    public abstract void Jh();

    public abstract void Mh(boolean z);

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final C19619511ig Kh() {
        return (C19619511ig) this.u.getValue();
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public void onUnMount() {
        super.onUnMount();
        C19545211Sd c19545211Sd = this.f5400t;
        if (c19545211Sd != null) {
            C19540711Qk.LIZ.LJIIJ(this.context, c19545211Sd);
        }
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public void onMount() {
        ViewGroup.LayoutParams layoutParams;
        DetailDownLoadViewV2 detailDownLoadViewV2;
        TextView downloadTv;
        TextPaint paint;
        C19638211lh c19638211lhLIZJ;
        super.onMount();
        Jh();
        DetailDownLoadViewV2 detailDownLoadViewV22 = this.r;
        if (detailDownLoadViewV22 != null) {
            layoutParams = detailDownLoadViewV22.getLayoutParams();
        } else {
            layoutParams = null;
        }
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = 0;
        marginLayoutParams.bottomMargin = 0;
        ItemViewLayoutStyle itemViewLayoutStyle = this.p.LIZ;
        if (itemViewLayoutStyle == ItemViewLayoutStyle.TwoButtonLayout || itemViewLayoutStyle == ItemViewLayoutStyle.InRowTwoButton || itemViewLayoutStyle == ItemViewLayoutStyle.InRowSingleButton) {
            marginLayoutParams.leftMargin = 0;
            marginLayoutParams.setMarginStart(0);
            marginLayoutParams.rightMargin = 0;
            marginLayoutParams.setMarginEnd(0);
        }
        DetailDownLoadViewV2 detailDownLoadViewV23 = this.r;
        if (detailDownLoadViewV23 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(detailDownLoadViewV23, marginLayoutParams);
        }
        C19602711fy c19602711fy = this.n.LIZ;
        int i = c19602711fy.LIZLLL;
        int i2 = c19602711fy.LJFF;
        if (this.q) {
            ConstraintLayout constraintLayout = this.s;
            if (constraintLayout != null) {
                constraintLayout.setBackgroundResource(R.drawable.__res_0x7f082294);
            }
            C19626811jr c19626811jr = this.o;
            if (c19626811jr != null && (c19638211lhLIZJ = c19626811jr.LIZJ()) != null && c19638211lhLIZJ.LJIIIIZZ()) {
                i = R.drawable.__res_0x7f0858ed;
                i2 = R.color.__res_0x7f060cd1;
            } else {
                i = R.drawable.__res_0x7f0858ef;
                i2 = R.color.__res_0x7f060c6f;
            }
        } else {
            ConstraintLayout constraintLayout2 = this.s;
            if (constraintLayout2 != null) {
                constraintLayout2.setBackgroundResource(R.drawable.__res_0x7f0858d2);
            }
        }
        DetailDownLoadViewV2 detailDownLoadViewV24 = this.r;
        if (detailDownLoadViewV24 != null) {
            C19602711fy c19602711fy2 = this.n.LIZ;
            detailDownLoadViewV24.setUIStyle(new C19602711fy(c19602711fy2.LIZ, c19602711fy2.LIZIZ, c19602711fy2.LIZJ, i, c19602711fy2.LJ, i2, c19602711fy2.LJI));
        }
        if (this.q && (detailDownLoadViewV2 = this.r) != null && (downloadTv = detailDownLoadViewV2.getDownloadTv()) != null && (paint = downloadTv.getPaint()) != null) {
            paint.setFakeBoldText(true);
        }
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Lh, reason: merged with bridge method [inline-methods] */
    public void J4(T props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDownloadButtonWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19624211jR) obj).LJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39((BaseGameDownloadButtonWidget) this, 56));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDownloadButtonWidget$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19624211jR) obj).LIZLLL;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(this, (BaseGameDownloadButtonWidget<int>) props, 17));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDownloadButtonWidget$onUpdate$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19624211jR) obj).LJI;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39((BaseGameDownloadButtonWidget) this, 57));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseGameDownloadButtonWidget(C19623911jO uiStyle, C19626811jr c19626811jr, C19629711kK itemLayoutStyle, boolean z, Function1<? super RecyclerViewItemWidget<T>, ? extends Object> function1) {
        super(null, function1, null, 4);
        Intrinsics.checkNotNullParameter(uiStyle, "uiStyle");
        Intrinsics.checkNotNullParameter(itemLayoutStyle, "itemLayoutStyle");
        this.n = uiStyle;
        this.o = c19626811jr;
        this.p = itemLayoutStyle;
        this.q = z;
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39((BaseGameDownloadButtonWidget) this, 73));
        this.v = !C0WPS.LIZ();
    }
}
