package X;

import android.content.Context;
import android.view.ViewGroup;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.common.keyboard.BaseKeyboardStrategy;
import com.bytedance.android.live.common.keyboard.KeyBoardResult;
import com.bytedance.android.live.common.keyboard.KeyboardStrategyForStrangeFlyme;
import com.bytedance.android.live.common.keyboard.KeyboardStrategyV3;
import com.bytedance.android.livesdk.config.LIVE_KEYBOARD_STRATEGY;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSetting;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07R1, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07R1 implements InterfaceC1733006jl, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1733006jl
    public final String LJFF() {
        return LiveCoinConfigUtils.INSTANCE.getCurrency();
    }

    @Override // X.InterfaceC1733006jl
    public final boolean LIZ() {
        Boolean value = C07R3.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    @Override // X.InterfaceC1733006jl
    public final void LIZLLL(LottieAnimationView ivLandscapeBlock) {
        Intrinsics.checkNotNullParameter(ivLandscapeBlock, "ivLandscapeBlock");
        C05X8.LIZIZ(ivLandscapeBlock);
    }

    @Override // X.InterfaceC1733006jl
    public final void LIZIZ(boolean z) {
        if (z) {
            InterfaceC1584170rDY.LIZLLL.setDefaultValue(BarrageSetting.getDefaultVSLiveSetting());
        } else {
            InterfaceC1584170rDY.LIZLLL.setDefaultValue(new BarrageSetting());
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.1HU6] */
    @Override // X.InterfaceC1733006jl
    public final C1HU6 LIZJ(ViewGroup viewGroup) {
        final BaseKeyboardStrategy keyboardStrategyForStrangeFlyme;
        Integer value = LIVE_KEYBOARD_STRATEGY.INSTANCE.getValue();
        if (value == null) {
            return null;
        }
        if (value.intValue() == 1) {
            keyboardStrategyForStrangeFlyme = new KeyboardStrategyV3(false);
        } else {
            if (value.intValue() != 2) {
                return null;
            }
            if (viewGroup != null) {
                viewGroup.setWillNotDraw(false);
            }
            keyboardStrategyForStrangeFlyme = new KeyboardStrategyForStrangeFlyme();
        }
        return new InterfaceC1900607Pt() { // from class: X.1HU6
            @Override // X.InterfaceC1900607Pt
            public final C1900507Ps onBeforeMeasure(Context context, int i) {
                Intrinsics.checkNotNullParameter(context, "context");
                KeyBoardResult keyBoardResultOnBeforeMeasure = keyboardStrategyForStrangeFlyme.onBeforeMeasure(context, i);
                if (keyBoardResultOnBeforeMeasure == null) {
                    return null;
                }
                return new C1900507Ps(keyBoardResultOnBeforeMeasure.getKeyboardVisible(), keyBoardResultOnBeforeMeasure.getKeyboardHeight());
            }

            @Override // X.InterfaceC1900607Pt
            public final C1900507Ps afterDraw(Context context, ViewGroup root) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(root, "root");
                KeyBoardResult keyBoardResultAfterDraw = keyboardStrategyForStrangeFlyme.afterDraw(context, root);
                if (keyBoardResultAfterDraw == null) {
                    return null;
                }
                return new C1900507Ps(keyBoardResultAfterDraw.getKeyboardVisible(), keyBoardResultAfterDraw.getKeyboardHeight());
            }

            @Override // X.InterfaceC1900607Pt
            public final C1900507Ps afterLayout(Context context, ViewGroup root, int i, int i2, int i3, int i4) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(root, "root");
                KeyBoardResult keyBoardResultAfterLayout = keyboardStrategyForStrangeFlyme.afterLayout(context, root, i, i2, i3, i4);
                if (keyBoardResultAfterLayout == null) {
                    return null;
                }
                return new C1900507Ps(keyBoardResultAfterLayout.getKeyboardVisible(), keyBoardResultAfterLayout.getKeyboardHeight());
            }
        };
    }
}
