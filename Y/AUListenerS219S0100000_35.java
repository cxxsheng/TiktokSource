package Y;

import X.C1782390wNG;
import X.C1782420wNJ;
import X.C1792810we4;
import X.InterfaceC1792830we6;
import android.animation.ValueAnimator;
import android.view.View;
import com.bytedance.alligator.tools.now.camera.notes.NotesMomentAudioComponent;
import com.bytedance.alligator.tools.now.camera.notes.NotesMomentTextComponent;
import com.bytedance.alligator.tools.now.camera.publish.NowCameraPublishView;
import com.bytedance.alligator.tools.now.camera.ui.NotesMomentAudioBubble;
import com.bytedance.alligator.tools.now.camera.ui.NotesMomentBubble;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.ss.android.ugc.aweme.ad.button.AdTextProgressDualButton;
import com.ss.android.ugc.aweme.ad.button.FeedAdDualButtonView;
import com.ss.android.ugc.closefriends.camera.ui.ShootBottomActionLayout;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class AUListenerS219S0100000_35 implements ValueAnimator.AnimatorUpdateListener {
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
        }
    }

    public AUListenerS219S0100000_35(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$5(AUListenerS219S0100000_35 aUListenerS219S0100000_35, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AdTextProgressDualButton mDualButtonRightView = ((FeedAdDualButtonView) aUListenerS219S0100000_35.l0).getMDualButtonRightView();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        mDualButtonRightView.setBgColor(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$0(AUListenerS219S0100000_35 aUListenerS219S0100000_35, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SmartCircleImageView smartCircleImageView = ((NotesMomentAudioComponent) aUListenerS219S0100000_35.l0).e;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        smartCircleImageView.setAlpha(((Float) animatedValue).floatValue());
        NotesMomentAudioBubble notesMomentAudioBubble = ((NotesMomentAudioComponent) aUListenerS219S0100000_35.l0).n;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        notesMomentAudioBubble.setAlpha(((Float) animatedValue2).floatValue());
    }

    public static final void onAnimationUpdate$2(AUListenerS219S0100000_35 aUListenerS219S0100000_35, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SmartCircleImageView smartCircleImageView = ((NotesMomentTextComponent) aUListenerS219S0100000_35.l0).g;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        smartCircleImageView.setAlpha(((Float) animatedValue).floatValue());
        NotesMomentBubble notesMomentBubble = ((NotesMomentTextComponent) aUListenerS219S0100000_35.l0).v;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        notesMomentBubble.setAlpha(((Float) animatedValue2).floatValue());
    }

    public static final void onAnimationUpdate$4(AUListenerS219S0100000_35 aUListenerS219S0100000_35, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View photoEditHintView = ((NowCameraPublishView) aUListenerS219S0100000_35.l0).getPhotoEditHintView();
        if (photoEditHintView != null) {
            photoEditHintView.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$6(AUListenerS219S0100000_35 aUListenerS219S0100000_35, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) ((ShootBottomActionLayout) aUListenerS219S0100000_35.l0).LJI.getValue();
        if (view != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$7(AUListenerS219S0100000_35 aUListenerS219S0100000_35, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1792810we4 c1792810we4 = (C1792810we4) aUListenerS219S0100000_35.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        c1792810we4.b = fFloatValue;
        InterfaceC1792830we6 interfaceC1792830we6 = c1792810we4.j;
        if (interfaceC1792830we6 != null) {
            interfaceC1792830we6.LJ(fFloatValue);
        }
        c1792810we4.invalidate();
    }

    public static final void onAnimationUpdate$8(AUListenerS219S0100000_35 aUListenerS219S0100000_35, ValueAnimator valueAnimator) {
        C1782390wNG c1782390wNG = (C1782390wNG) aUListenerS219S0100000_35.l0;
        int i = c1782390wNG.f;
        if (i >= 0 && i < ((ArrayList) c1782390wNG.i).size()) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            C1782390wNG c1782390wNG2 = (C1782390wNG) aUListenerS219S0100000_35.l0;
            ((C1782420wNJ) ((ArrayList) c1782390wNG2.i).get(c1782390wNG2.f)).LIZIZ = iIntValue;
        }
    }

    public static final void onAnimationUpdate$9(AUListenerS219S0100000_35 aUListenerS219S0100000_35, ValueAnimator valueAnimator) {
        C1782390wNG c1782390wNG = (C1782390wNG) aUListenerS219S0100000_35.l0;
        int i = c1782390wNG.e;
        if (i >= 0 && i < ((ArrayList) c1782390wNG.i).size()) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            C1782390wNG c1782390wNG2 = (C1782390wNG) aUListenerS219S0100000_35.l0;
            ((C1782420wNJ) ((ArrayList) c1782390wNG2.i).get(c1782390wNG2.e)).LIZIZ = iIntValue;
            ((C1782390wNG) aUListenerS219S0100000_35.l0).invalidate();
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS219S0100000_35 aUListenerS219S0100000_35, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SmartCircleImageView smartCircleImageView = ((NotesMomentAudioComponent) aUListenerS219S0100000_35.l0).e;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        smartCircleImageView.setScaleX(((Float) animatedValue).floatValue());
        SmartCircleImageView smartCircleImageView2 = ((NotesMomentAudioComponent) aUListenerS219S0100000_35.l0).e;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        smartCircleImageView2.setScaleY(((Float) animatedValue2).floatValue());
        Object animatedValue3 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
        ((NotesMomentAudioComponent) aUListenerS219S0100000_35.l0).n.setRotation(60 * (1 - ((Float) animatedValue3).floatValue()));
    }

    public static final void onAnimationUpdate$3(AUListenerS219S0100000_35 aUListenerS219S0100000_35, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SmartCircleImageView smartCircleImageView = ((NotesMomentTextComponent) aUListenerS219S0100000_35.l0).g;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        smartCircleImageView.setScaleX(((Float) animatedValue).floatValue());
        SmartCircleImageView smartCircleImageView2 = ((NotesMomentTextComponent) aUListenerS219S0100000_35.l0).g;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        smartCircleImageView2.setScaleY(((Float) animatedValue2).floatValue());
        Object animatedValue3 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
        ((NotesMomentTextComponent) aUListenerS219S0100000_35.l0).v.setRotation(60 * (1 - ((Float) animatedValue3).floatValue()));
    }
}
