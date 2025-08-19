package X;

import X.C19708311x0;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GameStrategySecondaryLabelAdapter;
import com.bytedance.ies.sve_core.PureWidget;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.ALambdaS976S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* renamed from: X.11wz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19708211wz extends PureWidget<C19708311x0> {
    public GameStrategySecondaryLabelAdapter c;
    public RecyclerView d;
    public View e;
    public ImageView f;
    public ConstraintLayout g;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d13e0;
    }

    @Override // com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public C19708211wz() {
        super(null);
    }

    @Override // com.bytedance.ies.sve_core.PureWidget
    public final void hide() {
        uh(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
    @Override // com.bytedance.ies.sve_core.PureWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Lg() {
        /*
            r4 = this;
            super.Lg()
            X.0QPa r1 = r4.props()
            X.11x0 r1 = (X.C19708311x0) r1
            r3 = 0
            if (r1 == 0) goto L43
            java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo> r0 = r1.LIZ
            if (r0 == 0) goto L43
            int r2 = r0.size()
        L14:
            java.lang.Integer r0 = r1.LIZJ
            if (r0 == 0) goto L1c
            int r3 = r0.intValue()
        L1c:
            r0 = 1108344832(0x42100000, float:36.0)
            int r1 = X.C826900WPd.LIZIZ(r0)
            int r0 = r2 / 2
            r2 = 1
            int r0 = r0 + 1
            int r0 = r0 * r1
            int r1 = java.lang.Math.min(r0, r3)
            androidx.recyclerview.widget.RecyclerView r0 = r4.d
            if (r0 == 0) goto L38
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            if (r0 == 0) goto L38
            r0.height = r1
        L38:
            androidx.recyclerview.widget.RecyclerView r0 = r4.d
            if (r0 == 0) goto L3f
            r0.requestLayout()
        L3f:
            r4.uh(r2)
            return
        L43:
            r2 = 0
            if (r1 == 0) goto L1c
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19708211wz.Lg():void");
    }

    @Override // com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        super.onMount();
        this.d = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.wqi);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.context, 2);
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(gridLayoutManager);
        }
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        GameStrategySecondaryLabelAdapter gameStrategySecondaryLabelAdapter = new GameStrategySecondaryLabelAdapter(context, new ArrayList(), "on");
        this.c = gameStrategySecondaryLabelAdapter;
        gameStrategySecondaryLabelAdapter.f = new ALambdaS976S0100000_39(this, 20);
        RecyclerView recyclerView2 = this.d;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.c);
        }
        this.g = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.dpw);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ch7);
        this.f = imageView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 139));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._38j_res_0x7f0ac3cd);
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 140));
        }
    }

    @Override // X.InterfaceC19672311rC
    public final void J4(InterfaceC673990QPa interfaceC673990QPa) {
        C19708311x0 props = (C19708311x0) interfaceC673990QPa;
        Intrinsics.checkNotNullParameter(props, "props");
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.component.GameStrategySecondaryLabelPanelWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19708311x0) obj).LIZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(this, props, 113));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.component.GameStrategySecondaryLabelPanelWidget$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19708311x0) obj).LIZJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(this, props, 114));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.component.GameStrategySecondaryLabelPanelWidget$onUpdate$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19708311x0) obj).LIZLLL;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 315));
    }

    public final void uh(final boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        if (z) {
            f = -1.0f;
            f2 = 0.0f;
        } else {
            f = 0.0f;
            f2 = -1.0f;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, f, 1, f2);
        translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.11x1
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
                View view = this.a.e;
                if (view != null) {
                    view.setVisibility(8);
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                if (z) {
                    View view = this.a.e;
                    if (view != null) {
                        view.setVisibility(0);
                        return;
                    }
                    return;
                }
                View view2 = this.a.contentView;
                if (view2 == null) {
                    return;
                }
                view2.setVisibility(8);
            }
        });
        translateAnimation.setDuration(200L);
        translateAnimation.setFillAfter(true);
        if (z) {
            f3 = 0.0f;
            f4 = 180.0f;
        } else {
            f3 = 180.0f;
            f4 = 0.0f;
        }
        RotateAnimation rotateAnimation = new RotateAnimation(f3, f4, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(200L);
        rotateAnimation.setFillAfter(true);
        ConstraintLayout constraintLayout = this.g;
        if (constraintLayout != null) {
            constraintLayout.startAnimation(translateAnimation);
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.startAnimation(rotateAnimation);
        }
    }
}
