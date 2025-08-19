package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1HWI, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HWI extends C1HWJ {
    public final ImageView LJJIIJ;
    public final ObjectAnimator LJJIIJZLJL;
    public final ObjectAnimator LJJIIZ;
    public final ObjectAnimator LJJIIZI;
    public final ObjectAnimator LJJIJ;
    public final ObjectAnimator LJJIJIIJI;
    public final ObjectAnimator LJJIJIIJIL;
    public final ObjectAnimator LJJIJIL;
    public final ObjectAnimator LJJIJL;
    public final ObjectAnimator LJJIJLIJ;
    public final ObjectAnimator LJJIL;
    public ObjectAnimator LJJIZ;

    @Override // X.C1HWJ
    public final void LIZIZ() {
        this.LJJIIJ.setAlpha(1.0f);
        super.LIZIZ();
    }

    @Override // X.C1HWJ
    public final void LIZJ() {
        if (!this.LJIIIZ) {
            this.LJIL.playTogether(this.LJJIIJZLJL, this.LJIIJ, this.LJJIIZ, this.LJIIJJI, this.LJJIIZI, this.LJJIJ, this.LJJIJIIJI);
            this.LJJ.playTogether(this.LJIILIIL, this.LJIILJJIL, this.LJJIJIIJIL, this.LJJIJIL);
            this.LJJI.playTogether(this.LJIILL, this.LJIILLIIL, this.LJJIJLIJ, this.LJJIJL, this.LJIIZILJ);
            this.LJJIFFI.playTogether(this.LJIJ, this.LJIJJLI, this.LJIJJ, this.LJIJI, this.LJJIL);
            super.LIZ();
            TimonTransmit.android_animation_Animator_addListener(this.LJJIFFI, new AnimatorListenerAdapter() { // from class: X.1HWE
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    this.a.LIZIZ();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    int i;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    C1HWI c1hwi = this.a;
                    Drawable background = c1hwi.LJI.getBackground();
                    Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                    int[] iArr = new int[2];
                    if (this.a.LJJIII) {
                        i = -1;
                    } else {
                        i = -1291845632;
                    }
                    iArr[0] = i;
                    iArr[1] = 0;
                    ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(background, "color", iArr);
                    C1HWI c1hwi2 = this.a;
                    objectAnimatorOfInt.setDuration(400L);
                    objectAnimatorOfInt.setEvaluator(new ArgbEvaluator());
                    List<ObjectAnimator> list = c1hwi2.LJIIIIZZ;
                    Intrinsics.checkNotNull(objectAnimatorOfInt);
                    ((ArrayList) list).add(objectAnimatorOfInt);
                    c1hwi.LJJIZ = objectAnimatorOfInt;
                    ObjectAnimator objectAnimator = this.a.LJJIZ;
                    if (objectAnimator == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("buttonBgColorGone");
                        objectAnimator = null;
                    }
                    objectAnimator.start();
                    C1HWI c1hwi3 = this.a;
                    if (c1hwi3.LJJIII) {
                        c1hwi3.LJIILLIIL.start();
                    }
                }
            });
            this.LJIIIZ = true;
        }
        this.LJJII = true;
        this.LJIL.start();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1HWI(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0_5_res_0x7f0ab14d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJJIIJ = imageView;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LJ, "translationY", C1621630sBy.LIZJ(36.0f), 0.0f);
        objectAnimatorOfFloat.setDuration(400L);
        objectAnimatorOfFloat.setInterpolator(this.LJII);
        List<ObjectAnimator> list = this.LJIIIIZZ;
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        ((ArrayList) list).add(objectAnimatorOfFloat);
        this.LJJIIJZLJL = objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.LJFF, "translationY", C1621630sBy.LIZJ(4.0f), 0.0f);
        objectAnimatorOfFloat2.setDuration(400L);
        objectAnimatorOfFloat2.setInterpolator(this.LJII);
        List<ObjectAnimator> list2 = this.LJIIIIZZ;
        Intrinsics.checkNotNull(objectAnimatorOfFloat2);
        ((ArrayList) list2).add(objectAnimatorOfFloat2);
        this.LJJIIZ = objectAnimatorOfFloat2;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.LJI, "translationY", C1621630sBy.LIZJ(4.0f), 0.0f);
        objectAnimatorOfFloat3.setDuration(400L);
        objectAnimatorOfFloat3.setInterpolator(this.LJII);
        List<ObjectAnimator> list3 = this.LJIIIIZZ;
        Intrinsics.checkNotNull(objectAnimatorOfFloat3);
        ((ArrayList) list3).add(objectAnimatorOfFloat3);
        this.LJJIIZI = objectAnimatorOfFloat3;
        Drawable background = this.LJI.getBackground();
        Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(background, "color", 0, -1291845632);
        objectAnimatorOfInt.setDuration(400L);
        objectAnimatorOfInt.setEvaluator(new ArgbEvaluator());
        List<ObjectAnimator> list4 = this.LJIIIIZZ;
        Intrinsics.checkNotNull(objectAnimatorOfInt);
        ((ArrayList) list4).add(objectAnimatorOfInt);
        this.LJJIJ = objectAnimatorOfInt;
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(imageView, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat4.setDuration(300L);
        List<ObjectAnimator> list5 = this.LJIIIIZZ;
        Intrinsics.checkNotNull(objectAnimatorOfFloat4);
        ((ArrayList) list5).add(objectAnimatorOfFloat4);
        this.LJJIJIIJI = objectAnimatorOfFloat4;
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.LJI, "scaleX", 1.0f, 0.81f);
        objectAnimatorOfFloat5.setDuration(400L);
        List<ObjectAnimator> list6 = this.LJIIIIZZ;
        Intrinsics.checkNotNull(objectAnimatorOfFloat5);
        ((ArrayList) list6).add(objectAnimatorOfFloat5);
        this.LJJIJIIJIL = objectAnimatorOfFloat5;
        Drawable background2 = this.LJI.getBackground();
        Intrinsics.checkNotNull(background2, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        ObjectAnimator objectAnimatorOfInt2 = ObjectAnimator.ofInt(background2, "color", -1291845632, -1);
        objectAnimatorOfInt2.setDuration(400L);
        objectAnimatorOfInt2.setEvaluator(new ArgbEvaluator());
        List<ObjectAnimator> list7 = this.LJIIIIZZ;
        Intrinsics.checkNotNull(objectAnimatorOfInt2);
        ((ArrayList) list7).add(objectAnimatorOfInt2);
        this.LJJIJIL = objectAnimatorOfInt2;
        Drawable background3 = this.LJI.getBackground();
        Intrinsics.checkNotNull(background3, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        ObjectAnimator objectAnimatorOfInt3 = ObjectAnimator.ofInt(background3, "color", -1, -1291845632);
        objectAnimatorOfInt3.setDuration(400L);
        objectAnimatorOfInt3.setEvaluator(new ArgbEvaluator());
        List<ObjectAnimator> list8 = this.LJIIIIZZ;
        Intrinsics.checkNotNull(objectAnimatorOfInt3);
        ((ArrayList) list8).add(objectAnimatorOfInt3);
        this.LJJIJL = objectAnimatorOfInt3;
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.LJI, "scaleX", 0.81f, 0.95f);
        objectAnimatorOfFloat6.setDuration(400L);
        List<ObjectAnimator> list9 = this.LJIIIIZZ;
        Intrinsics.checkNotNull(objectAnimatorOfFloat6);
        ((ArrayList) list9).add(objectAnimatorOfFloat6);
        this.LJJIJLIJ = objectAnimatorOfFloat6;
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(imageView, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat7.setDuration(300L);
        List<ObjectAnimator> list10 = this.LJIIIIZZ;
        Intrinsics.checkNotNull(objectAnimatorOfFloat7);
        ((ArrayList) list10).add(objectAnimatorOfFloat7);
        this.LJJIL = objectAnimatorOfFloat7;
    }
}
