package Y;

import X.C1457110nuc;
import X.C1458820nxN;
import android.animation.ValueAnimator;
import android.view.View;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewSize;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.impl.common.FullExpandedView;
import com.bytedance.android.live.effect.sticker.ui.aigc.AigcTaskPanel;
import com.bytedance.android.livesdk.announcement.AnnouncementSettingDialog2;
import com.bytedance.android.livesdk.floatwindow.IViewStateListener;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindow;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class AUListenerS214S0100000_30 implements ValueAnimator.AnimatorUpdateListener {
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
        }
    }

    public AUListenerS214S0100000_30(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public AUListenerS214S0100000_30(LiveFloatWindow liveFloatWindow, int i) {
        this.$t = i;
        if (11 - i != 0) {
            this.l0 = liveFloatWindow;
        } else {
            this.l0 = liveFloatWindow;
        }
    }

    public static final void onAnimationUpdate$11(AUListenerS214S0100000_30 aUListenerS214S0100000_30, ValueAnimator valueAnimator) {
        LiveFloatWindow liveFloatWindow = (LiveFloatWindow) aUListenerS214S0100000_30.l0;
        liveFloatWindow.getClass();
        liveFloatWindow.LIZ.updateX(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }

    public static final void onAnimationUpdate$9(AUListenerS214S0100000_30 aUListenerS214S0100000_30, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AigcTaskPanel aigcTaskPanel = (AigcTaskPanel) aUListenerS214S0100000_30.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        aigcTaskPanel.setProgressPercent(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$0(AUListenerS214S0100000_30 aUListenerS214S0100000_30, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View viewLIZ = ((C1458820nxN) aUListenerS214S0100000_30.l0).LIZ();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        viewLIZ.setAlpha(((Float) animatedValue).floatValue());
        C1457110nuc c1457110nuc = ((C1458820nxN) aUListenerS214S0100000_30.l0).e.g;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        c1457110nuc.setAlpha(((Float) animatedValue2).floatValue());
    }

    public static final void onAnimationUpdate$10(AUListenerS214S0100000_30 aUListenerS214S0100000_30, ValueAnimator animator2) {
        Intrinsics.checkNotNullParameter(animator2, "animator2");
        View view_$_findCachedViewById = ((AnnouncementSettingDialog2) aUListenerS214S0100000_30.l0)._$_findCachedViewById(R.id.qcn);
        if (view_$_findCachedViewById != null) {
            Object animatedValue = animator2.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view_$_findCachedViewById.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$12(AUListenerS214S0100000_30 aUListenerS214S0100000_30, ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue("x")).intValue();
        int iIntValue2 = ((Integer) valueAnimator.getAnimatedValue("y")).intValue();
        ((LiveFloatWindow) aUListenerS214S0100000_30.l0).LIZ.updatePos(iIntValue, iIntValue2);
        IViewStateListener iViewStateListener = ((LiveFloatWindow) aUListenerS214S0100000_30.l0).LIZIZ.LJIL;
        if (iViewStateListener != null) {
            iViewStateListener.onPosUpdate(iIntValue, iIntValue2);
        }
    }

    public static final void onAnimationUpdate$13(AUListenerS214S0100000_30 aUListenerS214S0100000_30, ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue("x")).intValue();
        int iIntValue2 = ((Integer) valueAnimator.getAnimatedValue("y")).intValue();
        ((LiveFloatWindow) aUListenerS214S0100000_30.l0).LIZ.updatePos(iIntValue, iIntValue2);
        IViewStateListener iViewStateListener = ((LiveFloatWindow) aUListenerS214S0100000_30.l0).LIZIZ.LJIL;
        if (iViewStateListener != null) {
            iViewStateListener.onPosUpdate(iIntValue, iIntValue2);
        }
    }

    public static final void onAnimationUpdate$14(AUListenerS214S0100000_30 aUListenerS214S0100000_30, ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        ((LiveFloatWindow) aUListenerS214S0100000_30.l0).LIZ.updateX(iIntValue);
        LiveFloatWindow liveFloatWindow = (LiveFloatWindow) aUListenerS214S0100000_30.l0;
        IViewStateListener iViewStateListener = liveFloatWindow.LIZIZ.LJIL;
        if (iViewStateListener != null) {
            iViewStateListener.onPosUpdate(iIntValue, liveFloatWindow.LIZ.getY());
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS214S0100000_30 aUListenerS214S0100000_30, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1458820nxN c1458820nxN = (C1458820nxN) aUListenerS214S0100000_30.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        c1458820nxN.LJII(new ViewSize((int) ((Float) animatedValue).floatValue(), ViewSize.LJII.LIZIZ, false, false));
    }

    public static final void onAnimationUpdate$3(AUListenerS214S0100000_30 aUListenerS214S0100000_30, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View viewLJIIZILJ = ((FullExpandedView) aUListenerS214S0100000_30.l0).LJIIZILJ();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        viewLJIIZILJ.setAlpha(1 - (((Float) animatedValue).floatValue() / 100));
    }

    public static final void onAnimationUpdate$4(AUListenerS214S0100000_30 aUListenerS214S0100000_30, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View viewLIZ = ((FullExpandedView) aUListenerS214S0100000_30.l0).LIZ();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        viewLIZ.setAlpha(1 - (((Float) animatedValue).floatValue() / 100));
    }

    public static final void onAnimationUpdate$6(AUListenerS214S0100000_30 aUListenerS214S0100000_30, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View viewLIZ = ((C1458820nxN) aUListenerS214S0100000_30.l0).LIZ();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        viewLIZ.setAlpha(((Float) animatedValue).floatValue());
        C1457110nuc c1457110nuc = ((C1458820nxN) aUListenerS214S0100000_30.l0).e.g;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        c1457110nuc.setAlpha(((Float) animatedValue2).floatValue());
    }

    public static final void onAnimationUpdate$7(AUListenerS214S0100000_30 aUListenerS214S0100000_30, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View viewLIZ = ((FullExpandedView) aUListenerS214S0100000_30.l0).LIZ();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        viewLIZ.setAlpha(1 - (((Float) animatedValue).floatValue() / 100));
    }

    public static final void onAnimationUpdate$8(AUListenerS214S0100000_30 aUListenerS214S0100000_30, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1458820nxN c1458820nxN = (C1458820nxN) aUListenerS214S0100000_30.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        c1458820nxN.LJII(new ViewSize((int) ((Float) animatedValue).floatValue(), ViewSize.LJII.LIZIZ, false, false));
    }

    public static final void onAnimationUpdate$1(AUListenerS214S0100000_30 aUListenerS214S0100000_30, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View viewLJIIZILJ = ((FullExpandedView) aUListenerS214S0100000_30.l0).LJIIZILJ();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        viewLJIIZILJ.setAlpha(1.0f - ((Float) animatedValue).floatValue());
        View viewLIZIZ = ((FullExpandedView) aUListenerS214S0100000_30.l0).LIZIZ();
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        viewLIZIZ.setAlpha(((Float) animatedValue2).floatValue());
        View viewLIZ = ((FullExpandedView) aUListenerS214S0100000_30.l0).LIZ();
        Object animatedValue3 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
        viewLIZ.setAlpha(((Float) animatedValue3).floatValue());
    }

    public static final void onAnimationUpdate$5(AUListenerS214S0100000_30 aUListenerS214S0100000_30, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View viewLJIIZILJ = ((FullExpandedView) aUListenerS214S0100000_30.l0).LJIIZILJ();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        viewLJIIZILJ.setAlpha(1.0f - ((Float) animatedValue).floatValue());
        View viewLIZIZ = ((FullExpandedView) aUListenerS214S0100000_30.l0).LIZIZ();
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        viewLIZIZ.setAlpha(((Float) animatedValue2).floatValue());
        View viewLIZ = ((FullExpandedView) aUListenerS214S0100000_30.l0).LIZ();
        Object animatedValue3 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
        viewLIZ.setAlpha(((Float) animatedValue3).floatValue());
    }
}
