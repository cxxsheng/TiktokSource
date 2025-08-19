package X;

import Y.ACListenerS29S0300000_29;
import Y.ATListenerS451S0200000_29;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.listen.v2.experiment.ManualRadioModeExperiment;
import com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter;
import com.ss.android.ugc.aweme.listen.v2.widget.RoundImageView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0mR7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1400380mR7 extends ListenAwemeBasePresenter {
    public C0BD3 i;
    public View j;
    public LottieAnimationView k;
    public ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public View f3313m;
    public final C1400370mR6 n;

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public final void b0() {
        C1400400mR9 c1400400mR9Y = Y();
        if (c1400400mR9Y == null) {
            return;
        }
        d0(c1400400mR9Y.g);
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        Lifecycle lifecycle;
        super.onUnBind();
        LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(getView());
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this.n);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0mR6] */
    public C1400380mR7(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.n = new LifecycleEventObserver() { // from class: X.0mR6
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                C1400400mR9 c1400400mR9Y;
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (C277340AnB.LIZ[event.ordinal()] != 1 || (c1400400mR9Y = this.a.Y()) == null) {
                    return;
                }
                this.a.d0(c1400400mR9Y.g);
            }
        };
    }

    public final void d0(boolean z) {
        C0BD3 c0bd3 = this.i;
        if (c0bd3 != null) {
            c0bd3.LIZ(z, !z);
        }
        if (z) {
            View view = this.j;
            if (view != null) {
                view.setVisibility(0);
            }
            LottieAnimationView lottieAnimationView = this.k;
            if (lottieAnimationView != null && lottieAnimationView.getVisibility() == 4) {
                LottieAnimationView lottieAnimationView2 = this.k;
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.setVisibility(0);
                }
                LottieAnimationView lottieAnimationView3 = this.k;
                if (lottieAnimationView3 != null) {
                    lottieAnimationView3.playAnimation();
                }
            }
        } else {
            View view2 = this.j;
            if (view2 != null) {
                C0YTW.LIZIZ(view2);
            }
            LottieAnimationView lottieAnimationView4 = this.k;
            if (lottieAnimationView4 != null) {
                C0YTW.LIZIZ(lottieAnimationView4);
            }
            LottieAnimationView lottieAnimationView5 = this.k;
            if (lottieAnimationView5 != null) {
                lottieAnimationView5.cancelAnimation();
            }
        }
        if (ManualRadioModeExperiment.LIZ().LJ() == 1) {
            if (z) {
                ImageView imageView = this.l;
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                View view3 = this.f3313m;
                if (view3 != null) {
                    C0YTW.LIZIZ(view3);
                    return;
                }
                return;
            }
            View view4 = this.f3313m;
            if (view4 == null) {
                return;
            }
            view4.setVisibility(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public final void Z(C20140813kZ c20140813kZ) {
        Lifecycle lifecycle;
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.n5t);
        if (viewStub != null) {
            int iLIZ = ManualRadioModeExperiment.LIZ().LIZ();
            if (iLIZ != 0) {
                if (iLIZ == 1) {
                    viewStub.setLayoutResource(R.layout.__res_0x7f0d21da);
                    ViewGroup.LayoutParams layoutParams = viewStub.getLayoutParams();
                    double d = 24;
                    layoutParams.width = UnitUtils.dp2px(d);
                    layoutParams.height = UnitUtils.dp2px(d);
                }
            } else {
                viewStub.setLayoutResource(R.layout.__res_0x7f0d21d9);
                ViewGroup.LayoutParams layoutParams2 = viewStub.getLayoutParams();
                layoutParams2.width = UnitUtils.dp2px(76);
                layoutParams2.height = UnitUtils.dp2px(32);
            }
            viewStub.inflate();
        }
        C1400400mR9 c1400400mR9Y = Y();
        if (c1400400mR9Y == null) {
            return;
        }
        this.i = (C0BD3) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.n5s);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.n5z);
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        ((RoundImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).LIZJ(iRoundToInt, iRoundToInt, iRoundToInt, iRoundToInt);
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.n4__res_0x7f0a5e62);
        this.k = lottieAnimationView;
        if (lottieAnimationView != null) {
            lottieAnimationView.setAnimation("listen_aweme_radio_mode_lottie.json");
        }
        this.l = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.n3__res_0x7f0a5e37);
        this.f3313m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.n5r);
        C0BD3 c0bd3 = this.i;
        if (c0bd3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0bd3, new ACListenerS29S0300000_29(c20140813kZ, this, c1400400mR9Y, 2));
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(getView(), new ATListenerS451S0200000_29(this, c1400400mR9Y, 2));
        LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(getView());
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this.n);
        }
    }
}
