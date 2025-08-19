package Y;

import X.C1753180vc9;
import X.InterfaceC1734620v8D;
import X.InterfaceC1734670v8I;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.BottomPanleAnimatorManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.InputPanelUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.SoftInputResizeFuncLayoutView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.hades.HadesEmojiWindowManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes29.dex */
public class AUListenerS7S0102000_34 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public int i1;
    public int i2;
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
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS7S0102000_34 aUListenerS7S0102000_34, ValueAnimator it) {
        Integer num;
        Drawable drawableMutate;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null && num.intValue() >= 0 && num.intValue() <= 255) {
            Drawable background = ((LinearLayout) aUListenerS7S0102000_34.l0).getBackground();
            if (background != null && (drawableMutate = background.mutate()) != null) {
                drawableMutate.setAlpha(num.intValue());
            }
            int i = C1753180vc9.LIZ;
            C1753180vc9.LIZJ((LinearLayout) aUListenerS7S0102000_34.l0, (int) ((num.intValue() / 255.0f) * aUListenerS7S0102000_34.i1), (int) ((num.intValue() / 255.0f) * aUListenerS7S0102000_34.i2));
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS7S0102000_34 aUListenerS7S0102000_34, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        int i = (int) (aUListenerS7S0102000_34.i1 + ((aUListenerS7S0102000_34.i2 - r2) * fFloatValue));
        SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView = ((InputPanelUI) aUListenerS7S0102000_34.l0).inputPanelView;
        if (softInputResizeFuncLayoutView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputPanelView");
            softInputResizeFuncLayoutView = null;
        }
        IMViewExtKt.LIZIZ(softInputResizeFuncLayoutView, i);
        View view = ((InputPanelUI) aUListenerS7S0102000_34.l0).panelPopSqueezeView;
        if (view != null) {
            IMViewExtKt.setBottomMargin(view, i);
        }
        ((InputPanelUI) aUListenerS7S0102000_34.l0).getListApi().scrollToBottom("panel_anim", true, null, -1);
    }

    public static final void onAnimationUpdate$2(AUListenerS7S0102000_34 aUListenerS7S0102000_34, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        IMViewExtKt.setBottomMargin(((BottomPanleAnimatorManager) aUListenerS7S0102000_34.l0).LIZJ, iIntValue);
        IMModuleTag iMModuleTag = IMModuleTag.SWITCH_PANEL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handlePanelSwitchAnimator animatedValue ");
        sb.append(iIntValue);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        InterfaceC1734620v8D interfaceC1734620v8D = ((BottomPanleAnimatorManager) aUListenerS7S0102000_34.l0).LJIILLIIL;
        if (interfaceC1734620v8D != null) {
            interfaceC1734620v8D.LIZ(iIntValue, aUListenerS7S0102000_34.i1);
        }
        if (aUListenerS7S0102000_34.i2 != -1) {
            if (Intrinsics.areEqual(((BottomPanleAnimatorManager) aUListenerS7S0102000_34.l0).LJIIZILJ, Boolean.TRUE)) {
                InterfaceC1734670v8I interfaceC1734670v8I = ((BottomPanleAnimatorManager) aUListenerS7S0102000_34.l0).LIZ;
                if (interfaceC1734670v8I != null) {
                    interfaceC1734670v8I.LIZIZ(iIntValue, true);
                    return;
                }
                return;
            }
            InterfaceC1734670v8I interfaceC1734670v8I2 = ((BottomPanleAnimatorManager) aUListenerS7S0102000_34.l0).LIZ;
            if (interfaceC1734670v8I2 == null) {
                return;
            }
            interfaceC1734670v8I2.LIZIZ(-1, false);
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS7S0102000_34 aUListenerS7S0102000_34, ValueAnimator it) {
        Float f;
        float fCoerceAtLeast;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            HadesEmojiWindowManager hadesEmojiWindowManager = (HadesEmojiWindowManager) aUListenerS7S0102000_34.l0;
            int i = aUListenerS7S0102000_34.i1;
            int i2 = aUListenerS7S0102000_34.i2;
            float fFloatValue = f.floatValue();
            View view = hadesEmojiWindowManager.LJI;
            if (view != null) {
                if (hadesEmojiWindowManager.LIZ()) {
                    fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(0.5f - (1 - fFloatValue), 0.0f);
                } else {
                    fCoerceAtLeast = fFloatValue;
                }
                view.setAlpha(fCoerceAtLeast);
                if (hadesEmojiWindowManager.LIZ()) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = i + ((int) ((i2 * fFloatValue) + 0.5f));
                    }
                } else {
                    ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                    if (layoutParams2 != null) {
                        layoutParams2.height = hadesEmojiWindowManager.LJIIJJI + ((int) (((hadesEmojiWindowManager.LJIIL - r1) * fFloatValue) + 0.5f));
                    }
                }
                view.requestLayout();
                View view2 = hadesEmojiWindowManager.LJII;
                if (view2 != null) {
                    view2.setAlpha(1 - fFloatValue);
                }
            }
        }
    }

    public static final void onAnimationUpdate$4(AUListenerS7S0102000_34 aUListenerS7S0102000_34, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            HadesEmojiWindowManager hadesEmojiWindowManager = (HadesEmojiWindowManager) aUListenerS7S0102000_34.l0;
            int i = aUListenerS7S0102000_34.i1;
            int i2 = aUListenerS7S0102000_34.i2;
            float fFloatValue = f.floatValue();
            View view = hadesEmojiWindowManager.LJI;
            if (view != null) {
                view.setAlpha(fFloatValue);
                if (hadesEmojiWindowManager.LIZ()) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = i + ((int) ((i2 * fFloatValue) + 0.5f));
                    }
                } else {
                    ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                    if (layoutParams2 != null) {
                        layoutParams2.height = hadesEmojiWindowManager.LJIIJJI + ((int) (((hadesEmojiWindowManager.LJIIL - r1) * fFloatValue) + 0.5f));
                    }
                }
                view.requestLayout();
            }
            if (hadesEmojiWindowManager.LIZ()) {
                View view2 = hadesEmojiWindowManager.LJII;
                if (view2 != null) {
                    view2.setAlpha(RangesKt___RangesKt.coerceAtLeast(0.5f - fFloatValue, 0.0f));
                    return;
                }
                return;
            }
            View view3 = hadesEmojiWindowManager.LJII;
            if (view3 == null) {
                return;
            }
            view3.setAlpha(1 - fFloatValue);
        }
    }

    public AUListenerS7S0102000_34(int i, int i2, Object obj, int i3) {
        this.$t = i3;
        this.i1 = i;
        this.i2 = i2;
        this.l0 = obj;
    }
}
