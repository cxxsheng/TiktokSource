package X;

import Y.AContinuationS5S0300100_21;
import Y.AUListenerS219S0200000_21;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.discover.mixfeed.components.header.avatar.view.SearchLiveCircleView;
import com.ss.android.ugc.aweme.experiment.AvatarAnimOptimizeExperiment;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.functions.Consumer;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0YTt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C879060YTt {
    public static final /* synthetic */ int LJIILIIL = 0;
    public final View LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public C864030XoE LIZLLL;
    public final View LJ;
    public final SearchLiveCircleView LJFF;
    public ValueAnimator LJI;
    public ValueAnimator LJII;
    public AnimatorSet LJIIIIZZ;
    public Consumer<C787460Uo1> LJIIIZ;
    public final boolean LJIIJ;
    public boolean LJIIJJI;
    public final ViewOnAttachStateChangeListenerC864040XoF LJIIL;

    public final void LIZIZ() {
        Activity activity;
        C864030XoE c864030XoE;
        LIZ(0);
        if (SettingsManager.getInstance().getIntValue("aweme_comment_fluency_opt_live_avatar_setting", 1) != 1) {
            C864030XoE c864030XoE2 = this.LIZLLL;
            if (c864030XoE2 != null) {
                Intrinsics.checkNotNull(c864030XoE2);
                this.LIZJ = c864030XoE2.LJ;
            }
            if (!this.LIZJ) {
                AnimatorSet animatorSet = this.LJIIIIZZ;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.LIZIZ = false;
                }
                LIZ(8);
                if (this.LJIIIZ != null && (c864030XoE = this.LIZLLL) != null && !TextUtils.isEmpty(c864030XoE.LIZ)) {
                    try {
                        Consumer<C787460Uo1> consumer = this.LJIIIZ;
                        Intrinsics.checkNotNull(consumer);
                        Lazy lazy = SearchTools.LIZ;
                        C864030XoE c864030XoE3 = this.LIZLLL;
                        Intrinsics.checkNotNull(c864030XoE3);
                        String str = c864030XoE3.LIZ;
                        Intrinsics.checkNotNullParameter(str, "str");
                        consumer.accept(new C787460Uo1(SearchTools.LJIL(str, 0L), 0L));
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.com7.he.ava.v.sea95", "stani", "java/lang/Exception", ProfileManager.VERSION);
                        return;
                    }
                }
                return;
            }
            if (!this.LIZIZ) {
                if (this.LJI == null) {
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 1000);
                    this.LJI = valueAnimatorOfInt;
                    if (valueAnimatorOfInt != null) {
                        valueAnimatorOfInt.setRepeatCount(-1);
                        valueAnimatorOfInt.setRepeatMode(1);
                        valueAnimatorOfInt.addUpdateListener(new AUListenerS219S0200000_21(this, 0));
                    }
                }
                if (this.LJII == null) {
                    ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(0, 1000);
                    this.LJII = valueAnimatorOfInt2;
                    if (valueAnimatorOfInt2 != null) {
                        valueAnimatorOfInt2.setRepeatCount(-1);
                        valueAnimatorOfInt2.setRepeatMode(1);
                        valueAnimatorOfInt2.setDuration(1000L);
                        valueAnimatorOfInt2.addUpdateListener(new AUListenerS219S0200000_21(this, 1));
                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt2, new AnimatorListenerAdapter() { // from class: X.0YTo
                            public DelegateAnimatorListener _d_p;
                            public int a;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animation) throws NumberFormatException {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                int i = this.a + 1;
                                this.a = i;
                                C879060YTt c879060YTt = this.b;
                                Consumer<C787460Uo1> consumer2 = c879060YTt.LJIIIZ;
                                if (consumer2 != null && i >= 120) {
                                    this.a = 0;
                                    C864030XoE c864030XoE4 = c879060YTt.LIZLLL;
                                    Intrinsics.checkNotNull(consumer2);
                                    c879060YTt.LIZJ(c864030XoE4, consumer2);
                                }
                            }
                        });
                    }
                }
                if (this.LJIIIIZZ == null) {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.LJIIIIZZ = animatorSet2;
                    Intrinsics.checkNotNull(animatorSet2);
                    animatorSet2.setDuration(1000L);
                    AnimatorSet animatorSet3 = this.LJIIIIZZ;
                    Intrinsics.checkNotNull(animatorSet3);
                    TimonTransmit.android_animation_Animator_addListener(animatorSet3, new AnimatorListenerAdapter() { // from class: X.0YTv
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            ValueAnimator valueAnimator = this.a.LJII;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            ValueAnimator valueAnimator2 = this.a.LJI;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            C879060YTt c879060YTt = this.a;
                            c879060YTt.LIZIZ = false;
                            c879060YTt.getClass();
                        }
                    });
                }
                if (this.LJIIJ && this.LJIIIIZZ != null) {
                    SearchLiveCircleView searchLiveCircleView = this.LJFF;
                    Context context = null;
                    if (searchLiveCircleView != null) {
                        Intrinsics.checkNotNull(searchLiveCircleView);
                        context = searchLiveCircleView.getContext();
                    }
                    if ((context instanceof Activity) && (activity = (Activity) context) != null && !activity.isDestroyed()) {
                        AnimatorSet animatorSet4 = this.LJIIIIZZ;
                        Intrinsics.checkNotNull(animatorSet4);
                        animatorSet4.play(this.LJI);
                        AnimatorSet animatorSet5 = this.LJIIIIZZ;
                        Intrinsics.checkNotNull(animatorSet5);
                        animatorSet5.play(this.LJII);
                        AnimatorSet animatorSet6 = this.LJIIIIZZ;
                        Intrinsics.checkNotNull(animatorSet6);
                        animatorSet6.start();
                        this.LIZIZ = true;
                    }
                }
                Consumer<C787460Uo1> consumer2 = this.LJIIIZ;
                if (consumer2 != null) {
                    LIZJ(this.LIZLLL, consumer2);
                }
            }
        }
    }

    public final void LIZ(int i) {
        if (i == 0) {
            SearchLiveCircleView searchLiveCircleView = this.LJFF;
            if (searchLiveCircleView != null) {
                searchLiveCircleView.setVisibility(0);
            }
            View view = this.LJ;
            if (view != null) {
                view.setVisibility(0);
                C563650Lwu.LIZ(view, 0.0f, 0.0f, (int) UIUtils.dip2Px(view.getContext(), 10.0f), 0);
                View view2 = this.LIZ;
                if (view2 != null && view != view2) {
                    view2.setVisibility(8);
                    return;
                }
                return;
            }
            return;
        }
        SearchLiveCircleView searchLiveCircleView2 = this.LJFF;
        if (searchLiveCircleView2 != null) {
            searchLiveCircleView2.setVisibility(8);
        }
        View view3 = this.LJ;
        if (view3 != this.LIZ && view3 != null) {
            view3.setVisibility(8);
        }
        View view4 = this.LIZ;
        if (view4 == null) {
            return;
        }
        view4.setVisibility(0);
    }

    public final void LIZJ(C864030XoE c864030XoE, Consumer<C787460Uo1> consumer) throws NumberFormatException {
        if (c864030XoE != null && !TextUtils.isEmpty(c864030XoE.LIZ)) {
            try {
                long j = Long.parseLong(c864030XoE.LIZ);
                if (c864030XoE.LJI) {
                    return;
                }
                Task.callInBackground(new Callable() { // from class: X.0Lkv
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return LiveOuterService.LLLLLLIL().LLLIILIL();
                    }
                }).continueWith(new AContinuationS5S0300100_21(this, c864030XoE, consumer, j, 0), Task.UI_THREAD_EXECUTOR);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.com7.he.ava.v.sea95", "trreflivsta1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0XoF, android.view.View$OnAttachStateChangeListener] */
    public C879060YTt(final boolean z, View liveAvatarView, CircleImageView circleImageView, SearchLiveCircleView circleView) {
        Intrinsics.checkNotNullParameter(liveAvatarView, "liveAvatarView");
        Intrinsics.checkNotNullParameter(circleView, "circleView");
        this.LIZ = circleImageView;
        this.LJ = liveAvatarView;
        this.LJFF = circleView;
        this.LJIIJ = true;
        this.LJIIJJI = true;
        ?? r2 = new View.OnAttachStateChangeListener() { // from class: X.0XoF
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                if (z) {
                    this.LIZIZ();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                C879060YTt c879060YTt = this;
                AnimatorSet animatorSet = c879060YTt.LJIIIIZZ;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    c879060YTt.LIZIZ = false;
                }
                c879060YTt.LIZ(8);
            }
        };
        this.LJIIL = r2;
        boolean z2 = LiveOuterService.LLLLLLIL().isLiveAvailable() && z;
        this.LIZJ = z2;
        circleView.setVisibility(z2 ? 0 : 8);
        liveAvatarView.addOnAttachStateChangeListener(r2);
        Context context = liveAvatarView.getContext();
        if ((context instanceof FragmentActivity) && (context instanceof InterfaceC1181330gjo) && C1IUN.LIZJ.LLJJIII()) {
            ((ComponentActivity) context).getLifecycle().addObserver(new ByteXGenericLifecycleObserver(this) { // from class: X.0YTu
                public final WeakReference<C879060YTt> a;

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
                public final void onDestroy() {
                    C879060YTt c879060YTt;
                    AnimatorSet animatorSet;
                    WeakReference<C879060YTt> weakReference = this.a;
                    if (weakReference != null && (c879060YTt = weakReference.get()) != null && (animatorSet = c879060YTt.LJIIIIZZ) != null) {
                        animatorSet.cancel();
                        c879060YTt.LIZIZ = false;
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
                public final void onPause() {
                    C879060YTt c879060YTt;
                    if (this.a != null && AvatarAnimOptimizeExperiment.LIZ() && (c879060YTt = this.a.get()) != null) {
                        c879060YTt.LJIIJJI = false;
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                public final void onResume() {
                    C879060YTt c879060YTt;
                    if (this.a != null && AvatarAnimOptimizeExperiment.LIZ() && (c879060YTt = this.a.get()) != null) {
                        c879060YTt.LJIIJJI = true;
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(this, "controller");
                    this.a = new WeakReference<>(this);
                }
            });
        }
    }
}
