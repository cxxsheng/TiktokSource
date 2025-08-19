package X;

import Y.ACallableS219S0000000_19;
import Y.AContinuationS5S0300100_21;
import Y.AObjectS312S0100000_21;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.experiment.AvatarAnimOptimizeExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.ui.LiveCircleView;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import io.reactivex.functions.Consumer;
import java.lang.ref.WeakReference;
import t.TimonTransmit;

/* renamed from: X.0YU2, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0YU2 {
    public static boolean LJIJ = false;
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public User LIZLLL;
    public View LJ;
    public View LJFF;
    public LiveCircleView LJI;
    public ValueAnimator LJII;
    public ValueAnimator LJIIIIZZ;
    public AnimatorSet LJIIIZ;
    public boolean LJIIJ;
    public Consumer<C787460Uo1> LJIIJJI;
    public Aweme LJIIL;
    public boolean LJIILIIL;
    public String LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public final C0YU5 LJIIZILJ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0YU5] */
    public C0YU2() {
        this.LJIILIIL = true;
        this.LJIILLIIL = true;
        this.LJIIZILJ = new View.OnAttachStateChangeListener() { // from class: X.0YU5
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view) {
                this.a.LJII();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view) {
                C0YU2 c0yu2 = this.a;
                if (c0yu2.LIZJ) {
                    c0yu2.LJFF();
                }
            }
        };
    }

    public final void LIZJ() {
        AnimatorSet animatorSet = this.LJIIIZ;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.LIZIZ = false;
            this.LIZ = false;
            LJIJ = false;
        }
    }

    public final void LJII() {
        LIZJ();
        LIZLLL(8);
    }

    public final void LJFF() {
        LIZLLL(0);
        if (SettingsManager.getInstance().getIntValue("aweme_comment_fluency_opt_live_avatar_setting", 1) == 1 || this.LJIIJ) {
            return;
        }
        LJI();
    }

    public final void LJI() {
        Context context;
        User user;
        if (this.LJIIJ) {
            return;
        }
        boolean zLJ = LJ(this.LIZLLL);
        this.LIZJ = zLJ;
        if (!zLJ) {
            LJII();
            if (this.LJIIJJI != null && (user = this.LIZLLL) != null && !TextUtils.isEmpty(user.getUid())) {
                try {
                    this.LJIIJJI.accept(new C787460Uo1(Long.parseLong(this.LIZLLL.getUid()), 0L));
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.AvatarBorderViewController", "stani", "java/lang/Exception", ProfileManager.VERSION);
                    return;
                }
            }
            return;
        }
        if (this.LIZIZ) {
            return;
        }
        if (this.LJII == null) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 800);
            this.LJII = valueAnimatorOfInt;
            valueAnimatorOfInt.setRepeatCount(-1);
            this.LJII.setRepeatMode(1);
            this.LJII.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0YTy
                public final C879120YTz a = new C879120YTz();

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float f;
                    if (this.a.LIZ() || !this.b.LJIILLIIL) {
                        return;
                    }
                    ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    if (animatedFraction <= 0.5f) {
                        f = 1.0f - ((animatedFraction / 0.5f) * 0.08f);
                    } else {
                        f = 0.92f + (((animatedFraction - 0.5f) / 0.5f) * 0.08f);
                    }
                    View view = this.b.LJ;
                    if (view != null) {
                        view.setScaleX(f);
                        this.b.LJ.setScaleY(f);
                    }
                }
            });
        }
        if (this.LJIIIIZZ == null) {
            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(0, 800);
            this.LJIIIIZZ = valueAnimatorOfInt2;
            valueAnimatorOfInt2.setRepeatCount(-1);
            this.LJIIIIZZ.setRepeatMode(1);
            this.LJIIIIZZ.setDuration(800L);
            this.LJIIIIZZ.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0YU0
                public final C879120YTz a = new C879120YTz();

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    int iIntValue;
                    if (!this.a.LIZ() && this.b.LJIILLIIL && (iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue()) >= 0 && iIntValue <= 640) {
                        float f = (iIntValue * 1.0f) / 640.0f;
                        LiveCircleView liveCircleView = this.b.LJI;
                        if (liveCircleView != null) {
                            liveCircleView.setFractionWithAlpha(f);
                        }
                    }
                }
            });
            TimonTransmit.android_animation_Animator_addListener(this.LJIIIIZZ, new AnimatorListenerAdapter() { // from class: X.0YU4
                public DelegateAnimatorListener _d_p;
                public int a;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) throws NumberFormatException {
                    int i = this.a + 1;
                    this.a = i;
                    C0YU2 c0yu2 = this.b;
                    Consumer<C787460Uo1> consumer = c0yu2.LJIIJJI;
                    if (consumer != null && i >= 120) {
                        this.a = 0;
                        c0yu2.LJIIIIZZ(c0yu2.LIZLLL, consumer);
                    }
                }
            });
        }
        if (this.LJIIIZ == null) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.LJIIIZ = animatorSet;
            animatorSet.setDuration(800L);
            TimonTransmit.android_animation_Animator_addListener(this.LJIIIZ, new AnimatorListenerAdapter() { // from class: X.0YU3
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    ValueAnimator valueAnimator = this.a.LJIIIIZZ;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator valueAnimator2 = this.a.LJII;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    C0YU2 c0yu2 = this.a;
                    c0yu2.LIZIZ = false;
                    c0yu2.LIZ = false;
                    C0YU2.LJIJ = false;
                }
            });
        }
        if (this.LJIILIIL && this.LJIIIZ != null) {
            LiveCircleView liveCircleView = this.LJI;
            if (liveCircleView != null) {
                context = liveCircleView.getContext();
            } else {
                context = null;
            }
            if (!(context instanceof InterfaceC1181330gjo) || C1IUN.LIZJ.b(context)) {
                this.LJIIIZ.play(this.LJII);
                this.LJIIIZ.play(this.LJIIIIZZ);
                this.LJIIIZ.start();
                this.LIZ = true;
                this.LIZIZ = true;
                LJIJ = true;
            }
        }
        Consumer<C787460Uo1> consumer = this.LJIIJJI;
        if (consumer != null) {
            LJIIIIZZ(this.LIZLLL, consumer);
        }
    }

    public final void LIZLLL(int i) {
        if (i == 0) {
            LiveCircleView liveCircleView = this.LJI;
            if (liveCircleView != null) {
                liveCircleView.setVisibility(0);
            }
            View view = this.LJ;
            if (view != null) {
                view.setVisibility(0);
                C563650Lwu.LIZ(this.LJ, 0.0f, 0.0f, (int) UIUtils.dip2Px(this.LJ.getContext(), 10.0f), 0);
                View view2 = this.LJFF;
                if (view2 != null && this.LJ != view2) {
                    view2.setVisibility(8);
                    return;
                }
                return;
            }
            return;
        }
        LiveCircleView liveCircleView2 = this.LJI;
        if (liveCircleView2 != null) {
            liveCircleView2.setVisibility(8);
        }
        View view3 = this.LJ;
        if (view3 != null && view3 != this.LJFF) {
            view3.setVisibility(8);
        }
        View view4 = this.LJFF;
        if (view4 == null) {
            return;
        }
        view4.setVisibility(0);
    }

    public final boolean LJ(User user) {
        Aweme aweme = this.LJIIL;
        if (aweme != null && aweme.isAd() && AwemeRawAdExtensions.LIZIZ(this.LJIIL).isCloseRoomIcon()) {
            return false;
        }
        if (user == null) {
            return this.LIZJ;
        }
        if (CommonAdDataBaseUtils.LJJLL(this.LJIIL)) {
            return true;
        }
        if (CommonAdDataBaseUtils.LJJJ(this.LJIIL) && !CommonAdDataBaseUtils.LJJLJ(this.LJIIL) && !CommonAdDataBaseUtils.LJJLIL(this.LJIIL)) {
            return false;
        }
        if ((!user.isLive() && !C928740aAP.LIZJ(user)) || C10W6.LJIIIZ() || ((user.isSecret() && !C10W6.LJIILIIL(user)) || user.isBlock())) {
            return false;
        }
        return true;
    }

    public final void LIZIZ(View view, View view2) {
        boolean z;
        int i = 0;
        if (LiveOuterService.LLLLLLIL().isLiveAvailable()) {
            z = true;
        } else {
            z = false;
        }
        this.LIZJ = z;
        this.LJ = view;
        view.removeOnAttachStateChangeListener(this.LJIIZILJ);
        view.addOnAttachStateChangeListener(this.LJIIZILJ);
        if (view2 instanceof LiveCircleView) {
            this.LJI = (LiveCircleView) view2;
        }
        if (!this.LIZJ) {
            i = 8;
        }
        view2.setVisibility(i);
    }

    public final void LJIIIIZZ(User user, Consumer<C787460Uo1> consumer) throws NumberFormatException {
        if (user != null && !TextUtils.isEmpty(user.getUid())) {
            try {
                long j = Long.parseLong(user.getUid());
                if (CommonAdDataBaseUtils.LJJLJ(this.LJIIL)) {
                    return;
                }
                Task.callInBackground(new ACallableS219S0000000_19(4)).continueWith(new AContinuationS5S0300100_21(this, user, consumer, j, 1), Task.UI_THREAD_EXECUTOR);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.AvatarBorderViewController", "trreflivsta1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final void LIZ(User user, Consumer consumer, Aweme aweme) {
        this.LJIIL = aweme;
        this.LIZLLL = user;
        this.LJIIJJI = consumer;
        this.LIZJ = LJ(user);
        this.LJ.removeOnAttachStateChangeListener(this.LJIIZILJ);
        this.LJ.addOnAttachStateChangeListener(this.LJIIZILJ);
        C928740aAP.LIZ(this.LIZLLL);
        if (this.LIZJ) {
            User user2 = this.LIZLLL;
            if ((user2 == null || user2.liveStatus != 3) && !C928740aAP.LJ(user) && !C928740aAP.LIZLLL(aweme)) {
                AwemePaasTargetUtilsKt.call(new AObjectS312S0100000_21(this, 0));
            } else {
                this.LJI.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0075FF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#15B1F4"));
            }
            this.LJI.postInvalidate();
            LJFF();
            Context context = this.LJ.getContext();
            if (context == null) {
                return;
            }
            if (aweme != null && aweme.getLiveRoom() != null) {
                this.LJ.setContentDescription(aweme.getLiveRoom().getTitle());
                return;
            } else {
                if (user != null) {
                    this.LJ.setContentDescription(context.getString(R.string.__res_0x7f11514e, UserNameUtils.LIZ(user)));
                    return;
                }
                return;
            }
        }
        LJII();
        this.LJ.setContentDescription(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0YU5, android.view.View$OnAttachStateChangeListener] */
    public C0YU2(boolean z, View view, View view2, LiveCircleView liveCircleView) {
        this.LJIILIIL = true;
        this.LJIILLIIL = true;
        ?? r2 = new View.OnAttachStateChangeListener() { // from class: X.0YU5
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view3) {
                this.a.LJII();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view3) {
                C0YU2 c0yu2 = this.a;
                if (c0yu2.LIZJ) {
                    c0yu2.LJFF();
                }
            }
        };
        this.LJIIZILJ = r2;
        this.LJ = view;
        this.LJFF = view2;
        this.LJI = liveCircleView;
        boolean z2 = LiveOuterService.LLLLLLIL().isLiveAvailable() && z;
        this.LIZJ = z2;
        liveCircleView.setVisibility(z2 ? 0 : 8);
        view.addOnAttachStateChangeListener(r2);
        Context context = view.getContext();
        if ((context instanceof FragmentActivity) && (context instanceof InterfaceC1181330gjo) && C1IUN.LIZJ.LLJJIII()) {
            ((ComponentActivity) context).getLifecycle().addObserver(new ByteXGenericLifecycleObserver(this) { // from class: X.0YTx
                public final WeakReference<C0YU2> a;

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

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public void onDestroy() {
                    C0YU2 c0yu2;
                    WeakReference<C0YU2> weakReference = this.a;
                    if (weakReference != null && (c0yu2 = weakReference.get()) != null) {
                        c0yu2.LIZJ();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
                public void onPause() {
                    C0YU2 c0yu2;
                    if (this.a != null && AvatarAnimOptimizeExperiment.LIZ() && (c0yu2 = this.a.get()) != null) {
                        c0yu2.LJIILLIIL = false;
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                public void onResume() {
                    C0YU2 c0yu2;
                    if (this.a != null && AvatarAnimOptimizeExperiment.LIZ() && (c0yu2 = this.a.get()) != null) {
                        c0yu2.LJIILLIIL = true;
                    }
                }

                {
                    this.a = new WeakReference<>(this);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0YU5, android.view.View$OnAttachStateChangeListener] */
    public C0YU2(boolean z, View view, View view2, LiveCircleView liveCircleView, int i) {
        this.LJIILIIL = true;
        this.LJIILLIIL = true;
        ?? r1 = new View.OnAttachStateChangeListener() { // from class: X.0YU5
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view3) {
                this.a.LJII();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view3) {
                C0YU2 c0yu2 = this.a;
                if (c0yu2.LIZJ) {
                    c0yu2.LJFF();
                }
            }
        };
        this.LJIIZILJ = r1;
        this.LJ = view;
        this.LJFF = view2;
        this.LJI = liveCircleView;
        this.LIZJ = LiveOuterService.LLLLLLIL().isLiveAvailable() && z;
        view.addOnAttachStateChangeListener(r1);
    }
}
