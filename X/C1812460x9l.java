package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS73S0100000_36;
import Y.AUListenerS228S0200000_36;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.fusion.XrAvCallActivity;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0x9l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1812460x9l {
    public final Context LIZ;
    public final FrameLayout LIZIZ;
    public final View LIZJ;
    public final String LIZLLL;
    public final XrRoomInfo LJ;
    public final Function1<View, Unit> LJFF;
    public final Lazy LJI;
    public View LJII;
    public volatile ValueAnimator LJIIIIZZ;
    public volatile ValueAnimator LJIIIZ;
    public final Function0<Unit> LJIIJ;

    public final void LIZIZ(final Function0<Unit> function) {
        final Integer numValueOf;
        Intrinsics.checkNotNullParameter(function, "function");
        this.LIZIZ.setVisibility(0);
        String str = this.LIZLLL;
        if (Intrinsics.areEqual(str, "feedShareScene")) {
            numValueOf = Integer.valueOf(R.layout.__res_0x7f0d4530);
        } else if (Intrinsics.areEqual(str, "effectGameScene")) {
            numValueOf = Integer.valueOf(R.layout.__res_0x7f0d451e);
        } else {
            numValueOf = null;
        }
        TimonTransmit.android_view_View_post(this.LIZIZ, new Runnable() { // from class: X.0x9k
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Integer num = numValueOf;
                if (num != null) {
                    C1812460x9l c1812460x9l = this;
                    c1812460x9l.LJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c1812460x9l.LIZ), num.intValue(), c1812460x9l.LIZIZ, false);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(new ViewGroup.LayoutParams(-1, -1));
                    layoutParams.gravity = 80;
                    c1812460x9l.LIZIZ.addView(c1812460x9l.LJII, layoutParams);
                    View view = c1812460x9l.LJII;
                    if (view != null) {
                        view.setTranslationY(C1814120xCR.LIZ(266).intValue());
                    }
                    View view2 = c1812460x9l.LJII;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                    View view3 = c1812460x9l.LJII;
                    if (view3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.cjk), new ACListenerS40S0100000_2(c1812460x9l, 992));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.zj1), new ACListenerS73S0100000_36(c1812460x9l, 0));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.vul), new ACListenerS73S0100000_36(c1812460x9l, 1));
                    }
                }
                function.invoke();
            }
        });
    }

    public static void LIZ(C1812460x9l c1812460x9l) {
        AFLambdaS334S0000000_36 animateDone = AFLambdaS334S0000000_36.get$arr$(68);
        c1812460x9l.getClass();
        Intrinsics.checkNotNullParameter(animateDone, "animateDone");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1812460x9l.LIZJ, null);
        c1812460x9l.LIZJ.setClickable(false);
        c1812460x9l.LIZJ.setVisibility(8);
        if (c1812460x9l.LJIIIIZZ != null) {
            ValueAnimator valueAnimator = c1812460x9l.LJIIIIZZ;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            c1812460x9l.LJIIIIZZ = null;
        }
        c1812460x9l.LJIIIZ = ObjectAnimator.ofFloat(0.0f, 1.0f);
        ValueAnimator valueAnimator2 = c1812460x9l.LJIIIZ;
        if (valueAnimator2 != null) {
            valueAnimator2.setInterpolator((Interpolator) c1812460x9l.LJI.getValue());
        }
        ValueAnimator valueAnimator3 = c1812460x9l.LJIIIZ;
        if (valueAnimator3 != null) {
            valueAnimator3.setDuration(240L);
        }
        ValueAnimator valueAnimator4 = c1812460x9l.LJIIIZ;
        if (valueAnimator4 != null) {
            valueAnimator4.addUpdateListener(new AUListenerS228S0200000_36(c1812460x9l, animateDone, 1));
        }
        ValueAnimator valueAnimator5 = c1812460x9l.LJIIIZ;
        if (valueAnimator5 != null) {
            valueAnimator5.start();
        }
    }

    public static void LIZJ(C1812460x9l c1812460x9l) {
        AFLambdaS334S0000000_36 animateDone = AFLambdaS334S0000000_36.get$arr$(69);
        Intrinsics.checkNotNullParameter(animateDone, "animateDone");
        if (c1812460x9l.LJIIIZ != null) {
            ValueAnimator valueAnimator = c1812460x9l.LJIIIZ;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            c1812460x9l.LJIIIZ = null;
        }
        c1812460x9l.LJIIIIZZ = ObjectAnimator.ofFloat(1.0f, 0.0f);
        ValueAnimator valueAnimator2 = c1812460x9l.LJIIIIZZ;
        if (valueAnimator2 != null) {
            valueAnimator2.setInterpolator((Interpolator) c1812460x9l.LJI.getValue());
        }
        ValueAnimator valueAnimator3 = c1812460x9l.LJIIIIZZ;
        if (valueAnimator3 != null) {
            valueAnimator3.setDuration(300L);
        }
        ValueAnimator valueAnimator4 = c1812460x9l.LJIIIIZZ;
        if (valueAnimator4 != null) {
            valueAnimator4.addUpdateListener(new AUListenerS228S0200000_36(c1812460x9l, animateDone, 2));
        }
        ValueAnimator valueAnimator5 = c1812460x9l.LJIIIIZZ;
        if (valueAnimator5 != null) {
            valueAnimator5.start();
        }
    }

    public C1812460x9l(XrAvCallActivity appActivity, FrameLayout mRootView, View clickView, String currentScene, XrRoomInfo xrRoomInfo, Function1 openCamera) {
        Intrinsics.checkNotNullParameter(appActivity, "appActivity");
        Intrinsics.checkNotNullParameter(mRootView, "mRootView");
        Intrinsics.checkNotNullParameter(clickView, "clickView");
        Intrinsics.checkNotNullParameter(currentScene, "currentScene");
        Intrinsics.checkNotNullParameter(openCamera, "openCamera");
        this.LIZ = appActivity;
        this.LIZIZ = mRootView;
        this.LIZJ = clickView;
        this.LIZLLL = currentScene;
        this.LJ = xrRoomInfo;
        this.LJFF = openCamera;
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(67));
        this.LJIIJ = new ALambdaS833S0100000_2(this, 144);
    }
}
