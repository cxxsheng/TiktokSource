package X;

import Y.AUListenerS167S0300000_23;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.keva.Keva;
import com.im.infra.utils.ImFrescoUtils;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0cO0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC1014050cO0 implements InterfaceC1854170yF2 {
    public static final int LIZIZ = (int) C817450VvI.LIZ(UIUtils.dip2Px(C1740710vI2.LIZJ(), 16.0f));
    public static final int LIZJ = (int) C817450VvI.LIZ(UIUtils.dip2Px(C1740710vI2.LIZJ(), 3.5f));
    public static final int LIZLLL;
    public static final int LJ;
    public final Keva LIZ;

    @Override // X.InterfaceC1854170yF2
    public boolean LIZ(Long l) {
        return false;
    }

    @Override // X.InterfaceC1854170yF2
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC1854170yF2
    public final void LIZJ() {
    }

    @Override // X.InterfaceC1854170yF2
    public boolean LJI(Long l) {
        return false;
    }

    @Override // X.InterfaceC1854170yF2
    public final void LJIIIZ() {
    }

    @Override // X.InterfaceC1854170yF2
    public void LJIIJ() {
    }

    public abstract C964630b6I LJIIJJI();

    public abstract String LJIIL();

    public abstract int LJIILIIL();

    public abstract void LJIILJJIL();

    @Override // X.InterfaceC1854170yF2
    public final void isOnline() {
    }

    public AbstractC1014050cO0() {
        Keva repo = Keva.getRepo("feed_shareIcon_animation_utils");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.LIZ = repo;
    }

    static {
        int iLIZ = (int) C817450VvI.LIZ(UIUtils.dip2Px(C1740710vI2.LIZJ(), 52.0f));
        int iLIZ2 = (int) C817450VvI.LIZ(UIUtils.dip2Px(C1740710vI2.LIZJ(), 21.0f));
        LIZLLL = iLIZ2;
        LJ = iLIZ - iLIZ2;
    }

    @Override // X.InterfaceC1854170yF2
    public final void LIZLLL(RemoteImageView icon, TextView words, View bgView) {
        RelativeLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(words, "words");
        Intrinsics.checkNotNullParameter(bgView, "bgView");
        ViewGroup.LayoutParams layoutParams2 = icon.getLayoutParams();
        if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.leftMargin = LIZIZ;
        }
        words.setAlpha(0.0f);
        bgView.setVisibility(8);
        words.setVisibility(8);
        C964630b6I c964630b6ILJIIJJI = LJIIJJI();
        Integer num = c964630b6ILJIIJJI.LIZ;
        String str = c964630b6ILJIIJJI.LIZIZ;
        Integer num2 = c964630b6ILJIIJJI.LIZJ;
        if (num2 != null) {
            icon.getHierarchy().setFailureImage(num2.intValue());
        }
        if (!TextUtils.isEmpty(str)) {
            ImFrescoUtils.INSTANCE.bindImage(icon, str, "BasicFeedShareIconConfig");
        } else if (num != null) {
            FrescoHelper.bindDrawableResource(icon, num.intValue());
        }
        words.setText(LJIIL());
        words.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(words.getContext(), LJIILIIL()));
    }

    @Override // X.InterfaceC1854170yF2
    public final Animator LJFF(RemoteImageView icon, final View words, final View bgView) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(words, "words");
        Intrinsics.checkNotNullParameter(bgView, "bgView");
        ValueAnimator duration = ValueAnimator.ofInt(0, LJ).setDuration(250L);
        duration.setInterpolator(new InterpolatorC827910WTa(0.32f, 0.94f, 0.6f, 1.0f));
        duration.addUpdateListener(new AUListenerS167S0300000_23(bgView, words, icon, 1));
        TimonTransmit.android_animation_Animator_addListener(duration, new Animator.AnimatorListener() { // from class: X.0cO1
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJIILJJIL();
                bgView.setVisibility(0);
                words.setVisibility(0);
            }
        });
        return duration;
    }

    @Override // X.InterfaceC1854170yF2
    public final Animator LJII(RemoteImageView icon, final View words, final View bgView) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(words, "words");
        Intrinsics.checkNotNullParameter(bgView, "bgView");
        ValueAnimator duration = ValueAnimator.ofInt(LJ, 0).setDuration(250L);
        duration.setInterpolator(new InterpolatorC827910WTa(0.32f, 0.94f, 0.6f, 1.0f));
        duration.addUpdateListener(new AUListenerS167S0300000_23(bgView, words, icon, 0));
        TimonTransmit.android_animation_Animator_addListener(duration, new Animator.AnimatorListener() { // from class: X.07o3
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
                bgView.setVisibility(0);
                words.setVisibility(0);
            }
        });
        return duration;
    }
}
