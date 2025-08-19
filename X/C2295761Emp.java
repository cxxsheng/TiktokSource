package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Emp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2295761Emp implements InterfaceC1330820kcv {
    public final ViewGroup LIZ;
    public final ViewGroup LIZIZ;
    public final C2295751Emo LIZJ;
    public boolean LIZLLL;
    public boolean LJ;

    @Override // X.InterfaceC1330820kcv
    public final void LIZIZ() {
        LIZLLL();
    }

    @Override // X.InterfaceC1330820kcv
    public final void onPageSelected() {
        LIZLLL();
    }

    @Override // X.InterfaceC1330820kcv
    public final void LIZJ() {
        this.LIZIZ.setVisibility(8);
        this.LJ = false;
    }

    @Override // X.InterfaceC1330820kcv
    public final void start() {
        this.LIZJ.LIZ(AFLambdaS347S0000000_49.get$arr$(82));
    }

    @Override // X.InterfaceC1330820kcv
    public final void stop() {
        this.LIZJ.LIZIZ(AFLambdaS347S0000000_49.get$arr$(83));
    }

    @Override // X.InterfaceC1330820kcv
    public final void LIZ() {
        if (this.LJ && this.LIZLLL) {
            this.LIZJ.LIZIZ(AFLambdaS347S0000000_49.get$arr$(83));
            ViewGroup viewGroup = this.LIZIZ;
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f);
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setDuration(200L);
            AnimationSet animationSet = new AnimationSet(true);
            animationSet.addAnimation(translateAnimation);
            animationSet.setDuration(300L);
            animationSet.addAnimation(alphaAnimation);
            animationSet.setFillAfter(false);
            viewGroup.startAnimation(animationSet);
            this.LIZIZ.setVisibility(8);
            this.LIZLLL = false;
        }
    }

    public final void LIZLLL() {
        if (this.LJ && !this.LIZLLL) {
            this.LIZIZ.setVisibility(0);
            ViewGroup viewGroup = this.LIZIZ;
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
            AlphaAnimation alphaAnimation = new AlphaAnimation(-0.5f, 1.0f);
            AnimationSet animationSet = new AnimationSet(true);
            animationSet.addAnimation(translateAnimation);
            animationSet.setDuration(300L);
            animationSet.addAnimation(alphaAnimation);
            animationSet.setFillAfter(false);
            viewGroup.startAnimation(animationSet);
            this.LIZLLL = true;
            this.LIZJ.LIZ(AFLambdaS347S0000000_49.get$arr$(82));
        }
    }

    public C2295761Emp(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        this.LIZ = viewGroup;
        this.LJ = true;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.yy3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LIZIZ = viewGroup2;
        this.LIZJ = new C2295751Emo(context, viewGroup2);
        this.LIZLLL = true;
    }
}
