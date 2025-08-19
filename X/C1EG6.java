package X;

import Y.AUListenerS231S0100000_49;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1EG6, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EG6 implements InterfaceC918150ZtK<String, View> {
    public float LIZ;
    public int LIZIZ;
    public final String LIZJ;
    public final GradientDrawable LIZLLL;
    public final View LJ;
    public final TextSwitcher LJFF;
    public AnimatorSet LJI;

    @Override // X.InterfaceC918150ZtK
    public final void LIZ() {
        this.LIZ = 8.0f;
        this.LIZIZ = 1;
    }

    public C1EG6(View parentContext) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(parentContext, "parentContext");
        this.LIZ = 9.0f;
        this.LIZIZ = 1;
        this.LIZJ = "#E6FFFFFF";
        Drawable drawableMutate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentContext, R.id.ka__res_0x7f0a4649).getBackground().mutate();
        Intrinsics.checkNotNull(drawableMutate, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        this.LIZLLL = (GradientDrawable) drawableMutate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentContext, R.id.kba);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentContext, R.id.h___res_0x7f0a3992);
        final TextSwitcher textSwitcher = (TextSwitcher) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(textSwitcher.getContext(), R.anim.__res_0x7f01031c);
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(textSwitcher.getContext(), R.anim.__res_0x7f01031d);
        textSwitcher.setMeasureAllChildren(false);
        textSwitcher.setInAnimation(animationLoadAnimation);
        textSwitcher.setOutAnimation(animationLoadAnimation2);
        textSwitcher.setFactory(new ViewSwitcher.ViewFactory() { // from class: X.1EG7
            @Override // android.widget.ViewSwitcher.ViewFactory
            public final View makeView() {
                TextView textView = new TextView(textSwitcher.getContext());
                C1EG6 c1eg6 = this;
                textView.setIncludeFontPadding(false);
                textView.setTextSize(c1eg6.LIZIZ, c1eg6.LIZ);
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c1eg6.LIZJ));
                return textView;
            }
        });
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "apply(...)");
        this.LJFF = textSwitcher;
    }

    @Override // X.InterfaceC918150ZtK
    public final void update(String str) {
        AnimatorSet.Builder builderPlay;
        AnimatorSet.Builder builderPlay2;
        AnimatorSet animatorSet;
        final String data = str;
        Intrinsics.checkNotNullParameter(data, "data");
        AnimatorSet animatorSet2 = this.LJI;
        if (animatorSet2 != null && animatorSet2.isStarted() && (animatorSet = this.LJI) != null) {
            animatorSet.end();
        }
        this.LJI = null;
        if (Intrinsics.areEqual(data, "0")) {
            this.LJFF.setCurrentText(data);
        }
        this.LJI = new AnimatorSet();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(255, 0);
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS231S0100000_49(this, 8));
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(0, 1);
        valueAnimatorOfInt2.setDuration(350L);
        valueAnimatorOfInt2.setStartDelay(300L);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt2, new Animator.AnimatorListener() { // from class: X.1EG5
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                this.a.LJFF.setText(data);
            }
        });
        ValueAnimator valueAnimatorOfInt3 = ValueAnimator.ofInt(0, 255);
        valueAnimatorOfInt3.setDuration(200L);
        valueAnimatorOfInt3.setStartDelay(500L);
        valueAnimatorOfInt3.addUpdateListener(new AUListenerS231S0100000_49(this, 7));
        AnimatorSet animatorSet3 = this.LJI;
        if (animatorSet3 != null && (builderPlay2 = animatorSet3.play(valueAnimatorOfInt)) != null) {
            builderPlay2.before(valueAnimatorOfInt2);
        }
        AnimatorSet animatorSet4 = this.LJI;
        if (animatorSet4 != null && (builderPlay = animatorSet4.play(valueAnimatorOfInt2)) != null) {
            builderPlay.before(valueAnimatorOfInt3);
        }
        AnimatorSet animatorSet5 = this.LJI;
        if (animatorSet5 != null) {
            animatorSet5.start();
        }
    }
}
