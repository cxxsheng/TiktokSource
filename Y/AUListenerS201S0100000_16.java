package Y;

import X.C0QYY;
import X.C0QZD;
import X.C0R26;
import X.C0RDL;
import X.C1557780qWz;
import X.C20563015Rp;
import X.InterfaceC692490QzE;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.rips.interaction.edit.musicpanel.FormatLiveMusicPlayingAnimationView;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.NormalGiftCombViewV2;
import com.bytedance.creativex.recorder.filter.swipe.FilterSwitcher;
import com.bytedance.creativex.recorder.filter.swipe.ScrollType;
import com.bytedance.creativex.recorder.sticker.panel.RecordStickerPanelMockScene;
import com.bytedance.ies.ui_for_d.view.customView.TabHost;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.view.ColorSelectLayout;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.search.visualsearch.ui.VisualCircleSearchPageGuideView;
import com.ss.android.ugc.aweme.shortvideo.duet.DuetLayoutDragGuide;
import com.ss.android.ugc.aweme.sticker.music.MusicPlayingAnimationView;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.edit.SlotPlayingAnimationView;
import com.ss.android.ugc.gamora.editor.sticker.lyric.LyricView;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes9.dex */
public class AUListenerS201S0100000_16 implements ValueAnimator.AnimatorUpdateListener {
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
            case 26:
                onAnimationUpdate$26(this, valueAnimator);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onAnimationUpdate$27(this, valueAnimator);
                break;
            case 28:
                onAnimationUpdate$28(this, valueAnimator);
                break;
            case 29:
                onAnimationUpdate$29(this, valueAnimator);
                break;
            case 30:
                onAnimationUpdate$30(this, valueAnimator);
                break;
            case 31:
                onAnimationUpdate$31(this, valueAnimator);
                break;
            case 32:
                onAnimationUpdate$32(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onAnimationUpdate$33(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onAnimationUpdate$34(this, valueAnimator);
                break;
        }
    }

    public AUListenerS201S0100000_16(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$1(AUListenerS201S0100000_16 aUListenerS201S0100000_16, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        FormatLiveMusicPlayingAnimationView formatLiveMusicPlayingAnimationView = (FormatLiveMusicPlayingAnimationView) aUListenerS201S0100000_16.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        formatLiveMusicPlayingAnimationView.b = ((Float) animatedValue).floatValue();
    }

    public static final void onAnimationUpdate$10(AUListenerS201S0100000_16 aUListenerS201S0100000_16, ValueAnimator valueAnimator) {
        C0QYY c0qyy = (C0QYY) aUListenerS201S0100000_16.l0;
        c0qyy.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        c0qyy.a = fFloatValue;
        c0qyy.g.setTranslationX(fFloatValue);
    }

    public static final void onAnimationUpdate$11(AUListenerS201S0100000_16 aUListenerS201S0100000_16, ValueAnimator valueAnimator) {
        C0QZD c0qzd = (C0QZD) aUListenerS201S0100000_16.l0;
        c0qzd.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        c0qzd.a = fFloatValue;
        c0qzd.g.setTranslationX(fFloatValue);
    }

    public static final void onAnimationUpdate$12(AUListenerS201S0100000_16 aUListenerS201S0100000_16, ValueAnimator valueAnimator) {
        C0QZD c0qzd = (C0QZD) aUListenerS201S0100000_16.l0;
        c0qzd.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        c0qzd.a = fFloatValue;
        c0qzd.g.setTranslationX(fFloatValue);
    }

    public static final void onAnimationUpdate$13(AUListenerS201S0100000_16 aUListenerS201S0100000_16, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        FrameLayout frameLayout = ((VisualCircleSearchPageGuideView) aUListenerS201S0100000_16.l0).LIZLLL;
        if (frameLayout != null) {
            Object animatedValue = animation.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            frameLayout.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$14(AUListenerS201S0100000_16 aUListenerS201S0100000_16, ValueAnimator alphaAnimation) {
        Intrinsics.checkNotNullParameter(alphaAnimation, "alphaAnimation");
        DuetLayoutDragGuide duetLayoutDragGuide = (DuetLayoutDragGuide) aUListenerS201S0100000_16.l0;
        Object animatedValue = alphaAnimation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        duetLayoutDragGuide.c.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$16(AUListenerS201S0100000_16 aUListenerS201S0100000_16, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        MusicPlayingAnimationView musicPlayingAnimationView = (MusicPlayingAnimationView) aUListenerS201S0100000_16.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        musicPlayingAnimationView.b = ((Float) animatedValue).floatValue();
    }

    public static final void onAnimationUpdate$17(AUListenerS201S0100000_16 aUListenerS201S0100000_16, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        MusicPlayingAnimationView musicPlayingAnimationView = (MusicPlayingAnimationView) aUListenerS201S0100000_16.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        musicPlayingAnimationView.c = ((Float) animatedValue).floatValue();
    }

    public static final void onAnimationUpdate$19(AUListenerS201S0100000_16 aUListenerS201S0100000_16, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        SlotPlayingAnimationView slotPlayingAnimationView = (SlotPlayingAnimationView) aUListenerS201S0100000_16.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        slotPlayingAnimationView.b = ((Float) animatedValue).floatValue();
    }

    public static final void onAnimationUpdate$2(AUListenerS201S0100000_16 aUListenerS201S0100000_16, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        FormatLiveMusicPlayingAnimationView formatLiveMusicPlayingAnimationView = (FormatLiveMusicPlayingAnimationView) aUListenerS201S0100000_16.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        formatLiveMusicPlayingAnimationView.c = ((Float) animatedValue).floatValue();
    }

    public static final void onAnimationUpdate$20(AUListenerS201S0100000_16 aUListenerS201S0100000_16, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        SlotPlayingAnimationView slotPlayingAnimationView = (SlotPlayingAnimationView) aUListenerS201S0100000_16.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        slotPlayingAnimationView.c = ((Float) animatedValue).floatValue();
    }

    public static final void onAnimationUpdate$33(AUListenerS201S0100000_16 aUListenerS201S0100000_16, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        com.ss.android.ugc.aweme.music.view.MusicPlayingAnimationView musicPlayingAnimationView = (com.ss.android.ugc.aweme.music.view.MusicPlayingAnimationView) aUListenerS201S0100000_16.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        musicPlayingAnimationView.b = ((Float) animatedValue).floatValue();
    }

    public static final void onAnimationUpdate$34(AUListenerS201S0100000_16 aUListenerS201S0100000_16, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        com.ss.android.ugc.aweme.music.view.MusicPlayingAnimationView musicPlayingAnimationView = (com.ss.android.ugc.aweme.music.view.MusicPlayingAnimationView) aUListenerS201S0100000_16.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        musicPlayingAnimationView.c = ((Float) animatedValue).floatValue();
    }

    public static final void onAnimationUpdate$6(AUListenerS201S0100000_16 aUListenerS201S0100000_16, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View viewRequireView = ((RecordStickerPanelMockScene) aUListenerS201S0100000_16.l0).requireView();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        viewRequireView.setTranslationY(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$7(AUListenerS201S0100000_16 aUListenerS201S0100000_16, ValueAnimator valueAnimator) {
        ((TabHost) aUListenerS201S0100000_16.l0).e.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
    }

    public static final void onAnimationUpdate$9(AUListenerS201S0100000_16 aUListenerS201S0100000_16, ValueAnimator valueAnimator) {
        C0QYY c0qyy = (C0QYY) aUListenerS201S0100000_16.l0;
        c0qyy.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        c0qyy.a = fFloatValue;
        c0qyy.g.setTranslationX(fFloatValue);
    }

    public static final void onAnimationUpdate$0(AUListenerS201S0100000_16 aUListenerS201S0100000_16, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        FormatLiveMusicPlayingAnimationView formatLiveMusicPlayingAnimationView = (FormatLiveMusicPlayingAnimationView) aUListenerS201S0100000_16.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        formatLiveMusicPlayingAnimationView.a = ((Float) animatedValue).floatValue();
        ((FormatLiveMusicPlayingAnimationView) aUListenerS201S0100000_16.l0).postInvalidate();
    }

    public static final void onAnimationUpdate$15(AUListenerS201S0100000_16 aUListenerS201S0100000_16, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        MusicPlayingAnimationView musicPlayingAnimationView = (MusicPlayingAnimationView) aUListenerS201S0100000_16.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        musicPlayingAnimationView.a = ((Float) animatedValue).floatValue();
        ((MusicPlayingAnimationView) aUListenerS201S0100000_16.l0).postInvalidate();
    }

    public static final void onAnimationUpdate$18(AUListenerS201S0100000_16 aUListenerS201S0100000_16, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        SlotPlayingAnimationView slotPlayingAnimationView = (SlotPlayingAnimationView) aUListenerS201S0100000_16.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        slotPlayingAnimationView.a = ((Float) animatedValue).floatValue();
        ((SlotPlayingAnimationView) aUListenerS201S0100000_16.l0).postInvalidate();
    }

    public static final void onAnimationUpdate$22(AUListenerS201S0100000_16 aUListenerS201S0100000_16, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ImageView imageView = ((LyricView) aUListenerS201S0100000_16.l0).o;
        if (imageView != null) {
            Object animatedValue = animation.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            imageView.setAlpha(((Float) animatedValue).floatValue());
        }
        ImageView imageView2 = ((LyricView) aUListenerS201S0100000_16.l0).o;
        if (imageView2 != null) {
            imageView2.requestLayout();
        }
    }

    public static final void onAnimationUpdate$25(AUListenerS201S0100000_16 aUListenerS201S0100000_16, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC692490QzE interfaceC692490QzE = (InterfaceC692490QzE) ((Ref.ObjectRef) aUListenerS201S0100000_16.l0).element;
        if (interfaceC692490QzE != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            interfaceC692490QzE.LLLLZLLLI(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$26(AUListenerS201S0100000_16 aUListenerS201S0100000_16, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC692490QzE interfaceC692490QzE = (InterfaceC692490QzE) ((Ref.ObjectRef) aUListenerS201S0100000_16.l0).element;
        if (interfaceC692490QzE != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            interfaceC692490QzE.setScale(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$27(AUListenerS201S0100000_16 aUListenerS201S0100000_16, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        for (InterfaceC692490QzE interfaceC692490QzE : (List) aUListenerS201S0100000_16.l0) {
            Object animatedValue = value.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            interfaceC692490QzE.LLLLZLLLI(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$28(AUListenerS201S0100000_16 aUListenerS201S0100000_16, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC692490QzE interfaceC692490QzE = (InterfaceC692490QzE) ((Ref.ObjectRef) aUListenerS201S0100000_16.l0).element;
        if (interfaceC692490QzE != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            interfaceC692490QzE.setScale(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$29(AUListenerS201S0100000_16 aUListenerS201S0100000_16, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        for (InterfaceC692490QzE interfaceC692490QzE : (List) aUListenerS201S0100000_16.l0) {
            Object animatedValue = value.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            interfaceC692490QzE.LLLLZLLLI(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$30(AUListenerS201S0100000_16 aUListenerS201S0100000_16, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC692490QzE interfaceC692490QzE = (InterfaceC692490QzE) ((Ref.ObjectRef) aUListenerS201S0100000_16.l0).element;
        if (interfaceC692490QzE != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            interfaceC692490QzE.LLLIIII(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$31(AUListenerS201S0100000_16 aUListenerS201S0100000_16, ValueAnimator value) {
        Intrinsics.checkNotNullParameter(value, "value");
        for (InterfaceC692490QzE interfaceC692490QzE : (List) aUListenerS201S0100000_16.l0) {
            Object animatedValue = value.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            interfaceC692490QzE.LLLLZLLLI(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$32(AUListenerS201S0100000_16 aUListenerS201S0100000_16, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        com.ss.android.ugc.aweme.music.view.MusicPlayingAnimationView musicPlayingAnimationView = (com.ss.android.ugc.aweme.music.view.MusicPlayingAnimationView) aUListenerS201S0100000_16.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        musicPlayingAnimationView.a = ((Float) animatedValue).floatValue();
        ((com.ss.android.ugc.aweme.music.view.MusicPlayingAnimationView) aUListenerS201S0100000_16.l0).postInvalidate();
    }

    public static final void onAnimationUpdate$4(AUListenerS201S0100000_16 aUListenerS201S0100000_16, ValueAnimator it) {
        Integer num;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            View view = ((C20563015Rp) aUListenerS201S0100000_16.l0).LJI;
            if (view != null && (layoutParams = view.getLayoutParams()) != null) {
                C20563015Rp c20563015Rp = (C20563015Rp) aUListenerS201S0100000_16.l0;
                layoutParams.height = num.intValue();
                View view2 = c20563015Rp.LJI;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
                }
            }
            Function1<? super Integer, Unit> function1 = ((C20563015Rp) aUListenerS201S0100000_16.l0).LJFF;
            if (function1 != null) {
                function1.invoke(num);
            }
        }
    }

    public static final void onAnimationUpdate$5(AUListenerS201S0100000_16 aUListenerS201S0100000_16, ValueAnimator animation) {
        ScrollType scrollType;
        Intrinsics.checkNotNullParameter(animation, "animation");
        C0R26 c0r26 = ((FilterSwitcher) aUListenerS201S0100000_16.l0).LIZIZ;
        if (c0r26 != null) {
            Object animatedValue = animation.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = ((Float) animatedValue).floatValue();
            FilterSwitcher filterSwitcher = (FilterSwitcher) aUListenerS201S0100000_16.l0;
            Object animatedValue2 = animation.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue2 = ((Float) animatedValue2).floatValue();
            filterSwitcher.getClass();
            if (fFloatValue2 < 1.0E-5f) {
                scrollType = ScrollType.LEFT;
            } else {
                scrollType = ScrollType.RIGHT;
            }
            c0r26.LIZ(fFloatValue, scrollType);
        }
    }

    public static final void onAnimationUpdate$8(AUListenerS201S0100000_16 aUListenerS201S0100000_16, ValueAnimator animator) {
        Activity activity;
        Window window;
        Intrinsics.checkNotNullParameter(animator, "animator");
        Context context = ((C1557780qWz) aUListenerS201S0100000_16.l0).getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null && (window = activity.getWindow()) != null) {
            Object animatedValue = animator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            window.setStatusBarColor(((Integer) animatedValue).intValue());
        }
    }

    public static final void onAnimationUpdate$21(AUListenerS201S0100000_16 aUListenerS201S0100000_16, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ColorSelectLayout colorSelectLayout = ((LyricView) aUListenerS201S0100000_16.l0).q;
        Intrinsics.checkNotNull(colorSelectLayout);
        Object parent = colorSelectLayout.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        ViewGroup.LayoutParams layoutParams = ((View) parent).getLayoutParams();
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.width = ((Integer) animatedValue).intValue();
        ColorSelectLayout colorSelectLayout2 = ((LyricView) aUListenerS201S0100000_16.l0).q;
        Intrinsics.checkNotNull(colorSelectLayout2);
        Object parent2 = colorSelectLayout2.getParent();
        Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.View");
        ((View) parent2).getParent().requestLayout();
    }

    public static final void onAnimationUpdate$23(AUListenerS201S0100000_16 aUListenerS201S0100000_16, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        for (C0RDL c0rdl : (List) aUListenerS201S0100000_16.l0) {
            if (!c0rdl.LLLLJ()) {
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                if (((Float) animatedValue).floatValue() > 0.49803922f) {
                }
            }
            Object animatedValue2 = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            c0rdl.q1(((Float) animatedValue2).floatValue());
            c0rdl.LLLJIL(0);
        }
    }

    public static final void onAnimationUpdate$24(AUListenerS201S0100000_16 aUListenerS201S0100000_16, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        for (C0RDL c0rdl : (List) aUListenerS201S0100000_16.l0) {
            if (!c0rdl.LLLLJ()) {
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                if (((Float) animatedValue).floatValue() > 0.49803922f) {
                }
            }
            Object animatedValue2 = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            c0rdl.q1(((Float) animatedValue2).floatValue());
            c0rdl.LLLJIL(0);
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS201S0100000_16 aUListenerS201S0100000_16, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        TextView textView = (TextView) ((NormalGiftCombViewV2) aUListenerS201S0100000_16.l0).LJIILJJIL(R.id.d83);
        if (textView != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            textView.setTextColor(((Integer) animatedValue).intValue());
        }
        TextView textView2 = (TextView) ((NormalGiftCombViewV2) aUListenerS201S0100000_16.l0).LJIILJJIL(R.id.d9a);
        if (textView2 != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
            textView2.setTextColor(((Integer) animatedValue2).intValue());
        }
    }
}
