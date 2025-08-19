package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.gestureguide.DuxGuestureGuideLottieAnimationView;
import com.bytedance.dux.gestureguide.GestureType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0lpQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1377010lpQ {
    public final View LIZ;
    public final List<String> LIZIZ;
    public final Function0<Integer> LIZJ;
    public final Function0<Integer> LIZLLL;
    public final Function1<Boolean, Unit> LJ;
    public final TextView LJFF;
    public final ImageView LJI;
    public final DuxGuestureGuideLottieAnimationView LJII;
    public final View LJIIIIZZ;
    public final View LJIIIZ;
    public boolean LJIIJ;
    public final Map<String, Integer> LJIIJJI;
    public final AnimatorSet LJIIL;
    public final List<InterfaceC1377050lpU> LJIILIIL;

    public final void LIZ(boolean z) {
        LIZLLL(8, z);
        if (z) {
            Iterator it = ((ArrayList) this.LJIILIIL).iterator();
            while (it.hasNext()) {
                ((InterfaceC1377050lpU) it.next()).onDismiss();
            }
            ((ArrayList) this.LJIILIIL).clear();
        }
    }

    public final int LIZIZ(String str) {
        this.LJFF.setText(str);
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.LJIIJJI;
        Object objValueOf = linkedHashMap.get(str);
        if (objValueOf == null) {
            this.LJFF.measure(0, 0);
            objValueOf = Integer.valueOf(this.LJFF.getMeasuredHeight());
            linkedHashMap.put(str, objValueOf);
        }
        return ((Number) objValueOf).intValue();
    }

    public final void LJ(boolean z) {
        int iLIZIZ;
        int height;
        int iIntValue = this.LIZLLL.invoke().intValue();
        int iIntValue2 = this.LIZJ.invoke().intValue();
        this.LJI.getLayoutParams().height = iIntValue;
        int iDip2Px = (int) UIUtils.dip2Px(this.LIZ.getContext(), 80.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(this.LIZ.getContext(), 10.0f);
        List<String> list = this.LIZIZ;
        if (iIntValue2 >= 0 && iIntValue2 < iIntValue) {
            LIZJ((((iIntValue2 - iDip2Px) - this.LJIIIZ.getHeight()) - iDip2Px2) - ((int) UIUtils.dip2Px(this.LIZ.getContext(), 20.0f)), 0, list);
            iLIZIZ = LIZIZ(this.LJFF.getText().toString());
            height = (((iIntValue2 - this.LJIIIZ.getHeight()) - iDip2Px2) - iLIZIZ) - ((int) UIUtils.dip2Px(this.LIZ.getContext(), 20.0f));
        } else {
            int i = iIntValue - iDip2Px;
            LIZJ((i - this.LJIIIZ.getHeight()) - iDip2Px2, 0, list);
            if (!TextUtils.isEmpty(this.LJFF.getText())) {
                iLIZIZ = LIZIZ(this.LJFF.getText().toString());
                height = ((i / 2) - (((iLIZIZ + iDip2Px2) + this.LJIIIZ.getHeight()) / 2)) + iDip2Px;
            } else {
                iLIZIZ = 0;
                height = 0;
            }
        }
        ViewGroup.LayoutParams layoutParams = this.LJFF.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = height;
        ViewGroup.LayoutParams layoutParams2 = this.LJIIIZ.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        int i2 = height + iLIZIZ;
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = iDip2Px2 + i2;
        ViewGroup.LayoutParams layoutParams3 = this.LJII.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = i2 - ((int) UIUtils.dip2Px(this.LIZ.getContext(), 30.0f));
        if (z) {
            this.LJIIJ = true;
            this.LJI.setAlpha(0.0f);
            this.LJFF.setAlpha(0.0f);
            this.LJIIIZ.setAlpha(0.0f);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LJIIIIZZ, "alpha", 0.0f, 0.3f);
            final ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.LJIIIIZZ, "alpha", 0.3f, 0.0f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.LJFF, "alpha", 1.0f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.LJI, "alpha", 0.2f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.LJI, "alpha", 1.0f, 0.2f);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.LJIIIZ, "alpha", 1.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(260L);
            objectAnimatorOfFloat2.setDuration(260L);
            objectAnimatorOfFloat3.setDuration(260L);
            objectAnimatorOfFloat4.setDuration(500L);
            objectAnimatorOfFloat5.setDuration(830L);
            final AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(objectAnimatorOfFloat3).with(objectAnimatorOfFloat6);
            animatorSet.play(objectAnimatorOfFloat4).after(objectAnimatorOfFloat3);
            animatorSet.play(objectAnimatorOfFloat5).after(objectAnimatorOfFloat4);
            animatorSet.setInterpolator(PathInterpolatorCompat.create(0.3f, 0.0f, 0.7f, 1.0f));
            Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.0f, 0.4f, 0.2f, 1.0f);
            objectAnimatorOfFloat.setInterpolator(interpolatorCreate);
            objectAnimatorOfFloat2.setInterpolator(interpolatorCreate);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0lpS
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    if (!this.a.LJII.isAnimating()) {
                        this.a.LJII.playAnimation();
                    }
                }
            });
            this.LJII.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.0lpR
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    animatorSet.start();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    animatorSet.start();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    animatorSet.cancel();
                    this.LIZ(true);
                    this.LJIIJ = false;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C1377010lpQ c1377010lpQ = this;
                    c1377010lpQ.LJI.setAlpha(0.0f);
                    c1377010lpQ.LJFF.setAlpha(0.0f);
                    c1377010lpQ.LJIIIZ.setAlpha(0.0f);
                    objectAnimatorOfFloat2.start();
                }
            });
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.0lpT
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C1377010lpQ c1377010lpQ = this.a;
                    c1377010lpQ.LJIIJ = false;
                    c1377010lpQ.LIZ(true);
                }
            });
            LIZLLL(0, true);
            objectAnimatorOfFloat.start();
            Iterator it = ((ArrayList) this.LJIILIIL).iterator();
            while (it.hasNext()) {
                ((InterfaceC1377050lpU) it.next()).onShow();
            }
        } else {
            this.LJI.setAlpha(1.0f);
            this.LJFF.setAlpha(1.0f);
            this.LJIIIZ.setAlpha(1.0f);
            LIZLLL(0, false);
            this.LJIIL.start();
        }
        this.LJ.invoke(Boolean.valueOf(z));
    }

    public final void LIZLLL(int i, boolean z) {
        this.LJFF.setVisibility(i);
        this.LJI.setVisibility(i);
        if (!TextUtils.isEmpty(this.LJFF.getText())) {
            this.LJIIIZ.setVisibility(i);
        }
        if (z) {
            this.LJII.setVisibility(i);
            this.LJIIIIZZ.setVisibility(i);
        }
    }

    public final void LIZJ(int i, int i2, List list) {
        if (i2 == list.size()) {
            this.LJFF.setText("");
            this.LJIIIZ.setVisibility(8);
        } else if (LIZIZ((String) list.get(i2)) > i) {
            LIZJ(i, i2 + 1, list);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1377010lpQ(View rootView, List<String> textChoices, Function0<Integer> getTextMaxHeight, Function0<Integer> getGuideBackgroundHeight, Function1<? super Boolean, Unit> actionAfterShowGuide) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(textChoices, "textChoices");
        Intrinsics.checkNotNullParameter(getTextMaxHeight, "getTextMaxHeight");
        Intrinsics.checkNotNullParameter(getGuideBackgroundHeight, "getGuideBackgroundHeight");
        Intrinsics.checkNotNullParameter(actionAfterShowGuide, "actionAfterShowGuide");
        this.LIZ = rootView;
        this.LIZIZ = textChoices;
        this.LIZJ = getTextMaxHeight;
        this.LIZLLL = getGuideBackgroundHeight;
        this.LJ = actionAfterShowGuide;
        this.LJIIJJI = new LinkedHashMap();
        int iDip2Px = (int) UIUtils.dip2Px(rootView.getContext(), 76.0f);
        this.LJIILIIL = new ArrayList();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.yja);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJFF = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.opg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.LJI = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.khh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView = (DuxGuestureGuideLottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LJII = duxGuestureGuideLottieAnimationView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.wx8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJIIIIZZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.onb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.LJIIIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        duxGuestureGuideLottieAnimationView.setRepeatCount(2);
        duxGuestureGuideLottieAnimationView.setRepeatMode(1);
        duxGuestureGuideLottieAnimationView.LIZJ(GestureType.SwipeLeft, DuxGuestureGuideLottieAnimationView.FromMode.Code);
        imageView.getLayoutParams().width = iDip2Px;
        imageView.setImageResource(R.drawable.__res_0x7f0814c7);
        textView.setEms(1);
        AnimatorSet animatorSet = new AnimatorSet();
        this.LJIIL = animatorSet;
        animatorSet.setDuration(300L);
        float f = iDip2Px;
        animatorSet.playTogether(ObjectAnimator.ofFloat(textView, "translationX", f, 0.0f), ObjectAnimator.ofFloat(imageView, "translationX", f, 0.0f), ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "translationX", f, 0.0f));
    }
}
