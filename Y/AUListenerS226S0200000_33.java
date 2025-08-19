package Y;

import X.C1667370tNk;
import X.C1670080tS7;
import android.animation.ValueAnimator;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.anim.BottomInAnimPresenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.presenter.photos.TagView;
import com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagContainer;
import com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagView;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class AUListenerS226S0200000_33 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$t) {
            case 0:
                onAnimationUpdate$0(this, valueAnimator);
                break;
            case 1:
                onAnimationUpdate$1(this, valueAnimator);
                break;
            case 2:
                onAnimationUpdate$2(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS226S0200000_33 aUListenerS226S0200000_33, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        StatusBarUtil.setStatusBarColor(((BottomInAnimPresenter) aUListenerS226S0200000_33.l0).h, iIntValue);
        ((C1667370tNk) aUListenerS226S0200000_33.l1).LIZ.setBackgroundColor(iIntValue);
    }

    public static final void onAnimationUpdate$1(AUListenerS226S0200000_33 aUListenerS226S0200000_33, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        TagView.GraduallyHorizontalShowAnimation graduallyHorizontalShowAnimation = (TagView.GraduallyHorizontalShowAnimation) aUListenerS226S0200000_33.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        graduallyHorizontalShowAnimation.LIZIZ = ((Float) animatedValue).floatValue();
        ((TagView) aUListenerS226S0200000_33.l1).invalidate();
    }

    public static final void onAnimationUpdate$2(AUListenerS226S0200000_33 aUListenerS226S0200000_33, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        TemplateTagContainer templateTagContainer = (TemplateTagContainer) aUListenerS226S0200000_33.l0;
        if (templateTagContainer != null) {
            templateTagContainer.getLayoutParams().height = C1670080tS7.LIZ(iIntValue);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(templateTagContainer, templateTagContainer.getLayoutParams());
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((TemplateTagView) aUListenerS226S0200000_33.l1, R.id.h_d_res_0x7f0a3949);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().height = C1670080tS7.LIZ(iIntValue);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams());
        }
    }

    public AUListenerS226S0200000_33(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
