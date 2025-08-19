package Y;

import X.C1656140t5d;
import X.C1DYL;
import X.C1DYW;
import android.animation.ValueAnimator;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.choosemusic.fragment.LyricChooseMusicFragment;
import com.ss.android.ugc.aweme.forward.editdialog.quick.QuickShareAtModule;
import com.ss.android.ugc.aweme.forward.editdialog.quick.QuickShareAtPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.luckycat.ui.BaseCenterDialog;
import com.ss.android.ugc.aweme.profile.tab.adapter.awemelist.widget.FixRatioRoundFrameLayout;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class AUListenerS230S0100000_48 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;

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
            case 3:
                onAnimationUpdate$3(this, valueAnimator);
                break;
            case 4:
                onAnimationUpdate$4(this, valueAnimator);
                break;
            case 5:
                onAnimationUpdate$5(this, valueAnimator);
                break;
        }
    }

    public AUListenerS230S0100000_48(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$4(AUListenerS230S0100000_48 aUListenerS230S0100000_48, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "<unused var>");
        ((View) aUListenerS230S0100000_48.l0).invalidate();
    }

    public static final void onAnimationUpdate$1(AUListenerS230S0100000_48 aUListenerS230S0100000_48, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup.LayoutParams layoutParams = ((LyricChooseMusicFragment) aUListenerS230S0100000_48.l0).EV().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        LyricChooseMusicFragment lyricChooseMusicFragment = (LyricChooseMusicFragment) aUListenerS230S0100000_48.l0;
        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = (int) (lyricChooseMusicFragment.B + (fFloatValue * (-r0)));
        lyricChooseMusicFragment.EV().requestLayout();
    }

    public static final void onAnimationUpdate$0(AUListenerS230S0100000_48 aUListenerS230S0100000_48, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        DuxTextView duxTextView = ((LyricChooseMusicFragment) aUListenerS230S0100000_48.l0).k;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchCancel");
            duxTextView = null;
        }
        int width = duxTextView.getWidth();
        ViewGroup.LayoutParams layoutParams = ((LyricChooseMusicFragment) aUListenerS230S0100000_48.l0).EV().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        LyricChooseMusicFragment lyricChooseMusicFragment = (LyricChooseMusicFragment) aUListenerS230S0100000_48.l0;
        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = (int) (lyricChooseMusicFragment.B + (fFloatValue * (width - r0)));
        lyricChooseMusicFragment.EV().requestLayout();
    }

    public static final void onAnimationUpdate$2(AUListenerS230S0100000_48 aUListenerS230S0100000_48, ValueAnimator it) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        QUIManager qUIManager;
        Intrinsics.checkNotNullParameter(it, "it");
        C1656140t5d c1656140t5d = ((QuickShareAtPresenter) aUListenerS230S0100000_48.l0).c;
        if (c1656140t5d != null && (qUIManager = c1656140t5d.c) != null) {
            qUIManager.setVisibility(QuickShareAtModule.class, 0);
        }
        View view = ((QuickShareAtPresenter) aUListenerS230S0100000_48.l0).g;
        ViewGroup.LayoutParams layoutParams = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            marginLayoutParams.bottomMargin = ((Integer) animatedValue).intValue();
            View view2 = ((QuickShareAtPresenter) aUListenerS230S0100000_48.l0).g;
            if (view2 != null) {
                view2.requestLayout();
            }
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS230S0100000_48 aUListenerS230S0100000_48, ValueAnimator it) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Intrinsics.checkNotNullParameter(it, "it");
        Window window = ((BaseCenterDialog) aUListenerS230S0100000_48.l0).getWindow();
        if (window != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "null cannot be cast to non-null type android.view.ViewGroup");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 0);
        BaseCenterDialog baseCenterDialog = (BaseCenterDialog) aUListenerS230S0100000_48.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        baseCenterDialog.setCurrentAlpha(((Float) animatedValue).floatValue());
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackgroundColor(Color.argb((int) (255 * ((BaseCenterDialog) aUListenerS230S0100000_48.l0).getCurrentAlpha()), ((BaseCenterDialog) aUListenerS230S0100000_48.l0).getBgRed(), ((BaseCenterDialog) aUListenerS230S0100000_48.l0).getBgGreen(), ((BaseCenterDialog) aUListenerS230S0100000_48.l0).getBgBlue()));
        }
    }

    public static final void onAnimationUpdate$5(AUListenerS230S0100000_48 aUListenerS230S0100000_48, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.tab2.vh.components.JustWatchComponent.JustWatchAniObj");
        C1DYW c1dyw = (C1DYW) animatedValue;
        ((C1DYL) aUListenerS230S0100000_48.l0).LJIIL().setScaleX(c1dyw.LIZ);
        ((C1DYL) aUListenerS230S0100000_48.l0).LJIIL().setScaleY(c1dyw.LIZ);
        if (((C1DYL) aUListenerS230S0100000_48.l0).LJIIL() instanceof FixRatioRoundFrameLayout) {
            View viewLJIIL = ((C1DYL) aUListenerS230S0100000_48.l0).LJIIL();
            Intrinsics.checkNotNull(viewLJIIL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.tab.adapter.awemelist.widget.FixRatioRoundFrameLayout");
            ((FixRatioRoundFrameLayout) viewLJIIL).setRadius(c1dyw.LIZIZ);
        }
    }
}
