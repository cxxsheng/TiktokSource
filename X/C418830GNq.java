package X;

import Y.AObjectS282S0100000_9;
import Y.AUListenerS195S0100000_9;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.animation.LinearInterpolator;
import android.widget.ProgressBar;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingScene;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcClickType;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordNewActivity;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* renamed from: X.0GNq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C418830GNq extends UIStateComponent<C0GYT, C418770GNk, C418820GNp> implements InterfaceC680210QfQ, C0GYT {
    public static final /* synthetic */ KProperty<Object>[] o;
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final int c;
    public final C694510R5y<Boolean> d;
    public final C694510R5y<Unit> e;
    public final C694510R5y<C418330GLs> f;
    public final C680160QfL g;
    public AnimatorSet h;
    public ValueAnimator i;
    public ValueAnimator j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Function0<C418770GNk> f1568m;
    public final Function0<C418820GNp> n;

    @Override // X.C0GYT
    public final C694510R5y LIZLLL() {
        return this.d;
    }

    @Override // X.C0GYT
    public final C694510R5y<C418330GLs> LLLLJI() {
        return this.f;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C418770GNk> getDefaultStates() {
        return this.f1568m;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C418820GNp> getSceneActions() {
        return this.n;
    }

    @Override // X.C0GYT
    public final C694510R5y kc0() {
        return this.e;
    }

    @Override // X.C0GYT
    public final C418690GNc Qq() {
        return (C418690GNc) this.l.getValue();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        this.f.observe(this, new AObjectS282S0100000_9(this, 61));
    }

    public final UnifyAIGCEditLoadingScene s0() {
        return (UnifyAIGCEditLoadingScene) this.k.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C418830GNq.class, "stickerRootApi", "getStickerRootApi()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        o = new KProperty[]{propertyReference1Impl};
    }

    public final boolean gg() {
        AnimatorSet animatorSet;
        if (this.b.isShowing(s0()) || ((animatorSet = this.h) != null && animatorSet.isRunning())) {
            return true;
        }
        return false;
    }

    public final void show() {
        u0("[show]");
        if (!this.b.isAdded(s0())) {
            this.b.add(this.c, s0(), "unify_loading");
        } else {
            this.b.show(s0());
        }
    }

    public final void u0(String str) {
        C1G59.LJIILJJIL(C0GGY.LIZIZ, "RecordAIGCLoadingComponent", str);
    }

    public C418830GNq(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = parentScene;
        this.c = R.id.voj;
        this.d = new C694510R5y<>();
        this.e = new C694510R5y<>();
        this.f = new C694510R5y<>();
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC688630Qt0.class);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 539));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 538));
        this.f1568m = new ALambdaS840S0100000_9(this, 536);
        this.n = new ALambdaS840S0100000_9(this, 540);
    }

    public final void t0(AigcClickType aigcClickType, final Function0<Unit> function0) {
        int progress;
        if (!gg()) {
            return;
        }
        if (aigcClickType != AigcClickType.NEXT) {
            u0("[hide]");
            if (this.b.isAdded(s0())) {
                s0().LLJJIJIIJIL();
                setState(new ALambdaS893S0100000_9(this, 1110));
                this.b.hide(s0());
            }
            this.d.LJI(Boolean.FALSE);
            return;
        }
        u0("[finishAnimator]");
        if (this.i == null) {
            ProgressBar progressBar = (ProgressBar) s0().findViewById(R.id.progress);
            if (progressBar != null) {
                progress = progressBar.getProgress();
            } else {
                progress = 0;
            }
            ValueAnimator duration = ValueAnimator.ofInt(progress, 100).setDuration(500L);
            duration.setRepeatCount(0);
            duration.addUpdateListener(new AUListenerS195S0100000_9(this, 10));
            duration.setInterpolator(new LinearInterpolator());
            Intrinsics.checkNotNull(duration);
            TimonTransmit.android_animation_Animator_addListener(duration, new Animator.AnimatorListener() { // from class: X.0GNr
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Function0 function02;
                    Activity validTopActivity = ActivityStack.getValidTopActivity();
                    if ((validTopActivity instanceof VideoRecordNewActivity) && !validTopActivity.isDestroyed() && !validTopActivity.isFinishing() && (function02 = function0) != null) {
                        function02.invoke();
                    }
                }
            });
            this.i = duration;
        }
        if (this.j == null) {
            ValueAnimator duration2 = ValueAnimator.ofInt(5000, 1).setDuration(5000L);
            duration2.setRepeatCount(0);
            duration2.setInterpolator(new LinearInterpolator());
            this.j = duration2;
        }
        if (this.h == null) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(this.i, this.j);
            this.h = animatorSet;
        }
        s0().LLJJIJIIJIL();
        AnimatorSet animatorSet2 = this.h;
        Intrinsics.checkNotNull(animatorSet2);
        if (!animatorSet2.isRunning()) {
            u0("[finishAnimator] hideLoadingAnimator start");
            AnimatorSet animatorSet3 = this.h;
            if (animatorSet3 != null) {
                animatorSet3.start();
                return;
            }
            return;
        }
        ValueAnimator valueAnimator = this.i;
        Intrinsics.checkNotNull(valueAnimator);
        if (valueAnimator.isRunning()) {
            return;
        }
        u0("[finishAnimator] loadingEndAnimator start");
        ValueAnimator valueAnimator2 = this.i;
        if (valueAnimator2 == null) {
            return;
        }
        valueAnimator2.start();
    }
}
