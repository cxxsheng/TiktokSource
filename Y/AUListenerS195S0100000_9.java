package Y;

import X.C0GO5;
import X.C1358330lLI;
import X.C2274291DtI;
import X.C418830GNq;
import X.InterfaceC421280GXb;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingScene;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIScene;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationLoadingUIComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent;
import com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent;
import com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniLivePhotoBottomLoadingPanelScene;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS24S0001000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class AUListenerS195S0100000_9 implements ValueAnimator.AnimatorUpdateListener {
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
        }
    }

    public AUListenerS195S0100000_9(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$0(AUListenerS195S0100000_9 aUListenerS195S0100000_9, ValueAnimator it) {
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            ((UnifyAIGCEditLoadingScene) aUListenerS195S0100000_9.l0).T1(num.intValue());
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS195S0100000_9 aUListenerS195S0100000_9, ValueAnimator it) {
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            ((UnifyAIGCEditLoadingScene) aUListenerS195S0100000_9.l0).T1(num.intValue());
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS195S0100000_9 aUListenerS195S0100000_9, ValueAnimator it) {
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            ((UnifyAIGCEditLoadingScene) aUListenerS195S0100000_9.l0).T1(num.intValue());
        }
    }

    public static final void onAnimationUpdate$8(AUListenerS195S0100000_9 aUListenerS195S0100000_9, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((InfiniAILivePhotoComponent) aUListenerS195S0100000_9.l0).O0(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$10(AUListenerS195S0100000_9 aUListenerS195S0100000_9, ValueAnimator it) {
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            int iIntValue = num.intValue();
            C418830GNq c418830GNq = (C418830GNq) aUListenerS195S0100000_9.l0;
            c418830GNq.getClass();
            c418830GNq.postState(new ALambdaS24S0001000_9(iIntValue, 20));
        }
    }

    public static final void onAnimationUpdate$11(AUListenerS195S0100000_9 aUListenerS195S0100000_9, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        Iterator<InterfaceC421280GXb<?>> it = ((C1358330lLI) aUListenerS195S0100000_9.l0).LIZ.iterator();
        while (it.hasNext()) {
            it.next().update(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS195S0100000_9 aUListenerS195S0100000_9, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = ((AIGCUgcFusionToolsUIScene) aUListenerS195S0100000_9.l0).D;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolsFormatIv");
            view = null;
        }
        view.setRotation(fFloatValue);
    }

    public static final void onAnimationUpdate$4(AUListenerS195S0100000_9 aUListenerS195S0100000_9, ValueAnimator it) {
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            int iIntValue = num.intValue();
            InfiniAICreationLoadingUIComponent infiniAICreationLoadingUIComponent = (InfiniAICreationLoadingUIComponent) aUListenerS195S0100000_9.l0;
            infiniAICreationLoadingUIComponent.getClass();
            infiniAICreationLoadingUIComponent.setState(new ALambdaS24S0001000_9(iIntValue, 12));
        }
    }

    public static final void onAnimationUpdate$5(AUListenerS195S0100000_9 aUListenerS195S0100000_9, ValueAnimator it) {
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            int iIntValue = num.intValue();
            InfiniAICreationLoadingUIComponent infiniAICreationLoadingUIComponent = (InfiniAICreationLoadingUIComponent) aUListenerS195S0100000_9.l0;
            infiniAICreationLoadingUIComponent.getClass();
            infiniAICreationLoadingUIComponent.setState(new ALambdaS24S0001000_9(iIntValue, 12));
        }
    }

    public static final void onAnimationUpdate$6(AUListenerS195S0100000_9 aUListenerS195S0100000_9, ValueAnimator it) {
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            int iIntValue = num.intValue();
            UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent = (UnifyAIGCEditLoadingUIComponent) aUListenerS195S0100000_9.l0;
            unifyAIGCEditLoadingUIComponent.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[setProgress] progress: ");
            sb.append(iIntValue);
            unifyAIGCEditLoadingUIComponent.N0(StringBuilderCache.release(sb));
            unifyAIGCEditLoadingUIComponent.postState(new ALambdaS24S0001000_9(iIntValue, 14));
        }
    }

    public static final void onAnimationUpdate$9(AUListenerS195S0100000_9 aUListenerS195S0100000_9, ValueAnimator it) {
        Number numberValueOf;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        View view = null;
        if (!(animatedValue instanceof Integer) || (numberValueOf = (Number) animatedValue) == null) {
            numberValueOf = Float.valueOf(0.0f);
        }
        View view2 = ((InfiniLivePhotoBottomLoadingPanelScene) aUListenerS195S0100000_9.l0).e;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingIcon");
        } else {
            view = view2;
        }
        view.setRotation(numberValueOf.floatValue());
    }

    public static final void onAnimationUpdate$7(AUListenerS195S0100000_9 aUListenerS195S0100000_9, ValueAnimator it) {
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            int iIntValue = num.intValue();
            Activity activityLJ = C2274291DtI.LJ((UnifyAIGCEditLoadingUIComponent) aUListenerS195S0100000_9.l0);
            boolean z = ((UnifyAIGCEditLoadingUIComponent) aUListenerS195S0100000_9.l0).getState().LJIIL;
            ((UnifyAIGCEditLoadingUIComponent) aUListenerS195S0100000_9.l0).getState();
            ((UnifyAIGCEditLoadingUIComponent) aUListenerS195S0100000_9.l0).T0(C0GO5.LIZLLL(activityLJ, C0GO5.LIZJ(iIntValue), z));
        }
    }
}
