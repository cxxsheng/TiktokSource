package Y;

import X.C0B2A;
import X.C0BP2;
import X.C1180980gjF;
import X.C280910Asw;
import X.C284390AyY;
import X.C290980BLx;
import X.C291890BPk;
import X.C305070Bqo;
import android.animation.ValueAnimator;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.notes.NotesMomentAudioComponent;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.LiveAvatarCircleView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.LiveAvatarViewAnimManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.feedliveshare.screen.widget.FlsProfileTabView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.voice.VoiceToTextCellUI;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.xtab.newtab.revisitarea.skylight.ui.MainTabLiveSkylightCircleView;
import com.ss.android.ugc.exview.ExTextView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class AUListenerS193S0100000_6 implements ValueAnimator.AnimatorUpdateListener {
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
            case 24:
                onAnimationUpdate$24(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onAnimationUpdate$25(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$10(AUListenerS193S0100000_6 aUListenerS193S0100000_6, ValueAnimator valueAnimator) {
        ((FlsProfileTabView) aUListenerS193S0100000_6.l0).LIZ(valueAnimator);
    }

    public static final void onAnimationUpdate$9(AUListenerS193S0100000_6 aUListenerS193S0100000_6, ValueAnimator valueAnimator) {
        ((FlsProfileTabView) aUListenerS193S0100000_6.l0).LIZ(valueAnimator);
    }

    public AUListenerS193S0100000_6(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$12(AUListenerS193S0100000_6 aUListenerS193S0100000_6, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        RecyclerView recyclerView = (RecyclerView) aUListenerS193S0100000_6.l0;
        Intrinsics.checkNotNull(recyclerView);
        LayoutParamExtensionsKt.LJII(iIntValue, recyclerView);
    }

    public static final void onAnimationUpdate$13(AUListenerS193S0100000_6 aUListenerS193S0100000_6, ValueAnimator valueAnimator) {
        ((ImageView) aUListenerS193S0100000_6.l0).setX(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static final void onAnimationUpdate$14(AUListenerS193S0100000_6 aUListenerS193S0100000_6, ValueAnimator valueAnimator) {
        ((ImageView) aUListenerS193S0100000_6.l0).setX(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static final void onAnimationUpdate$15(AUListenerS193S0100000_6 aUListenerS193S0100000_6, ValueAnimator valueAnimator) {
        ((ImageView) aUListenerS193S0100000_6.l0).setX(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static final void onAnimationUpdate$16(AUListenerS193S0100000_6 aUListenerS193S0100000_6, ValueAnimator valueAnimator) {
        ((ImageView) aUListenerS193S0100000_6.l0).setX(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static final void onAnimationUpdate$17(AUListenerS193S0100000_6 aUListenerS193S0100000_6, ValueAnimator valueAnimator) {
        ((ImageView) aUListenerS193S0100000_6.l0).setX(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static final void onAnimationUpdate$18(AUListenerS193S0100000_6 aUListenerS193S0100000_6, ValueAnimator valueAnimator) {
        ((ImageView) aUListenerS193S0100000_6.l0).setX(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static final void onAnimationUpdate$25(AUListenerS193S0100000_6 aUListenerS193S0100000_6, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = (View) aUListenerS193S0100000_6.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        C284390AyY.LIZIZ(((Integer) animatedValue).intValue(), view);
    }

    public static final void onAnimationUpdate$4(AUListenerS193S0100000_6 aUListenerS193S0100000_6, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((C280910Asw) aUListenerS193S0100000_6.l0).LJII.setProgress(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$5(AUListenerS193S0100000_6 aUListenerS193S0100000_6, ValueAnimator valueAnimator) {
        UIUtils.updateLayout(((C0B2A) aUListenerS193S0100000_6.l0).LIZLLL, Math.max(((Integer) ((C0B2A) aUListenerS193S0100000_6.l0).LJIILLIIL.getAnimatedValue()).intValue(), 1), -3);
    }

    public static final void onAnimationUpdate$7(AUListenerS193S0100000_6 aUListenerS193S0100000_6, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        IndicatorExternalsKt.LIZ((View) aUListenerS193S0100000_6.l0, Integer.parseInt(it.getAnimatedValue().toString()));
    }

    public static final void onAnimationUpdate$0(AUListenerS193S0100000_6 aUListenerS193S0100000_6, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ImageView imageView = ((NotesMomentAudioComponent) aUListenerS193S0100000_6.l0).o;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        imageView.setScaleX(((Float) animatedValue).floatValue());
        ImageView imageView2 = ((NotesMomentAudioComponent) aUListenerS193S0100000_6.l0).o;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        imageView2.setScaleY(((Float) animatedValue2).floatValue());
    }

    public static final void onAnimationUpdate$1(AUListenerS193S0100000_6 aUListenerS193S0100000_6, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ImageView imageView = ((NotesMomentAudioComponent) aUListenerS193S0100000_6.l0).d;
        if (imageView != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            imageView.setScaleX(((Float) animatedValue).floatValue());
        }
        ImageView imageView2 = ((NotesMomentAudioComponent) aUListenerS193S0100000_6.l0).d;
        if (imageView2 != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            imageView2.setScaleY(((Float) animatedValue2).floatValue());
        }
    }

    public static final void onAnimationUpdate$19(AUListenerS193S0100000_6 aUListenerS193S0100000_6, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        MainTabLiveSkylightCircleView mainTabLiveSkylightCircleView = ((C291890BPk) aUListenerS193S0100000_6.l0).b;
        if (mainTabLiveSkylightCircleView != null) {
            mainTabLiveSkylightCircleView.setFraction(animatedFraction);
        }
        if (animatedFraction >= 0.5d) {
            animatedFraction = Math.abs(animatedFraction - 1);
        }
        float f = (float) ((animatedFraction * (-0.1d)) + 1);
        CircleImageView circleImageView = ((C291890BPk) aUListenerS193S0100000_6.l0).a;
        if (circleImageView != null) {
            circleImageView.setScaleX(f);
            circleImageView.setScaleY(f);
        }
    }

    public static final void onAnimationUpdate$20(AUListenerS193S0100000_6 aUListenerS193S0100000_6, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup viewGroup = (ViewGroup) aUListenerS193S0100000_6.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        LayoutParamExtensionsKt.setLayoutWidth(viewGroup, ((Integer) animatedValue).intValue());
        ((ViewGroup) aUListenerS193S0100000_6.l0).requestLayout();
    }

    public static final void onAnimationUpdate$21(AUListenerS193S0100000_6 aUListenerS193S0100000_6, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup viewGroup = (ViewGroup) aUListenerS193S0100000_6.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        LayoutParamExtensionsKt.setLayoutWidth(viewGroup, ((Integer) animatedValue).intValue());
        ((ViewGroup) aUListenerS193S0100000_6.l0).requestLayout();
    }

    public static final void onAnimationUpdate$22(AUListenerS193S0100000_6 aUListenerS193S0100000_6, ValueAnimator it) {
        Pair pair;
        float fFloatValue;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if (animatedValue instanceof Pair) {
            pair = (Pair) animatedValue;
        } else {
            pair = null;
        }
        View view = (View) aUListenerS193S0100000_6.l0;
        float fFloatValue2 = 0.0f;
        if (pair != null) {
            fFloatValue = ((Number) pair.getFirst()).floatValue();
            fFloatValue2 = ((Number) pair.getSecond()).floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        view.dispatchTouchEvent(C290980BLx.LIZ(fFloatValue, fFloatValue2, 2));
    }

    public static final void onAnimationUpdate$23(AUListenerS193S0100000_6 aUListenerS193S0100000_6, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((C1180980gjF) aUListenerS193S0100000_6.l0).LJFF;
        if (view != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
        View view2 = ((C1180980gjF) aUListenerS193S0100000_6.l0).LJFF;
        if (view2 != null) {
            view2.requestLayout();
        }
    }

    public static final void onAnimationUpdate$24(AUListenerS193S0100000_6 aUListenerS193S0100000_6, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((C1180980gjF) aUListenerS193S0100000_6.l0).LJFF;
        if (view != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
        View view2 = ((C1180980gjF) aUListenerS193S0100000_6.l0).LJFF;
        if (view2 != null) {
            view2.requestLayout();
        }
    }

    public static final void onAnimationUpdate$6(AUListenerS193S0100000_6 aUListenerS193S0100000_6, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        C305070Bqo c305070Bqo = (C305070Bqo) aUListenerS193S0100000_6.l0;
        ViewGroup.LayoutParams layoutParams = c305070Bqo.getLayoutParams();
        if (layoutParams != null) {
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.width = ((Integer) animatedValue).intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c305070Bqo, layoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    public static final void onAnimationUpdate$8(AUListenerS193S0100000_6 aUListenerS193S0100000_6, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type android.graphics.Point");
        Point point = (Point) animatedValue;
        ((View) aUListenerS193S0100000_6.l0).setTranslationX(point.x);
        ((View) aUListenerS193S0100000_6.l0).setTranslationY(point.y);
    }

    public static final void onAnimationUpdate$11(AUListenerS193S0100000_6 aUListenerS193S0100000_6, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ExTextView exTextView = ((VoiceToTextCellUI) aUListenerS193S0100000_6.l0).voiceToTextTv;
        if (exTextView != null) {
            exTextView.setScaleX(1.0f - (fFloatValue * 0.4f));
        }
        ExTextView exTextView2 = ((VoiceToTextCellUI) aUListenerS193S0100000_6.l0).voiceToTextTv;
        if (exTextView2 != null) {
            exTextView2.setScaleY(1.0f - (0.4f * fFloatValue));
        }
        ExTextView exTextView3 = ((VoiceToTextCellUI) aUListenerS193S0100000_6.l0).voiceToTextTv;
        if (exTextView3 != null) {
            exTextView3.setAlpha(1 - fFloatValue);
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS193S0100000_6 aUListenerS193S0100000_6, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        if (iIntValue >= 0 && iIntValue < 641) {
            float f = iIntValue * 1.0f;
            float f2 = f / r1.LIZJ;
            Iterator<C0BP2> it = ((LiveAvatarViewAnimManager) aUListenerS193S0100000_6.l0).LIZ.iterator();
            while (it.hasNext()) {
                LiveAvatarCircleView liveAvatarCircleView = it.next().LIZ;
                if (liveAvatarCircleView != null) {
                    liveAvatarCircleView.setFraction(f2);
                }
            }
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS193S0100000_6 aUListenerS193S0100000_6, ValueAnimator animation) {
        float f;
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        float animatedFraction = animation.getAnimatedFraction();
        if (animatedFraction <= 0.5f) {
            f = 1.0f - ((animatedFraction / 0.5f) * 0.08f);
        } else {
            f = 0.92f + (((animatedFraction - 0.5f) / 0.5f) * 0.08f);
        }
        Iterator it = ((ArrayList) ((LiveAvatarViewAnimManager) aUListenerS193S0100000_6.l0).LIZ).iterator();
        while (it.hasNext()) {
            C0BP2 c0bp2 = (C0BP2) it.next();
            View view = c0bp2.LIZJ;
            if (view != null) {
                view.setScaleX(f);
            }
            View view2 = c0bp2.LIZJ;
            if (view2 != null) {
                view2.setScaleY(f);
            }
            View view3 = c0bp2.LIZIZ;
            if (view3 != null) {
                view3.setScaleX(f);
            }
            View view4 = c0bp2.LIZIZ;
            if (view4 != null) {
                view4.setScaleY(f);
            }
        }
        if (730 <= iIntValue && iIntValue < 740 && (valueAnimator = (ValueAnimator) ((LiveAvatarViewAnimManager) aUListenerS193S0100000_6.l0).LJFF.getValue()) != null && !valueAnimator.isStarted() && (valueAnimator2 = (ValueAnimator) ((LiveAvatarViewAnimManager) aUListenerS193S0100000_6.l0).LJFF.getValue()) != null) {
            valueAnimator2.start();
        }
    }
}
