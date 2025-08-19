package com.bytedance.android.gamecp.business.gamedetail.component.interactionplay;

import X.C0WPS;
import X.C19626811jr;
import X.C19638211lh;
import X.C19650911nk;
import X.C19676311rq;
import X.C19686611tV;
import X.C1EWE;
import X.C826900WPd;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.common.ui.CornerHoleHSImageView;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.ies.sve_list.RecyclerViewItemWidget;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes35.dex */
public final class InteractionPlayEntranceLayerWidget extends BaseGameDetailWidget<C19676311rq> {
    public final int A;
    public final Lazy B;
    public final Lazy C;
    public final boolean n;
    public float o;
    public float p;
    public final boolean q;
    public View r;
    public CornerHoleHSImageView s;

    /* renamed from: t, reason: collision with root package name */
    public HSImageView f5436t;
    public TextView u;
    public TextView v;
    public Button w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d13f0;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        ConstraintHelper constraintHelper;
        ConstraintHelper constraintHelper2;
        Drawable drawableMutate;
        GradientDrawable gradientDrawable;
        GradientDrawable gradientDrawable2;
        Drawable background;
        super.onMount();
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jvu);
        this.s = (CornerHoleHSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jvv);
        this.f5436t = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jvw);
        this.u = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jvy);
        this.v = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jvx);
        this.w = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jvp);
        TextView textView = this.v;
        if (textView != null) {
            UtilityKotlinExtentionsKt.LJIIIIZZ(textView);
        }
        if (this.q) {
            TextView textView2 = this.u;
            if (textView2 != null) {
                textView2.setTextColor(((C19686611tV) this.x.getValue()).LIZIZ);
            }
            View view = this.r;
            Drawable drawableMutate2 = null;
            if (view != null && (background = view.getBackground()) != null) {
                drawableMutate = background.mutate();
            } else {
                drawableMutate = null;
            }
            if ((drawableMutate instanceof GradientDrawable) && (gradientDrawable2 = (GradientDrawable) drawableMutate) != null) {
                gradientDrawable2.setColor(((C19686611tV) this.y.getValue()).LIZIZ);
                gradientDrawable2.setStroke(this.A, ((C19686611tV) this.z.getValue()).LIZIZ);
            }
            Button button = this.w;
            if (button != null) {
                button.setTextColor(((C19686611tV) this.C.getValue()).LIZIZ);
                Drawable background2 = button.getBackground();
                if (background2 != null) {
                    drawableMutate2 = background2.mutate();
                }
                if ((drawableMutate2 instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawableMutate2) != null) {
                    gradientDrawable.setColor(((C19686611tV) this.B.getValue()).LIZIZ);
                }
            }
        }
        View view2 = this.r;
        if (view2 != null && (constraintHelper2 = (ConstraintHelper) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.jvq)) != null) {
            constraintHelper2.setReferencedIds(new int[]{R.id.jvp, R.id.jvx});
        }
        View view3 = this.r;
        if (view3 != null && (constraintHelper = (ConstraintHelper) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.jvr)) != null) {
            constraintHelper.setReferencedIds(new int[]{R.id.jvw, R.id.jvv});
        }
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Jh, reason: merged with bridge method [inline-methods] */
    public final void J4(C19676311rq props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.interactionplay.InteractionPlayEntranceLayerWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C19676311rq) obj).LJI);
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 138));
        View view = this.contentView;
        if (view != null && view.getVisibility() == 8) {
            C1EWE.LIZIZ(6, "InteractionPlayEntranceLayerWidget", "visibility is gone, just return update.");
            return;
        }
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.interactionplay.InteractionPlayEntranceLayerWidget$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Float.valueOf(((C19676311rq) obj).LJII);
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 139));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.interactionplay.InteractionPlayEntranceLayerWidget$onUpdate$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19676311rq) obj).LIZIZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 140));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.interactionplay.InteractionPlayEntranceLayerWidget$onUpdate$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19676311rq) obj).LIZLLL;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS921S0100000_37(this, 33));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.interactionplay.InteractionPlayEntranceLayerWidget$onUpdate$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19676311rq) obj).LJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS921S0100000_37(this, 32));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.interactionplay.InteractionPlayEntranceLayerWidget$onUpdate$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19676311rq) obj).LJFF;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 136));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.interactionplay.InteractionPlayEntranceLayerWidget$onUpdate$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19676311rq) obj).LIZJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 137));
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public InteractionPlayEntranceLayerWidget(C19626811jr c19626811jr, Function1<? super RecyclerViewItemWidget<C19676311rq>, ? extends Object> function1) {
        C19638211lh c19638211lhLIZJ;
        C19650911nk c19650911nkLIZIZ;
        super(null, function1, null, 4);
        this.n = !C0WPS.LIZ();
        this.o = -1.0f;
        this.p = -1.0f;
        this.q = (c19626811jr == null || (c19638211lhLIZJ = c19626811jr.LIZJ()) == null || (c19650911nkLIZIZ = c19638211lhLIZJ.LIZIZ()) == null || !c19650911nkLIZIZ.LJ()) ? false : true;
        this.x = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(96));
        this.y = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(92));
        this.z = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(93));
        this.A = C826900WPd.LIZIZ(2.0f);
        this.B = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(94));
        this.C = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(95));
    }
}
