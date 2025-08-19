package com.bytedance.android.gamecp.business.gamedetail.component.titlebar.info;

import X.C19619511ig;
import X.C19649911na;
import X.C19678011s7;
import X.C826900WPd;
import Y.ACListenerS40S0100000_2;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_list.RecyclerViewItemWidget;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes35.dex */
public final class TitleBarInfoWidget extends BaseGameDetailWidget<C19678011s7> {
    public final C19649911na n;
    public LinearLayout o;
    public ImageView p;
    public ImageView q;
    public HSImageView r;
    public TextView s;

    /* renamed from: t, reason: collision with root package name */
    public ObjectAnimator f5472t;
    public final Function0<Unit> u;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d13f1;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onUnMount() {
        super.onUnMount();
        ObjectAnimator objectAnimator = this.f5472t;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        LinearLayout linearLayout;
        ImageView imageView;
        ImageView imageView2;
        HSImageView hSImageView;
        TextView textView;
        super.onMount();
        View view = this.contentView;
        ViewGroup.LayoutParams layoutParams = null;
        if (view != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pir);
        } else {
            linearLayout = null;
        }
        this.o = linearLayout;
        if (linearLayout != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.m3e);
        } else {
            imageView = null;
        }
        this.p = imageView;
        View view2 = this.contentView;
        if (view2 != null) {
            imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.m3f);
        } else {
            imageView2 = null;
        }
        this.q = imageView2;
        ImageView imageView3 = this.p;
        if (imageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS40S0100000_2(this, 99));
        }
        ImageView imageView4 = this.q;
        if (imageView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView4, new ACListenerS40S0100000_2(this, 100));
        }
        LinearLayout linearLayout2 = this.o;
        if (linearLayout2 != null) {
            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout2, R.id.m3g);
        } else {
            hSImageView = null;
        }
        this.r = hSImageView;
        LinearLayout linearLayout3 = this.o;
        if (linearLayout3 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout3, R.id._2bd_res_0x7f0ab842);
        } else {
            textView = null;
        }
        this.s = textView;
        LinearLayout linearLayout4 = this.o;
        if (linearLayout4 != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(linearLayout4, "alpha", 0.0f, 1.0f);
            this.f5472t = objectAnimatorOfFloat;
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setDuration(200L);
            }
        }
        View view3 = this.contentView;
        if (view3 != null) {
            layoutParams = view3.getLayoutParams();
        }
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin = this.n.LIZ;
        View view4 = this.contentView;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams2);
        }
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Jh, reason: merged with bridge method [inline-methods] */
    public final void J4(C19678011s7 props) {
        String str;
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        C19619511ig c19619511ig = props.LIZJ;
        if (c19619511ig != null) {
            str = c19619511ig.LJJIFFI;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
            ImageView imageView = this.p;
            if (imageView != null) {
                imageView.setImageDrawable(C826900WPd.LJFF(R.drawable.__res_0x7f0821f6));
            }
            ImageView imageView2 = this.q;
            if (imageView2 != null) {
                imageView2.setImageDrawable(C826900WPd.LJFF(R.drawable.__res_0x7f0821f6));
            }
        }
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.titlebar.info.TitleBarInfoWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C19678011s7) obj).LIZIZ);
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 244));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.titlebar.info.TitleBarInfoWidget$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19678011s7) obj).LIZLLL;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(this, props, 97));
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TitleBarInfoWidget(C19649911na uiStyle, Function1<? super RecyclerViewItemWidget<C19678011s7>, ? extends Object> function1) {
        super(null, function1, null, 4);
        Intrinsics.checkNotNullParameter(uiStyle, "uiStyle");
        this.n = uiStyle;
        this.u = AFLambdaS337S0000000_39.get$arr$(118);
    }
}
