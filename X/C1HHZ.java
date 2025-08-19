package X;

import Y.AConsumerS138S0100000_51;
import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.FloatEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.closefriends.notes.EnableBubbleExp;
import com.ss.android.ugc.aweme.closefriends.notes.bubble.StrategyID;
import com.ss.android.ugc.aweme.closefriends.notes.view.MomentBubbleView;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1HHZ, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HHZ implements InterfaceC2359351HHe {
    public final Function1<Boolean, Unit> LIZ;
    public final Function0<Boolean> LIZIZ;
    public boolean LIZJ;
    public C1406900mbd LIZLLL;
    public final long LJ;
    public final RunnableC2359341HHd LJFF;
    public ValueAnimator LJI;
    public Disposable LJII;
    public MomentBubbleView LJIIIIZZ;

    @Override // X.InterfaceC2359351HHe
    public final boolean isValid() {
        return EnableBubbleExp.LIZ();
    }

    @Override // X.InterfaceC2359351HHe
    public final void unBind() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        C1406900mbd c1406900mbd = this.LIZLLL;
        if (c1406900mbd != null) {
            str = c1406900mbd.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append("] onDestroy");
        ALog.i("MomentBubbleCompatible", StringBuilderCache.release(sb));
        this.LIZLLL = null;
        ValueAnimator valueAnimator = this.LJI;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
        }
        ValueAnimator valueAnimator2 = this.LJI;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.LJI = null;
        Disposable disposable = this.LJII;
        if (disposable != null) {
            disposable.dispose();
        }
        LIZIZ();
    }

    public final void LIZIZ() {
        String str;
        String str2;
        C1HHX c1hhx;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        C1406900mbd c1406900mbd = this.LIZLLL;
        if (c1406900mbd != null) {
            str = c1406900mbd.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append("] dismissBubbleView ");
        sb.append(this.LIZJ);
        ALog.i("MomentBubbleCompatible", StringBuilderCache.release(sb));
        if (!this.LIZJ) {
            MomentBubbleView momentBubbleView = this.LJIIIIZZ;
            if (momentBubbleView != null) {
                momentBubbleView.LIZIZ(0.0f);
                return;
            }
            return;
        }
        MomentBubbleView momentBubbleView2 = this.LJIIIIZZ;
        if (momentBubbleView2 != null) {
            TimonTransmit.android_view_View_removeCallbacks(momentBubbleView2, this.LJFF);
            LIZJ(momentBubbleView2, false);
            this.LIZJ = false;
            C1406900mbd c1406900mbd2 = this.LIZLLL;
            if (c1406900mbd2 != null && (str2 = c1406900mbd2.LIZ) != null) {
                C1HHX c1hhxLIZIZ = C1HHW.LIZIZ(str2);
                if (c1hhxLIZIZ != null) {
                    c1hhx = C1HHX.LIZ(c1hhxLIZIZ, false, 0L, 0L, 0L, 25);
                } else {
                    c1hhx = new C1HHX(StrategyID.COLOR_RING, false, 0L, 0L, 0L, 24);
                }
                C1HHW.LIZLLL(str2, c1hhx);
            }
        }
    }

    @Override // X.InterfaceC2359351HHe
    public final void LIZ(C1406900mbd c1406900mbd) {
        MomentBubbleView momentBubbleView;
        if (c1406900mbd != null) {
            C1406900mbd c1406900mbd2 = this.LIZLLL;
            if (c1406900mbd2 != null && Intrinsics.areEqual(c1406900mbd.LIZ, c1406900mbd2.LIZ)) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(c1406900mbd.LIZ);
            sb.append("] bind");
            ALog.i("MomentBubbleCompatible", StringBuilderCache.release(sb));
            this.LIZLLL = c1406900mbd;
            PublishSubject<C1HHU> publishSubject = C1HHW.LIZ;
            StrategyID type = StrategyID.COLOR_RING;
            Intrinsics.checkNotNullParameter(type, "type");
            PublishSubject<C1HHU> publishSubject2 = C1HHW.LIZ;
            final ALambdaS935S0100000_51 aLambdaS935S0100000_51 = new ALambdaS935S0100000_51(type, 175);
            Observable<C1HHU> observableFilter = publishSubject2.filter(new Predicate(aLambdaS935S0100000_51) { // from class: X.1HHc
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS935S0100000_51, "function");
                    this.a = aLambdaS935S0100000_51;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            });
            Intrinsics.checkNotNullExpressionValue(observableFilter, "filter(...)");
            Disposable disposableSubscribe = observableFilter.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(this, 176), 32));
            if (IMProxy.get().getExperimentService().LJJIJL() && (momentBubbleView = this.LJIIIIZZ) != null) {
                Intrinsics.checkNotNull(disposableSubscribe);
                IMExtKt.autoDispose(disposableSubscribe, ViewTreeLifecycleOwner.get(momentBubbleView));
            }
            this.LJII = disposableSubscribe;
        }
    }

    public final void LIZJ(final MomentBubbleView momentBubbleView, final boolean z) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        C1406900mbd c1406900mbd = this.LIZLLL;
        if (c1406900mbd != null) {
            str = c1406900mbd.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append("] startShowOrHideBubble show: ");
        sb.append(z);
        ALog.i("MomentBubbleCompatible", StringBuilderCache.release(sb));
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new FloatEvaluator(), Integer.valueOf(!z ? 1 : 0), Integer.valueOf(z ? 1 : 0));
        this.LJI = valueAnimatorOfObject;
        if (valueAnimatorOfObject != null) {
            valueAnimatorOfObject.setDuration(250L);
        }
        ValueAnimator valueAnimator = this.LJI;
        if (valueAnimator != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimator, new Animator.AnimatorListener() { // from class: X.08eC
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    momentBubbleView.LIZJ(z);
                }
            });
        }
        ValueAnimator valueAnimator2 = this.LJI;
        if (valueAnimator2 != null) {
            valueAnimator2.addUpdateListener(new AUListenerS192S0100000_4(momentBubbleView, 60));
        }
        ValueAnimator valueAnimator3 = this.LJI;
        if (valueAnimator3 != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimator3, new Animator.AnimatorListener() { // from class: X.08eB
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    momentBubbleView.LIZ(z);
                }
            });
        }
        ValueAnimator valueAnimator4 = this.LJI;
        if (valueAnimator4 != null) {
            valueAnimator4.start();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.1HHd] */
    public C1HHZ(Context context, Function0 function0, Function1 function1) {
        LifecycleOwner lifecycleOwner;
        final Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = function1;
        this.LIZIZ = function0;
        this.LJ = 5000L;
        this.LJFF = new Runnable() { // from class: X.1HHd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZIZ();
            }
        };
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.1HHb
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    Disposable disposable = this.a.LJII;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    this.a.LJIIIIZZ = null;
                    lifecycle.removeObserver(this);
                }
            });
        }
    }
}
