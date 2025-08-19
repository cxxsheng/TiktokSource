package Y;

import X.C1627370sLE;
import X.C2206508dw;
import X.C901840ZJj;
import X.C907730ZcW;
import X.C907750ZcY;
import X.C922910a10;
import X.C924050a2q;
import X.C924060a2r;
import X.C924660a3p;
import X.C946070acM;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.profile.ui.component.ProfileButtonAreaComponent;
import com.bytedance.android.live.profile.ui.component.view.button.ProfileFollowButtonView;
import com.bytedance.android.live.room.share.summersinging.GroupPhotoDialogFragment;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.ss.android.ugc.aweme.ad.button.AdTextProgressDualButton;
import com.ss.android.ugc.aweme.ad.button.Ads4AdsDualButtonView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.autoenter.AutoEnterProgressBar;
import com.ss.android.ugc.aweme.feed.entrancev2.LiveEntranceAutoEnterProcessor;
import com.ss.android.ugc.aweme.feed.widget.entertip.view.LiveGuideCountDownBgView;
import com.ss.android.ugc.aweme.feed.widget.extendarea.view.livelife.UIStyle3;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class AUListenerS207S0100000_22 implements ValueAnimator.AnimatorUpdateListener {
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
            case 6:
                onAnimationUpdate$6(this, valueAnimator);
                break;
            case 7:
                onAnimationUpdate$7(this, valueAnimator);
                break;
            case 8:
                onAnimationUpdate$8(this, valueAnimator);
                break;
            case 9:
                onAnimationUpdate$9(this, valueAnimator);
                break;
            case 10:
                onAnimationUpdate$10(this, valueAnimator);
                break;
            case 11:
                onAnimationUpdate$11(this, valueAnimator);
                break;
            case 12:
                onAnimationUpdate$12(this, valueAnimator);
                break;
            case 13:
                onAnimationUpdate$13(this, valueAnimator);
                break;
            case 14:
                onAnimationUpdate$14(this, valueAnimator);
                break;
            case 15:
                onAnimationUpdate$15(this, valueAnimator);
                break;
            case 16:
                onAnimationUpdate$16(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onAnimationUpdate$17(this, valueAnimator);
                break;
            case 18:
                onAnimationUpdate$18(this, valueAnimator);
                break;
            case 19:
                onAnimationUpdate$19(this, valueAnimator);
                break;
            case 20:
                onAnimationUpdate$20(this, valueAnimator);
                break;
            case 21:
                onAnimationUpdate$21(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onAnimationUpdate$22(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onAnimationUpdate$23(this, valueAnimator);
                break;
        }
    }

    public AUListenerS207S0100000_22(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$10(AUListenerS207S0100000_22 aUListenerS207S0100000_22, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C922910a10 c922910a10 = ((UIStyle3) aUListenerS207S0100000_22.l0).LIZIZ;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        c922910a10.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$23(AUListenerS207S0100000_22 aUListenerS207S0100000_22, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        ILivePlayerClient iLivePlayerClient = ((C907750ZcY) aUListenerS207S0100000_22.l0).LIZ;
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        iLivePlayerClient.setPlayerVolumeWithAnim(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$7(AUListenerS207S0100000_22 aUListenerS207S0100000_22, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AdTextProgressDualButton rightView = ((Ads4AdsDualButtonView) aUListenerS207S0100000_22.l0).getRightView();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        rightView.setBgColor(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$12(AUListenerS207S0100000_22 aUListenerS207S0100000_22, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C922910a10 c922910a10 = ((UIStyle3) aUListenerS207S0100000_22.l0).LIZIZ;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        c922910a10.setAlpha(1.0f - ((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$13(AUListenerS207S0100000_22 aUListenerS207S0100000_22, ValueAnimator it) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup midGroup = ((C924060a2r) aUListenerS207S0100000_22.l0).LIZIZ.getMidGroup();
        if (midGroup != null) {
            ViewGroup midGroup2 = ((C924060a2r) aUListenerS207S0100000_22.l0).LIZIZ.getMidGroup();
            if (midGroup2 != null) {
                layoutParams = midGroup2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            marginLayoutParams.topMargin = ((Integer) animatedValue).intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(midGroup, marginLayoutParams);
        }
    }

    public static final void onAnimationUpdate$14(AUListenerS207S0100000_22 aUListenerS207S0100000_22, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup bottomGroup = ((C924060a2r) aUListenerS207S0100000_22.l0).LIZIZ.getBottomGroup();
        if (bottomGroup != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            bottomGroup.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$17(AUListenerS207S0100000_22 aUListenerS207S0100000_22, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup midGroup = ((C924050a2q) aUListenerS207S0100000_22.l0).LIZIZ.getMidGroup();
        if (midGroup != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            midGroup.setAlpha(((Float) animatedValue).floatValue());
        }
        ViewGroup bottomGroup = ((C924050a2q) aUListenerS207S0100000_22.l0).LIZIZ.getBottomGroup();
        if (bottomGroup != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            bottomGroup.setAlpha(((Float) animatedValue2).floatValue());
        }
    }

    public static final void onAnimationUpdate$19(AUListenerS207S0100000_22 aUListenerS207S0100000_22, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C922910a10 c922910a10 = ((C924050a2q) aUListenerS207S0100000_22.l0).LIZIZ;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        c922910a10.setAlpha(1.0f - ((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$2(AUListenerS207S0100000_22 aUListenerS207S0100000_22, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            float fFloatValue = f.floatValue();
            LinearLayout linearLayout = ((ProfileFollowButtonView) aUListenerS207S0100000_22.l0).l;
            if (linearLayout != null) {
                linearLayout.setAlpha(fFloatValue);
            }
        }
    }

    public static final void onAnimationUpdate$20(AUListenerS207S0100000_22 aUListenerS207S0100000_22, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        C907730ZcW c907730ZcW = (C907730ZcW) aUListenerS207S0100000_22.l0;
        float fFloatValue = ((Float) animatedValue).floatValue();
        C2206508dw c2206508dw = c907730ZcW.LIZJ;
        if (c2206508dw != null) {
            float f = 1.0f - fFloatValue;
            c2206508dw.d = f;
            RemoteImageView remoteImageView = c2206508dw.b;
            if (remoteImageView != null) {
                remoteImageView.setAlpha(f);
            }
        }
    }

    public static final void onAnimationUpdate$21(AUListenerS207S0100000_22 aUListenerS207S0100000_22, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        C907730ZcW c907730ZcW = (C907730ZcW) aUListenerS207S0100000_22.l0;
        float fFloatValue = ((Float) animatedValue).floatValue();
        C2206508dw c2206508dw = c907730ZcW.LIZJ;
        if (c2206508dw != null) {
            c2206508dw.setAlpha(1.0f - fFloatValue);
        }
    }

    public static final void onAnimationUpdate$22(AUListenerS207S0100000_22 aUListenerS207S0100000_22, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = ((C901840ZJj) aUListenerS207S0100000_22.l0).y;
        if (view != null) {
            Intrinsics.checkNotNull(animation.getAnimatedValue(), "null cannot be cast to non-null type kotlin.Int");
            view.setTranslationY(((Integer) r1).intValue());
        }
        View view2 = ((C901840ZJj) aUListenerS207S0100000_22.l0).y;
        if (view2 != null) {
            view2.requestLayout();
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS207S0100000_22 aUListenerS207S0100000_22, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        LinearLayout linearLayout = null;
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            float fFloatValue = f.floatValue();
            LinearLayout linearLayout2 = ((ProfileFollowButtonView) aUListenerS207S0100000_22.l0).h;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followedLayout");
            } else {
                linearLayout = linearLayout2;
            }
            linearLayout.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$5(AUListenerS207S0100000_22 aUListenerS207S0100000_22, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        Iterator it = ((List) aUListenerS207S0100000_22.l0).iterator();
        while (it.hasNext()) {
            ((C1627370sLE) it.next()).LIZIZ.setTranslationX(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$6(AUListenerS207S0100000_22 aUListenerS207S0100000_22, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AdTextProgressDualButton adTextProgressDualButton = (AdTextProgressDualButton) aUListenerS207S0100000_22.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        adTextProgressDualButton.setBgColor(((Integer) animatedValue).intValue());
        ((AdTextProgressDualButton) aUListenerS207S0100000_22.l0).invalidate();
    }

    public static final void onAnimationUpdate$8(AUListenerS207S0100000_22 aUListenerS207S0100000_22, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AutoEnterProgressBar autoEnterProgressBar = ((LiveEntranceAutoEnterProcessor) aUListenerS207S0100000_22.l0).LJIILJJIL;
        if (autoEnterProgressBar != null) {
            autoEnterProgressBar.setAlpha(1 - it.getAnimatedFraction());
        }
        View view = ((LiveEntranceAutoEnterProcessor) aUListenerS207S0100000_22.l0).LIZJ;
        if (view != null) {
            view.setAlpha(1 - it.getAnimatedFraction());
        }
    }

    public static final void onAnimationUpdate$9(AUListenerS207S0100000_22 aUListenerS207S0100000_22, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((C924660a3p) aUListenerS207S0100000_22.l0).c.getLayoutParams();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.width = ((Integer) animatedValue).intValue();
        LiveGuideCountDownBgView liveGuideCountDownBgView = ((C924660a3p) aUListenerS207S0100000_22.l0).c;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(liveGuideCountDownBgView, liveGuideCountDownBgView.getLayoutParams());
    }

    public static final void onAnimationUpdate$0(AUListenerS207S0100000_22 aUListenerS207S0100000_22, ValueAnimator it) {
        ViewGroup.LayoutParams layoutParams;
        Float fValueOf;
        ViewGroup.LayoutParams layoutParams2;
        LinearLayout.LayoutParams layoutParams3;
        LinearLayout.LayoutParams layoutParams4;
        Intrinsics.checkNotNullParameter(it, "it");
        C946070acM c946070acM = ((ProfileButtonAreaComponent) aUListenerS207S0100000_22.l0).LJIIL;
        LinearLayout.LayoutParams layoutParams5 = null;
        if (c946070acM != null) {
            layoutParams = c946070acM.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof LinearLayout.LayoutParams) && (layoutParams4 = (LinearLayout.LayoutParams) layoutParams) != null) {
            fValueOf = Float.valueOf(layoutParams4.weight);
        } else {
            fValueOf = null;
        }
        if (Intrinsics.areEqual(fValueOf, 0.0f)) {
            C946070acM c946070acM2 = ((ProfileButtonAreaComponent) aUListenerS207S0100000_22.l0).LJIIL;
            if (c946070acM2 != null) {
                layoutParams2 = c946070acM2.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams3 = (LinearLayout.LayoutParams) layoutParams2) != null) {
                layoutParams3.weight = 1.0f;
            }
        }
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ProfileFollowButtonView profileFollowButtonView = ((ProfileButtonAreaComponent) aUListenerS207S0100000_22.l0).LJIIIIZZ;
        if (profileFollowButtonView != null) {
            ViewGroup.LayoutParams layoutParams6 = profileFollowButtonView.getLayoutParams();
            if (layoutParams6 != null) {
                layoutParams5 = (LinearLayout.LayoutParams) layoutParams6;
                layoutParams5.weight = 0.0f;
                layoutParams6.width = iIntValue;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(profileFollowButtonView, layoutParams5);
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS207S0100000_22 aUListenerS207S0100000_22, ValueAnimator it) {
        ViewGroup.LayoutParams layoutParams;
        Float fValueOf;
        ViewGroup.LayoutParams layoutParams2;
        LinearLayout.LayoutParams layoutParams3;
        LinearLayout.LayoutParams layoutParams4;
        Intrinsics.checkNotNullParameter(it, "it");
        C946070acM c946070acM = ((ProfileButtonAreaComponent) aUListenerS207S0100000_22.l0).LJIIL;
        LinearLayout.LayoutParams layoutParams5 = null;
        if (c946070acM != null) {
            layoutParams = c946070acM.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof LinearLayout.LayoutParams) && (layoutParams4 = (LinearLayout.LayoutParams) layoutParams) != null) {
            fValueOf = Float.valueOf(layoutParams4.weight);
        } else {
            fValueOf = null;
        }
        if (Intrinsics.areEqual(fValueOf, 0.0f)) {
            C946070acM c946070acM2 = ((ProfileButtonAreaComponent) aUListenerS207S0100000_22.l0).LJIIL;
            if (c946070acM2 != null) {
                layoutParams2 = c946070acM2.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams3 = (LinearLayout.LayoutParams) layoutParams2) != null) {
                layoutParams3.weight = 1.0f;
            }
        }
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ProfileFollowButtonView profileFollowButtonView = ((ProfileButtonAreaComponent) aUListenerS207S0100000_22.l0).LJIIIIZZ;
        if (profileFollowButtonView != null) {
            ViewGroup.LayoutParams layoutParams6 = profileFollowButtonView.getLayoutParams();
            if (layoutParams6 != null) {
                layoutParams5 = (LinearLayout.LayoutParams) layoutParams6;
                layoutParams5.weight = 0.0f;
                layoutParams6.width = iIntValue;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(profileFollowButtonView, layoutParams5);
        }
    }

    public static final void onAnimationUpdate$11(AUListenerS207S0100000_22 aUListenerS207S0100000_22, ValueAnimator it) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        FrameLayout mPreIconContainer = ((UIStyle3) aUListenerS207S0100000_22.l0).LIZIZ.getMPreIconContainer();
        if (mPreIconContainer != null) {
            FrameLayout mPreIconContainer2 = ((UIStyle3) aUListenerS207S0100000_22.l0).LIZIZ.getMPreIconContainer();
            if (mPreIconContainer2 != null && (layoutParams = mPreIconContainer2.getLayoutParams()) != null) {
                Object animatedValue = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                layoutParams.height = ((Integer) animatedValue).intValue();
                Object animatedValue2 = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
                layoutParams.width = ((Integer) animatedValue2).intValue();
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(mPreIconContainer, layoutParams);
        }
    }

    public static final void onAnimationUpdate$15(AUListenerS207S0100000_22 aUListenerS207S0100000_22, ValueAnimator it) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        FrameLayout mPreIconContainer = ((C924060a2r) aUListenerS207S0100000_22.l0).LIZIZ.getMPreIconContainer();
        if (mPreIconContainer != null) {
            FrameLayout mPreIconContainer2 = ((C924060a2r) aUListenerS207S0100000_22.l0).LIZIZ.getMPreIconContainer();
            if (mPreIconContainer2 != null && (layoutParams = mPreIconContainer2.getLayoutParams()) != null) {
                Object animatedValue = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                layoutParams.height = ((Integer) animatedValue).intValue();
                Object animatedValue2 = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
                layoutParams.width = ((Integer) animatedValue2).intValue();
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(mPreIconContainer, layoutParams);
        }
    }

    public static final void onAnimationUpdate$18(AUListenerS207S0100000_22 aUListenerS207S0100000_22, ValueAnimator it) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        FrameLayout mPreIconContainer = ((C924050a2q) aUListenerS207S0100000_22.l0).LIZIZ.getMPreIconContainer();
        if (mPreIconContainer != null) {
            FrameLayout mPreIconContainer2 = ((C924050a2q) aUListenerS207S0100000_22.l0).LIZIZ.getMPreIconContainer();
            if (mPreIconContainer2 != null && (layoutParams = mPreIconContainer2.getLayoutParams()) != null) {
                Object animatedValue = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                layoutParams.height = ((Integer) animatedValue).intValue();
                Object animatedValue2 = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
                layoutParams.width = ((Integer) animatedValue2).intValue();
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(mPreIconContainer, layoutParams);
        }
    }

    public static final void onAnimationUpdate$16(AUListenerS207S0100000_22 aUListenerS207S0100000_22, ValueAnimator it) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup bottomGroup = ((C924050a2q) aUListenerS207S0100000_22.l0).LIZIZ.getBottomGroup();
        ViewGroup.LayoutParams layoutParams3 = null;
        if (bottomGroup != null) {
            ViewGroup bottomGroup2 = ((C924050a2q) aUListenerS207S0100000_22.l0).LIZIZ.getBottomGroup();
            if (bottomGroup2 != null) {
                layoutParams2 = bottomGroup2.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            marginLayoutParams.bottomMargin = ((Integer) animatedValue).intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bottomGroup, marginLayoutParams);
        }
        ViewGroup midGroup = ((C924050a2q) aUListenerS207S0100000_22.l0).LIZIZ.getMidGroup();
        if (midGroup != null) {
            ViewGroup midGroup2 = ((C924050a2q) aUListenerS207S0100000_22.l0).LIZIZ.getMidGroup();
            if (midGroup2 != null) {
                layoutParams = midGroup2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
            marginLayoutParams2.topMargin = -((Integer) animatedValue2).intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(midGroup, marginLayoutParams2);
        }
        ViewGroup midGroup3 = ((C924050a2q) aUListenerS207S0100000_22.l0).LIZIZ.getMidGroup();
        if (midGroup3 != null) {
            ViewGroup midGroup4 = ((C924050a2q) aUListenerS207S0100000_22.l0).LIZIZ.getMidGroup();
            if (midGroup4 != null) {
                layoutParams3 = midGroup4.getLayoutParams();
            }
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
            int i = ((C924050a2q) aUListenerS207S0100000_22.l0).LIZLLL;
            Object animatedValue3 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Int");
            marginLayoutParams3.leftMargin = i + ((Integer) animatedValue3).intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(midGroup3, marginLayoutParams3);
        }
    }

    public static final void onAnimationUpdate$4(AUListenerS207S0100000_22 aUListenerS207S0100000_22, ValueAnimator it) {
        Float f;
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        Float f2;
        Float f3;
        Float f4;
        Float f5;
        Intrinsics.checkNotNullParameter(it, "it");
        ConstraintLayout constraintLayout = ((GroupPhotoDialogFragment) aUListenerS207S0100000_22.l0).photoContentLayout;
        if (constraintLayout != null) {
            Object animatedValue = it.getAnimatedValue("xOffset");
            if (animatedValue instanceof Float) {
                f = (Float) animatedValue;
            } else {
                f = null;
            }
            float fFloatValue4 = 0.0f;
            if (f != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            constraintLayout.setTranslationX(fFloatValue);
            Object animatedValue2 = it.getAnimatedValue("yOffset");
            if ((animatedValue2 instanceof Float) && (f5 = (Float) animatedValue2) != null) {
                fFloatValue2 = f5.floatValue();
            } else {
                fFloatValue2 = 0.0f;
            }
            constraintLayout.setTranslationY(fFloatValue2);
            Object animatedValue3 = it.getAnimatedValue("scale");
            if ((animatedValue3 instanceof Float) && (f4 = (Float) animatedValue3) != null) {
                float fFloatValue5 = f4.floatValue();
                constraintLayout.setScaleX(fFloatValue5);
                constraintLayout.setScaleY(fFloatValue5);
            }
            Object animatedValue4 = it.getAnimatedValue("rotation");
            if ((animatedValue4 instanceof Float) && (f3 = (Float) animatedValue4) != null) {
                fFloatValue3 = f3.floatValue();
            } else {
                fFloatValue3 = 0.0f;
            }
            constraintLayout.setRotation(fFloatValue3);
            Object animatedValue5 = it.getAnimatedValue("alpha");
            if ((animatedValue5 instanceof Float) && (f2 = (Float) animatedValue5) != null) {
                fFloatValue4 = f2.floatValue();
            }
            constraintLayout.setAlpha(fFloatValue4);
        }
    }
}
