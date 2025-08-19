package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1HWK, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HWK extends C1HWJ {
    public final TextView LJJIIJ;
    public final ImageView LJJIIJZLJL;
    public final TextView LJJIIZ;
    public final ObjectAnimator LJJIIZI;
    public final ObjectAnimator LJJIJ;
    public final ObjectAnimator LJJIJIIJI;
    public final ObjectAnimator LJJIJIIJIL;
    public final ObjectAnimator LJJIJIL;
    public final ObjectAnimator LJJIJL;
    public final ObjectAnimator LJJIJLIJ;
    public final ObjectAnimator LJJIL;
    public final ObjectAnimator LJJIZ;
    public final ObjectAnimator LJJJ;
    public final ObjectAnimator LJJJI;
    public final ObjectAnimator LJJJIL;
    public final ObjectAnimator LJJJJ;
    public ObjectAnimator LJJJJI;
    public ObjectAnimator LJJJJIZL;

    @Override // X.C1HWJ
    public final void LIZIZ() {
        this.LJ.setScaleX(0.5f);
        this.LJ.setScaleY(0.5f);
        this.LJI.setAlpha(0.0f);
        this.LJJIIZ.setAlpha(1.0f);
        this.LJJIIJ.setAlpha(1.0f);
        this.LJJIIJZLJL.setAlpha(1.0f);
        super.LIZIZ();
    }

    @Override // X.C1HWJ
    public final void LIZJ() {
        if (!this.LJIIIZ) {
            this.LJIL.playTogether(this.LJJIIZI, this.LJJIJ, this.LJIIJ, this.LJJIJIIJI, this.LJIIJJI, this.LJJIJIIJIL, this.LJJIJIL, this.LJJIJL, this.LJJIJLIJ, this.LJJIL);
            this.LJJ.playTogether(this.LJIILIIL, this.LJIILJJIL, this.LJJIZ, this.LJJJ);
            this.LJJI.playTogether(this.LJIILL, this.LJIILLIIL, this.LJJJI, this.LJJJIL, this.LJIIZILJ);
            this.LJJIFFI.playTogether(this.LJIJ, this.LJIJJLI, this.LJIJJ, this.LJIJI, this.LJJJJ);
            super.LIZ();
            TimonTransmit.android_animation_Animator_addListener(this.LJJIFFI, new AnimatorListenerAdapter() { // from class: X.1HWG
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    this.a.LIZIZ();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    float f;
                    Object obj;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    C1HWK c1hwk = this.a;
                    View view = c1hwk.LJI;
                    float[] fArr = new float[2];
                    if (c1hwk.LJJIII) {
                        f = 1.0f;
                    } else {
                        f = 0.15f;
                    }
                    fArr[0] = f;
                    fArr[1] = 0.0f;
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", fArr);
                    C1HWK c1hwk2 = this.a;
                    objectAnimatorOfFloat.setDuration(300L);
                    List<ObjectAnimator> list = c1hwk2.LJIIIIZZ;
                    Intrinsics.checkNotNull(objectAnimatorOfFloat);
                    ((ArrayList) list).add(objectAnimatorOfFloat);
                    c1hwk.LJJJJI = objectAnimatorOfFloat;
                    C1HWK c1hwk3 = this.a;
                    if (c1hwk3.LJJIIJ.getVisibility() == 0) {
                        obj = this.a.LJJIIJ;
                    } else {
                        obj = this.a.LJJIIJZLJL;
                    }
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(obj, "alpha", 0.0f, 1.0f);
                    C1HWK c1hwk4 = this.a;
                    objectAnimatorOfFloat2.setDuration(300L);
                    List<ObjectAnimator> list2 = c1hwk4.LJIIIIZZ;
                    Intrinsics.checkNotNull(objectAnimatorOfFloat2);
                    ((ArrayList) list2).add(objectAnimatorOfFloat2);
                    c1hwk3.LJJJJIZL = objectAnimatorOfFloat2;
                    ObjectAnimator objectAnimator = this.a.LJJJJI;
                    ObjectAnimator objectAnimator2 = null;
                    if (objectAnimator == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("buttonBgAlphaGone");
                        objectAnimator = null;
                    }
                    objectAnimator.start();
                    ObjectAnimator objectAnimator3 = this.a.LJJJJIZL;
                    if (objectAnimator3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("seatInfoAlphaShow");
                    } else {
                        objectAnimator2 = objectAnimator3;
                    }
                    objectAnimator2.start();
                    C1HWK c1hwk5 = this.a;
                    if (c1hwk5.LJJIII) {
                        c1hwk5.LJIILLIIL.start();
                    }
                }
            });
            this.LJIIIZ = true;
        }
        this.LJJII = true;
        this.LJIL.start();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1HWK(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0___res_0x7f0ab153);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJJIIJ = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0_5_res_0x7f0ab14d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.LJJIIJZLJL = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0___res_0x7f0ab154);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LJJIIZ = textView2;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LJ, "scaleX", 0.5f, 1.0f);
        objectAnimatorOfFloat.setDuration(400L);
        objectAnimatorOfFloat.setInterpolator(this.LJII);
        List<ObjectAnimator> list = this.LJIIIIZZ;
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        ((ArrayList) list).add(objectAnimatorOfFloat);
        this.LJJIIZI = objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.LJ, "scaleY", 0.5f, 1.0f);
        objectAnimatorOfFloat2.setDuration(400L);
        objectAnimatorOfFloat2.setInterpolator(this.LJII);
        List<ObjectAnimator> list2 = this.LJIIIIZZ;
        Intrinsics.checkNotNull(objectAnimatorOfFloat2);
        ((ArrayList) list2).add(objectAnimatorOfFloat2);
        this.LJJIJ = objectAnimatorOfFloat2;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.LJFF, "translationY", C1621630sBy.LIZJ(10.0f), 0.0f);
        objectAnimatorOfFloat3.setDuration(400L);
        objectAnimatorOfFloat3.setInterpolator(this.LJII);
        List<ObjectAnimator> list3 = this.LJIIIIZZ;
        Intrinsics.checkNotNull(objectAnimatorOfFloat3);
        ((ArrayList) list3).add(objectAnimatorOfFloat3);
        this.LJJIJIIJI = objectAnimatorOfFloat3;
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.LJI, "translationY", C1621630sBy.LIZJ(10.0f), 0.0f);
        objectAnimatorOfFloat4.setDuration(400L);
        objectAnimatorOfFloat4.setInterpolator(this.LJII);
        List<ObjectAnimator> list4 = this.LJIIIIZZ;
        Intrinsics.checkNotNull(objectAnimatorOfFloat4);
        ((ArrayList) list4).add(objectAnimatorOfFloat4);
        this.LJJIJIIJIL = objectAnimatorOfFloat4;
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.LJI, "alpha", 0.0f, 0.15f);
        objectAnimatorOfFloat5.setDuration(400L);
        objectAnimatorOfFloat5.setInterpolator(this.LJII);
        List<ObjectAnimator> list5 = this.LJIIIIZZ;
        Intrinsics.checkNotNull(objectAnimatorOfFloat5);
        ((ArrayList) list5).add(objectAnimatorOfFloat5);
        this.LJJIJIL = objectAnimatorOfFloat5;
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(textView, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat6.setDuration(300L);
        List<ObjectAnimator> list6 = this.LJIIIIZZ;
        Intrinsics.checkNotNull(objectAnimatorOfFloat6);
        ((ArrayList) list6).add(objectAnimatorOfFloat6);
        this.LJJIJL = objectAnimatorOfFloat6;
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(imageView, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat7.setDuration(300L);
        List<ObjectAnimator> list7 = this.LJIIIIZZ;
        Intrinsics.checkNotNull(objectAnimatorOfFloat7);
        ((ArrayList) list7).add(objectAnimatorOfFloat7);
        this.LJJIJLIJ = objectAnimatorOfFloat7;
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(textView2, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat8.setDuration(300L);
        List<ObjectAnimator> list8 = this.LJIIIIZZ;
        Intrinsics.checkNotNull(objectAnimatorOfFloat8);
        ((ArrayList) list8).add(objectAnimatorOfFloat8);
        this.LJJIL = objectAnimatorOfFloat8;
        ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(this.LJI, "scaleX", 1.0f, 0.83f);
        objectAnimatorOfFloat9.setDuration(400L);
        List<ObjectAnimator> list9 = this.LJIIIIZZ;
        Intrinsics.checkNotNull(objectAnimatorOfFloat9);
        ((ArrayList) list9).add(objectAnimatorOfFloat9);
        this.LJJIZ = objectAnimatorOfFloat9;
        ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(this.LJI, "alpha", 0.15f, 1.0f);
        objectAnimatorOfFloat10.setDuration(400L);
        List<ObjectAnimator> list10 = this.LJIIIIZZ;
        Intrinsics.checkNotNull(objectAnimatorOfFloat10);
        ((ArrayList) list10).add(objectAnimatorOfFloat10);
        this.LJJJ = objectAnimatorOfFloat10;
        ObjectAnimator objectAnimatorOfFloat11 = ObjectAnimator.ofFloat(this.LJI, "scaleX", 0.83f, 0.97f);
        objectAnimatorOfFloat11.setDuration(400L);
        List<ObjectAnimator> list11 = this.LJIIIIZZ;
        Intrinsics.checkNotNull(objectAnimatorOfFloat11);
        ((ArrayList) list11).add(objectAnimatorOfFloat11);
        this.LJJJI = objectAnimatorOfFloat11;
        ObjectAnimator objectAnimatorOfFloat12 = ObjectAnimator.ofFloat(this.LJI, "alpha", 1.0f, 0.15f);
        objectAnimatorOfFloat12.setDuration(400L);
        List<ObjectAnimator> list12 = this.LJIIIIZZ;
        Intrinsics.checkNotNull(objectAnimatorOfFloat12);
        ((ArrayList) list12).add(objectAnimatorOfFloat12);
        this.LJJJIL = objectAnimatorOfFloat12;
        ObjectAnimator objectAnimatorOfFloat13 = ObjectAnimator.ofFloat(textView2, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat13.setDuration(300L);
        List<ObjectAnimator> list13 = this.LJIIIIZZ;
        Intrinsics.checkNotNull(objectAnimatorOfFloat13);
        ((ArrayList) list13).add(objectAnimatorOfFloat13);
        this.LJJJJ = objectAnimatorOfFloat13;
    }
}
