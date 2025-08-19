package Y;

import X.AbstractC1615370s1s;
import X.C1610530ru4;
import X.C1611990rwQ;
import X.C1621630sBy;
import X.C1624060sFt;
import X.C1641050shI;
import X.C1689206ch;
import X.InterfaceC1162704Zy;
import X.InterfaceC1613830rzO;
import android.animation.ValueAnimator;
import android.graphics.BitmapShader;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Shader;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.GiftSwitchImageView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveSendGiftAnimationView;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.GiftIconMaskView;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.ui.LikeEggProgressBar;
import com.bytedance.android.livesdk.tetris.PublicScreenTetrominoV2;
import com.bytedance.android.livesdk.widget.PublicScreenEdgeTransparentView;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class AUListenerS216S0100000_32 implements ValueAnimator.AnimatorUpdateListener {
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
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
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
        }
    }

    public AUListenerS216S0100000_32(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$0(AUListenerS216S0100000_32 aUListenerS216S0100000_32, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Function1<? super ValueAnimator, Unit> function1 = ((C1624060sFt) aUListenerS216S0100000_32.l0).LJ;
        if (function1 != null) {
            function1.invoke(animation);
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS216S0100000_32 aUListenerS216S0100000_32, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Function1<? super ValueAnimator, Unit> function1 = ((C1624060sFt) aUListenerS216S0100000_32.l0).LJ;
        if (function1 != null) {
            function1.invoke(animation);
        }
    }

    public static final void onAnimationUpdate$15(AUListenerS216S0100000_32 aUListenerS216S0100000_32, ValueAnimator valueAnimator) {
        float f;
        LiveSendGiftAnimationView liveSendGiftAnimationView = (LiveSendGiftAnimationView) aUListenerS216S0100000_32.l0;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f2 = -((liveSendGiftAnimationView.j.getWidth() - liveSendGiftAnimationView.c.getWidth()) / 2.0f);
        if (fFloatValue > f2) {
            f = 0.0f;
        } else {
            f = f2 - fFloatValue;
        }
        liveSendGiftAnimationView.c.setClipBounds(new Rect((int) f, 0, liveSendGiftAnimationView.d.getWidth(), liveSendGiftAnimationView.d.getHeight()));
    }

    public static final void onAnimationUpdate$18(AUListenerS216S0100000_32 aUListenerS216S0100000_32, ValueAnimator animator) {
        Integer num;
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            int iIntValue = num.intValue();
            LikeEggProgressBar likeEggProgressBar = ((C1610530ru4) aUListenerS216S0100000_32.l0).a;
            if (likeEggProgressBar != null) {
                likeEggProgressBar.setProgress(iIntValue);
            }
        }
    }

    public static final void onAnimationUpdate$19(AUListenerS216S0100000_32 aUListenerS216S0100000_32, ValueAnimator animator) {
        Integer num;
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            int iIntValue = num.intValue();
            TextView textView = ((C1610530ru4) aUListenerS216S0100000_32.l0).d;
            if (textView != null) {
                LayoutParamExtensionsKt.LJIIL(textView, iIntValue);
            }
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS216S0100000_32 aUListenerS216S0100000_32, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((AbstractC1615370s1s) aUListenerS216S0100000_32.l0).LJFF.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = ((Integer) animatedValue).intValue();
        ((AbstractC1615370s1s) aUListenerS216S0100000_32.l0).LIZJ().requestLayout();
    }

    public static final void onAnimationUpdate$4(AUListenerS216S0100000_32 aUListenerS216S0100000_32, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((AbstractC1615370s1s) aUListenerS216S0100000_32.l0).LJFF.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = ((Integer) animatedValue).intValue();
        ((AbstractC1615370s1s) aUListenerS216S0100000_32.l0).LIZJ().requestLayout();
    }

    public static final void onAnimationUpdate$6(AUListenerS216S0100000_32 aUListenerS216S0100000_32, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View viewD1 = ((GiftSwitchImageView) aUListenerS216S0100000_32.l0).D1(R.id.zo9);
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        viewD1.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$7(AUListenerS216S0100000_32 aUListenerS216S0100000_32, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View viewD1 = ((GiftSwitchImageView) aUListenerS216S0100000_32.l0).D1(R.id.zn1);
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        viewD1.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$9(AUListenerS216S0100000_32 aUListenerS216S0100000_32, ValueAnimator valueAnimator) {
        float f;
        LiveSendGiftAnimationView liveSendGiftAnimationView = (LiveSendGiftAnimationView) aUListenerS216S0100000_32.l0;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f2 = -((liveSendGiftAnimationView.j.getWidth() - liveSendGiftAnimationView.g.getWidth()) / 2.0f);
        if (fFloatValue > f2) {
            f = 0.0f;
        } else {
            f = f2 - fFloatValue;
        }
        liveSendGiftAnimationView.g.setClipBounds(new Rect((int) f, 0, liveSendGiftAnimationView.g.getWidth(), liveSendGiftAnimationView.g.getHeight()));
    }

    public static final void onAnimationUpdate$10(AUListenerS216S0100000_32 aUListenerS216S0100000_32, ValueAnimator valueAnimator) {
        float width;
        LiveSendGiftAnimationView liveSendGiftAnimationView = (LiveSendGiftAnimationView) aUListenerS216S0100000_32.l0;
        float width2 = ((liveSendGiftAnimationView.j.getWidth() - liveSendGiftAnimationView.d.getWidth()) / 2.0f) + liveSendGiftAnimationView.d.getWidth();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (fFloatValue < (-width2)) {
            width = liveSendGiftAnimationView.d.getWidth();
        } else {
            width = liveSendGiftAnimationView.d.getWidth() - (fFloatValue + width2);
        }
        liveSendGiftAnimationView.d.setClipBounds(new Rect((int) width, 0, liveSendGiftAnimationView.d.getWidth(), liveSendGiftAnimationView.d.getHeight()));
    }

    public static final void onAnimationUpdate$11(AUListenerS216S0100000_32 aUListenerS216S0100000_32, ValueAnimator valueAnimator) {
        float width;
        LiveSendGiftAnimationView liveSendGiftAnimationView = (LiveSendGiftAnimationView) aUListenerS216S0100000_32.l0;
        float width2 = (liveSendGiftAnimationView.j.getWidth() - liveSendGiftAnimationView.c.getWidth()) / 2.0f;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (fFloatValue < width2) {
            width = liveSendGiftAnimationView.c.getWidth();
        } else {
            width = liveSendGiftAnimationView.c.getWidth() - (fFloatValue - width2);
        }
        liveSendGiftAnimationView.c.setClipBounds(new Rect(0, 0, (int) width, liveSendGiftAnimationView.d.getHeight()));
    }

    public static final void onAnimationUpdate$12(AUListenerS216S0100000_32 aUListenerS216S0100000_32, ValueAnimator valueAnimator) {
        float width;
        LiveSendGiftAnimationView liveSendGiftAnimationView = (LiveSendGiftAnimationView) aUListenerS216S0100000_32.l0;
        float width2 = ((liveSendGiftAnimationView.j.getWidth() - liveSendGiftAnimationView.f.getWidth()) / 2.0f) + liveSendGiftAnimationView.f.getWidth();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (fFloatValue < (-width2)) {
            width = liveSendGiftAnimationView.f.getWidth();
        } else {
            width = liveSendGiftAnimationView.f.getWidth() - (fFloatValue + width2);
        }
        liveSendGiftAnimationView.f.setClipBounds(new Rect((int) width, 0, liveSendGiftAnimationView.f.getWidth(), liveSendGiftAnimationView.f.getHeight()));
    }

    public static final void onAnimationUpdate$13(AUListenerS216S0100000_32 aUListenerS216S0100000_32, ValueAnimator valueAnimator) {
        float width;
        LiveSendGiftAnimationView liveSendGiftAnimationView = (LiveSendGiftAnimationView) aUListenerS216S0100000_32.l0;
        float width2 = (liveSendGiftAnimationView.j.getWidth() - liveSendGiftAnimationView.g.getWidth()) / 2.0f;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (fFloatValue < width2) {
            width = liveSendGiftAnimationView.g.getWidth();
        } else {
            width = liveSendGiftAnimationView.g.getWidth() - (fFloatValue - width2);
        }
        liveSendGiftAnimationView.g.setClipBounds(new Rect(0, 0, (int) width, liveSendGiftAnimationView.g.getHeight()));
    }

    public static final void onAnimationUpdate$14(AUListenerS216S0100000_32 aUListenerS216S0100000_32, ValueAnimator valueAnimator) {
        float f;
        LiveSendGiftAnimationView liveSendGiftAnimationView = (LiveSendGiftAnimationView) aUListenerS216S0100000_32.l0;
        float width = ((liveSendGiftAnimationView.j.getWidth() - liveSendGiftAnimationView.d.getWidth()) / 2.0f) + liveSendGiftAnimationView.d.getWidth();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (fFloatValue > width) {
            f = 0.0f;
        } else {
            f = width - fFloatValue;
        }
        liveSendGiftAnimationView.d.setClipBounds(new Rect(0, 0, (int) f, liveSendGiftAnimationView.d.getHeight()));
    }

    public static final void onAnimationUpdate$2(AUListenerS216S0100000_32 aUListenerS216S0100000_32, ValueAnimator va) {
        InterfaceC1162704Zy<Float> interfaceC1162704ZyLJJIJIIJIL;
        Integer num;
        Intrinsics.checkNotNullParameter(va, "va");
        Object animatedValue = va.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            ((C1611990rwQ) aUListenerS216S0100000_32.l0).a.LIZ().ng0().al1().setValue(Integer.valueOf(num.intValue()));
        }
        InterfaceC1613830rzO interfaceC1613830rzOLIZJ = C1689206ch.LIZJ(0L, ((C1611990rwQ) aUListenerS216S0100000_32.l0).getDataCenter());
        if (interfaceC1613830rzOLIZJ != null && (interfaceC1162704ZyLJJIJIIJIL = interfaceC1613830rzOLIZJ.LJJIJIIJIL()) != null) {
            interfaceC1162704ZyLJJIJIIJIL.setValue(Float.valueOf(va.getAnimatedFraction()));
        }
    }

    public static final void onAnimationUpdate$20(AUListenerS216S0100000_32 aUListenerS216S0100000_32, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (((PublicScreenTetrominoV2) aUListenerS216S0100000_32.l0).G && (animation.getAnimatedValue() instanceof Integer)) {
            Object animatedValue = animation.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) animatedValue).intValue();
            PublicScreenEdgeTransparentView publicScreenEdgeTransparentView = null;
            if (Math.abs(iIntValue) < 10) {
                PublicScreenEdgeTransparentView publicScreenEdgeTransparentView2 = ((PublicScreenTetrominoV2) aUListenerS216S0100000_32.l0).f6915t;
                if (publicScreenEdgeTransparentView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("textMessageContainer");
                } else {
                    publicScreenEdgeTransparentView = publicScreenEdgeTransparentView2;
                }
                publicScreenEdgeTransparentView.setTranslationY(0.0f);
                return;
            }
            PublicScreenEdgeTransparentView publicScreenEdgeTransparentView3 = ((PublicScreenTetrominoV2) aUListenerS216S0100000_32.l0).f6915t;
            if (publicScreenEdgeTransparentView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textMessageContainer");
            } else {
                publicScreenEdgeTransparentView = publicScreenEdgeTransparentView3;
            }
            publicScreenEdgeTransparentView.setTranslationY(iIntValue);
        }
    }

    public static final void onAnimationUpdate$5(AUListenerS216S0100000_32 aUListenerS216S0100000_32, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((GiftSwitchImageView) aUListenerS216S0100000_32.l0).getLayoutParams();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.width = ((Integer) animatedValue).intValue();
        GiftSwitchImageView giftSwitchImageView = (GiftSwitchImageView) aUListenerS216S0100000_32.l0;
        float fLIZIZ = giftSwitchImageView.j + C1641050shI.LIZIZ(68);
        Intrinsics.checkNotNull(it.getAnimatedValue(), "null cannot be cast to non-null type kotlin.Int");
        giftSwitchImageView.setX(fLIZIZ - ((Integer) r0).intValue());
        ((GiftSwitchImageView) aUListenerS216S0100000_32.l0).requestLayout();
    }

    public static final void onAnimationUpdate$8(AUListenerS216S0100000_32 aUListenerS216S0100000_32, ValueAnimator valueAnimator) {
        float f;
        LiveSendGiftAnimationView liveSendGiftAnimationView = (LiveSendGiftAnimationView) aUListenerS216S0100000_32.l0;
        float width = ((liveSendGiftAnimationView.j.getWidth() - liveSendGiftAnimationView.f.getWidth()) / 2.0f) + liveSendGiftAnimationView.f.getWidth();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (fFloatValue > width) {
            f = 0.0f;
        } else {
            f = width - fFloatValue;
        }
        liveSendGiftAnimationView.f.setClipBounds(new Rect(0, 0, (int) f, liveSendGiftAnimationView.f.getHeight()));
    }

    public static final void onAnimationUpdate$16(AUListenerS216S0100000_32 aUListenerS216S0100000_32, ValueAnimator it) {
        float fFloatValue;
        LinearGradient linearGradient;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getAnimatedValue() instanceof Float) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            fFloatValue = ((Float) animatedValue).floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        if (((GiftIconMaskView) aUListenerS216S0100000_32.l0).g == 0) {
            linearGradient = new LinearGradient(0.0f, C1621630sBy.LIZIZ(40.0f), fFloatValue, C1621630sBy.LIZIZ(40.0f) - fFloatValue, new int[]{0, -1, 0}, new float[]{0.3f, 0.5f, 0.7f}, Shader.TileMode.CLAMP);
        } else {
            float f = fFloatValue;
            linearGradient = new LinearGradient(0.0f, 0.0f, f, f, new int[]{0, -1, 0}, new float[]{0.3f, 0.5f, 0.7f}, Shader.TileMode.CLAMP);
        }
        BitmapShader bitmapShader = ((GiftIconMaskView) aUListenerS216S0100000_32.l0).e;
        Intrinsics.checkNotNull(bitmapShader);
        ((GiftIconMaskView) aUListenerS216S0100000_32.l0).a.setShader(new ComposeShader(linearGradient, bitmapShader, PorterDuff.Mode.DST_ATOP));
        ((GiftIconMaskView) aUListenerS216S0100000_32.l0).invalidate();
    }
}
