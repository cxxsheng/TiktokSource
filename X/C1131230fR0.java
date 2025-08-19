package X;

import android.animation.Animator;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.rewarded_ad.pendant.AdTaskPendantView;
import com.ss.android.ugc.aweme.rewarded_ad.utils.RewardedAdTimer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.pendant.config.FloatStaySide;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fR0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1131230fR0 implements InterfaceC1141280fhD, ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int f = 0;
    public final Activity a;
    public final C1131240fR1 b;
    public final RewardedAdTimer c;
    public final AdTaskPendantView d;
    public final long e;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        LIZ("onPause");
        this.c.LJFF();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        LIZ("onResume");
        this.c.LJ(50L);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        LIZ("onDestroy");
        ComponentCallbacks2 componentCallbacks2 = this.a;
        if ((componentCallbacks2 instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) componentCallbacks2) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        RewardedAdTimer rewardedAdTimer = this.c;
        synchronized (rewardedAdTimer) {
            if (((ArrayList) rewardedAdTimer.LJ).contains(this)) {
                ((ArrayList) rewardedAdTimer.LJ).remove(this);
            }
        }
    }

    @Override // X.InterfaceC1141280fhD
    public final void onComplete() {
        String string;
        LIZ("onComplete");
        String strLIZJ = this.b.LIZJ();
        if (strLIZJ != null && strLIZJ.length() != 0) {
            string = this.b.LIZJ();
        } else {
            string = this.a.getString(R.string.__res_0x7f11029c);
        }
        Intrinsics.checkNotNull(string);
        this.d.setBannerText(string);
        AdTaskPendantView adTaskPendantView = this.d;
        ((LottieAnimationView) adTaskPendantView.a(R.id.lottie_view)).addAnimatorListener(new Animator.AnimatorListener() { // from class: X.0fR2
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZ("onComplete: lottie play start");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZ("onComplete: lottie play end");
                if (this.a.b.LIZIZ()) {
                    this.a.d.setVisibility(8);
                }
            }
        });
        ((LottieAnimationView) adTaskPendantView.a(R.id.lottie_view)).playAnimation();
        String strLIZLLL = this.b.LIZLLL();
        if (strLIZLLL != null && strLIZLLL.length() != 0) {
            DmtToast.makeNeutralToast(this.a, this.b.LIZLLL()).show();
        }
    }

    public final void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdTaskPendantPresenter");
        sb.append(hashCode());
        sb.append(' ');
        sb.append(str);
        StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1141280fhD
    public final void LJIILLIIL(float f2, long j) {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onProgressUpdate: milliseconds=");
        sb.append(j);
        sb.append(", progress=");
        sb.append(f2);
        LIZ(StringBuilderCache.release(sb));
        long seconds = this.e - TimeUnit.MILLISECONDS.toSeconds(j);
        String strLIZ = this.b.LIZ();
        if (strLIZ != null && strLIZ.length() != 0) {
            string = String.format(this.b.LIZ(), Arrays.copyOf(new Object[]{Long.valueOf(seconds)}, 1));
            Intrinsics.checkNotNullExpressionValue(string, "format(...)");
        } else {
            string = this.a.getString(R.string.__res_0x7f11029b, Long.valueOf(seconds));
        }
        Intrinsics.checkNotNull(string);
        this.d.setBannerText(string);
        this.d.setProgress(f2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1131230fR0(Activity activity, C1131240fR1 pendantData, RewardedAdTimer timer) throws Resources.NotFoundException {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pendantData, "pendantData");
        Intrinsics.checkNotNullParameter(timer, "timer");
        this.a = activity;
        this.b = pendantData;
        this.c = timer;
        this.e = TimeUnit.MILLISECONDS.toSeconds(timer.LIZIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init: activity=");
        sb.append(activity);
        LIZ(StringBuilderCache.release(sb));
        View viewInflate = LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d20c8, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.ss.android.ugc.aweme.rewarded_ad.pendant.AdTaskPendantView");
        AdTaskPendantView adTaskPendantView = (AdTaskPendantView) viewInflate;
        int dimensionPixelOffset = activity.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0700e4);
        int dimensionPixelOffset2 = activity.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0700e1);
        float dimensionPixelOffset3 = activity.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0700e3);
        float dimensionPixelOffset4 = activity.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0700e2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(adTaskPendantView, new ViewGroup.LayoutParams(dimensionPixelOffset, dimensionPixelOffset2));
        adTaskPendantView.LLZZZZ((UIUtils.getScreenWidth(activity) - dimensionPixelOffset) - dimensionPixelOffset3, (UIUtils.getScreenHeight(activity) - dimensionPixelOffset2) - dimensionPixelOffset4);
        adTaskPendantView.LLZZZIL(dimensionPixelOffset3, dimensionPixelOffset3, dimensionPixelOffset3, dimensionPixelOffset3);
        adTaskPendantView.setCanDrag(true);
        adTaskPendantView.setStaySide(FloatStaySide.SideAuto);
        this.d = adTaskPendantView;
        adTaskPendantView.setBannerTextColor(pendantData.LJI());
        adTaskPendantView.setLottie(pendantData.LJFF());
        ((ViewGroup) activity.findViewById(android.R.id.content)).addView(adTaskPendantView);
        timer.LIZJ(this);
        if ((activity instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) activity) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }
}
