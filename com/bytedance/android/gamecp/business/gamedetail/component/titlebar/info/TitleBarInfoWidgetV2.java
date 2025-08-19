package com.bytedance.android.gamecp.business.gamedetail.component.titlebar.info;

import X.C19619511ig;
import X.C19626811jr;
import X.C19638211lh;
import X.C19678011s7;
import X.C826900WPd;
import Y.ACListenerS40S0100000_2;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes35.dex */
public final class TitleBarInfoWidgetV2 extends BaseGameDetailWidget<C19678011s7> {
    public int A;
    public float B;
    public final C19626811jr n;
    public final C19619511ig o;
    public ViewGroup p;
    public ImageView q;
    public HSImageView r;
    public TextView s;

    /* renamed from: t, reason: collision with root package name */
    public HSImageView f5473t;
    public ObjectAnimator u;
    public final boolean v;
    public final boolean w;
    public final boolean x;
    public final boolean y;
    public final Function0<Unit> z;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d13f2;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onUnMount() {
        super.onUnMount();
        ObjectAnimator objectAnimator = this.u;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        ViewGroup viewGroup;
        ImageView imageView;
        HSImageView hSImageView;
        TextView textView;
        C19638211lh c19638211lhLIZJ;
        super.onMount();
        View view = this.contentView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3_g_res_0x7f0ac443);
        }
        View view2 = this.contentView;
        HSImageView hSImageView2 = null;
        if (view2 != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.pis);
        } else {
            viewGroup = null;
        }
        this.p = viewGroup;
        View view3 = this.contentView;
        if (view3 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.m3e);
        } else {
            imageView = null;
        }
        this.q = imageView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 101));
        }
        ImageView imageView2 = this.q;
        if (imageView2 != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView2, "alpha", 0.0f, 1.0f);
            this.u = objectAnimatorOfFloat;
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setAutoCancel(true);
            }
            ObjectAnimator objectAnimator = this.u;
            if (objectAnimator != null) {
                objectAnimator.setDuration(200L);
            }
        }
        ViewGroup viewGroup2 = this.p;
        if (viewGroup2 != null) {
            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.m3g);
        } else {
            hSImageView = null;
        }
        this.r = hSImageView;
        ViewGroup viewGroup3 = this.p;
        if (viewGroup3 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id._2bd_res_0x7f0ab842);
        } else {
            textView = null;
        }
        this.s = textView;
        ViewGroup viewGroup4 = this.p;
        if (viewGroup4 != null) {
            hSImageView2 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.jvh);
        }
        this.f5473t = hSImageView2;
        C19626811jr c19626811jr = this.n;
        if (c19626811jr != null && (c19638211lhLIZJ = c19626811jr.LIZJ()) != null && c19638211lhLIZJ.LJIIIIZZ()) {
            TextView textView2 = this.s;
            if (textView2 != null) {
                textView2.setTextColor(C826900WPd.LIZJ(R.color.__res_0x7f060d0c));
            }
            ImageView imageView3 = this.q;
            if (imageView3 != null) {
                imageView3.setImageResource(R.drawable.__res_0x7f0821f8);
            }
        }
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Jh, reason: merged with bridge method [inline-methods] */
    public final void J4(C19678011s7 props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.titlebar.info.TitleBarInfoWidgetV2$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C19678011s7) obj).LIZIZ);
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 245));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.titlebar.info.TitleBarInfoWidgetV2$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19678011s7) obj).LIZLLL;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 246));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.titlebar.info.TitleBarInfoWidgetV2$onUpdate$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19678011s7) obj).LJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 247));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.titlebar.info.TitleBarInfoWidgetV2$onUpdate$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19678011s7) obj).LJFF;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 248));
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public TitleBarInfoWidgetV2(X.C19649911na r4, X.C19626811jr r5, X.C19619511ig r6, kotlin.jvm.functions.Function1<? super com.bytedance.ies.sve_list.RecyclerViewItemWidget<X.C19678011s7>, ? extends java.lang.Object> r7) {
        /*
            r3 = this;
            java.lang.String r0 = "uiStyle"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r1 = 0
            r0 = 4
            r3.<init>(r1, r7, r1, r0)
            r3.n = r5
            r3.o = r6
            boolean r0 = X.C0WPS.LIZ()
            r1 = 1
            r0 = r0 ^ 1
            r3.v = r0
            r2 = 0
            if (r5 == 0) goto L79
            X.11lh r0 = r5.LIZJ()
            if (r0 == 0) goto L79
            X.11nk r0 = r0.LIZIZ()
            if (r0 == 0) goto L79
            boolean r0 = r0.LJ()
            if (r0 != r1) goto L79
        L2c:
            r3.w = r1
            if (r5 == 0) goto L77
            X.11lh r0 = r5.LIZJ()
            if (r0 == 0) goto L3f
            X.11nk r0 = r0.LIZIZ()
            if (r0 == 0) goto L3f
            r0.LIZJ()
        L3f:
            X.11lh r0 = r5.LIZJ()
            if (r0 == 0) goto L77
            java.lang.Boolean r1 = r0.LJ()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
        L4f:
            r3.x = r0
            if (r5 == 0) goto L63
            X.11lh r0 = r5.LIZJ()
            if (r0 == 0) goto L63
            java.lang.Boolean r1 = r0.LJI()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
        L63:
            r3.y = r2
            r0 = 119(0x77, float:1.67E-43)
            kotlin.jvm.internal.AFLambdaS337S0000000_39 r0 = kotlin.jvm.internal.AFLambdaS337S0000000_39.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS337S0000000_39 r0 = (kotlin.jvm.internal.AFLambdaS337S0000000_39) r0
            r3.z = r0
            r0 = -1
            r3.A = r0
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r3.B = r0
            return
        L77:
            r0 = 0
            goto L4f
        L79:
            r1 = 0
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.titlebar.info.TitleBarInfoWidgetV2.<init>(X.11na, X.11jr, X.11ig, kotlin.jvm.functions.Function1):void");
    }
}
