package X;

import android.animation.Animator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cpu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1031350cpu extends FrameLayout implements InterfaceC1031370cpw, InterfaceC1552440qON {
    public static final /* synthetic */ int e = 0;
    public Map<Integer, View> a;
    public Function1<? super Boolean, Unit> b;
    public C1033370ctA c;
    public boolean d;

    @Override // X.InterfaceC1031370cpw
    public final void LIZIZ(int i, boolean z) {
    }

    @Override // X.InterfaceC1552440qON
    public final void LIZ() {
        this.d = true;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = animate();
        Intrinsics.checkNotNullExpressionValue(viewPropertyAnimatorAnimate, "animate(...)");
        final ViewPropertyAnimator viewPropertyAnimatorLJFF = LJFF(viewPropertyAnimatorAnimate, this.c.LIZIZ, r3.LIZJ, r3.LIZLLL);
        viewPropertyAnimatorLJFF.setDuration(200L);
        viewPropertyAnimatorLJFF.setListener(new Animator.AnimatorListener() { // from class: X.0cpt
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
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                viewPropertyAnimatorLJFF.setListener(null);
                C1031350cpu c1031350cpu = this;
                Function1<? super Boolean, Unit> function1 = c1031350cpu.b;
                if (function1 != null) {
                    function1.invoke(Boolean.valueOf(c1031350cpu.d));
                }
            }
        });
        viewPropertyAnimatorLJFF.start();
    }

    @Override // X.InterfaceC1552440qON
    public final void LIZJ() {
        setVisibility(0);
        ViewPropertyAnimator viewPropertyAnimatorAnimate = animate();
        Intrinsics.checkNotNullExpressionValue(viewPropertyAnimatorAnimate, "animate(...)");
        ViewPropertyAnimator viewPropertyAnimatorLJFF = LJFF(viewPropertyAnimatorAnimate, this.c.LIZIZ, 0.0f, 0.0f);
        viewPropertyAnimatorLJFF.setDuration(200L);
        viewPropertyAnimatorLJFF.start();
        this.d = true;
    }

    @Override // X.InterfaceC1552440qON
    public final void LIZLLL() {
        this.d = false;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = animate();
        Intrinsics.checkNotNullExpressionValue(viewPropertyAnimatorAnimate, "animate(...)");
        final ViewPropertyAnimator viewPropertyAnimatorLJFF = LJFF(viewPropertyAnimatorAnimate, this.c.LIZIZ, r3.LIZJ, r3.LIZLLL);
        viewPropertyAnimatorLJFF.setDuration(200L);
        viewPropertyAnimatorLJFF.setListener(new Animator.AnimatorListener() { // from class: X.0cps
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
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                viewPropertyAnimatorLJFF.setListener(null);
                C1031350cpu c1031350cpu = this;
                Function1<? super Boolean, Unit> function1 = c1031350cpu.b;
                if (function1 != null) {
                    function1.invoke(Boolean.valueOf(c1031350cpu.d));
                }
                this.setVisibility(4);
            }
        });
        viewPropertyAnimatorLJFF.start();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1031350cpu(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.c = new C1033370ctA(0);
        this.d = true;
    }

    public final View LJ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.e.co.bul.vie3.BottomUpLayout", "com_bytedance_android_ec_core_bullet_views_BottomUpLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static ViewPropertyAnimator LJFF(ViewPropertyAnimator viewPropertyAnimator, boolean z, float f, float f2) {
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        String str;
        if (z) {
            viewPropertyAnimatorTranslationY = viewPropertyAnimator.translationX(f2);
            str = "translationX(...)";
        } else {
            viewPropertyAnimatorTranslationY = viewPropertyAnimator.translationY(f);
            str = "translationY(...)";
        }
        Intrinsics.checkNotNullExpressionValue(viewPropertyAnimatorTranslationY, str);
        return viewPropertyAnimatorTranslationY;
    }
}
