package Y;

import X.C1752906my;
import X.C652890PcS;
import X.C652900PcT;
import X.C652910PcU;
import X.C661350Pq6;
import X.C665240PwN;
import X.C665280PwR;
import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.ktv.common.midi.KtvComponentProgressView;
import com.bytedance.android.live.ktv.common.midi.v2.KtvMidiViewV2;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.KtvSeatAnimationView;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView.ProgressImageView;
import com.bytedance.android.livesdk.ktvimpl.base.lyrics.gl.MvLyricGLView;
import com.bytedance.android.livesdk.ktvimpl.base.view.KtvAnchorLyricsDisplayView;
import com.bytedance.bdturing.livedetect.view.LiveDetectMaskView;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.PreviewBoxView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class AUListenerS200S0100000_15 implements ValueAnimator.AnimatorUpdateListener {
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
        }
    }

    public AUListenerS200S0100000_15(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$0(AUListenerS200S0100000_15 aUListenerS200S0100000_15, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            KtvComponentProgressView ktvComponentProgressView = (KtvComponentProgressView) aUListenerS200S0100000_15.l0;
            ktvComponentProgressView.a = f.floatValue();
            ktvComponentProgressView.invalidate();
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS200S0100000_15 aUListenerS200S0100000_15, ValueAnimator va) {
        Float f;
        Intrinsics.checkNotNullParameter(va, "va");
        Object animatedValue = va.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            KtvComponentProgressView ktvComponentProgressView = (KtvComponentProgressView) aUListenerS200S0100000_15.l0;
            ktvComponentProgressView.a = f.floatValue();
            ktvComponentProgressView.invalidate();
        }
    }

    public static final void onAnimationUpdate$10(AUListenerS200S0100000_15 aUListenerS200S0100000_15, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((C665280PwR) aUListenerS200S0100000_15.l0).LIZIZ.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$11(AUListenerS200S0100000_15 aUListenerS200S0100000_15, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        MvLyricGLView mvLyricGLView = (MvLyricGLView) aUListenerS200S0100000_15.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        mvLyricGLView.otherLineAlpha = ((Integer) animatedValue).intValue();
    }

    public static final void onAnimationUpdate$12(AUListenerS200S0100000_15 aUListenerS200S0100000_15, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Paint paint = ((C652910PcU) aUListenerS200S0100000_15.l0).o.LJIIIIZZ;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        paint.setAlpha(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$18(AUListenerS200S0100000_15 aUListenerS200S0100000_15, ValueAnimator valueAnimator) {
        ((PreviewBoxView) aUListenerS200S0100000_15.l0).setMaskAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        ((PreviewBoxView) aUListenerS200S0100000_15.l0).getClass();
    }

    public static final void onAnimationUpdate$3(AUListenerS200S0100000_15 aUListenerS200S0100000_15, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            KtvSeatAnimationView ktvSeatAnimationView = (KtvSeatAnimationView) aUListenerS200S0100000_15.l0;
            ktvSeatAnimationView.c = f.floatValue();
            ktvSeatAnimationView.invalidate();
        }
    }

    public static final void onAnimationUpdate$4(AUListenerS200S0100000_15 aUListenerS200S0100000_15, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            KtvSeatAnimationView ktvSeatAnimationView = (KtvSeatAnimationView) aUListenerS200S0100000_15.l0;
            ktvSeatAnimationView.d = f.floatValue();
            ktvSeatAnimationView.invalidate();
        }
    }

    public static final void onAnimationUpdate$5(AUListenerS200S0100000_15 aUListenerS200S0100000_15, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            ((KtvSeatAnimationView) aUListenerS200S0100000_15.l0).setAlpha(f.floatValue());
        }
    }

    public static final void onAnimationUpdate$9(AUListenerS200S0100000_15 aUListenerS200S0100000_15, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((C665280PwR) aUListenerS200S0100000_15.l0).LIZIZ.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$13(AUListenerS200S0100000_15 aUListenerS200S0100000_15, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Paint paint = ((C652900PcT) aUListenerS200S0100000_15.l0).getConfig().LJIIIIZZ;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        paint.setAlpha(((Integer) animatedValue).intValue());
        ((C652900PcT) aUListenerS200S0100000_15.l0).invalidate();
    }

    public static final void onAnimationUpdate$14(AUListenerS200S0100000_15 aUListenerS200S0100000_15, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Paint paint = ((C652890PcS) aUListenerS200S0100000_15.l0).getConfig().LJIIIIZZ;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        paint.setAlpha(((Integer) animatedValue).intValue());
        C652890PcS c652890PcS = (C652890PcS) aUListenerS200S0100000_15.l0;
        if (!c652890PcS.s) {
            c652890PcS.invalidate();
        }
    }

    public static final void onAnimationUpdate$16(AUListenerS200S0100000_15 aUListenerS200S0100000_15, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((C661350Pq6) aUListenerS200S0100000_15.l0).LJJIZ.LJ = fFloatValue;
        ((C661350Pq6) aUListenerS200S0100000_15.l0).LJJIL.LJ = fFloatValue;
        ((C661350Pq6) aUListenerS200S0100000_15.l0).LJJJ.LJ = fFloatValue;
        ((C661350Pq6) aUListenerS200S0100000_15.l0).LJJJI.LJ = fFloatValue;
    }

    public static final void onAnimationUpdate$17(AUListenerS200S0100000_15 aUListenerS200S0100000_15, ValueAnimator valueAnimator) {
        Rect rect;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        LiveDetectMaskView liveDetectMaskView = (LiveDetectMaskView) aUListenerS200S0100000_15.l0;
        Matrix matrix = liveDetectMaskView.q;
        if (matrix != null && (rect = liveDetectMaskView.d) != null) {
            matrix.setRotate(((animatedFraction * 360.0f) + 90.0f) % 360.0f, rect.centerX(), ((LiveDetectMaskView) aUListenerS200S0100000_15.l0).d.centerY());
        }
        ((LiveDetectMaskView) aUListenerS200S0100000_15.l0).postInvalidate();
    }

    public static final void onAnimationUpdate$19(AUListenerS200S0100000_15 aUListenerS200S0100000_15, ValueAnimator it) {
        PointF pointF;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof PointF) && (pointF = (PointF) animatedValue) != null) {
            View view = (View) aUListenerS200S0100000_15.l0;
            view.setX(pointF.x);
            view.setY(pointF.y);
            view.setRotation(it.getCurrentPlayTime() % 360);
        }
    }

    public static final void onAnimationUpdate$6(AUListenerS200S0100000_15 aUListenerS200S0100000_15, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ProgressImageView progressImageView = (ProgressImageView) aUListenerS200S0100000_15.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        progressImageView.a = ((Float) animatedValue).floatValue();
        ((ProgressImageView) aUListenerS200S0100000_15.l0).invalidate();
    }

    public static final void onAnimationUpdate$7(AUListenerS200S0100000_15 aUListenerS200S0100000_15, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        C665240PwN c665240PwN = (C665240PwN) aUListenerS200S0100000_15.l0;
        c665240PwN.LIZLLL.setAlpha((1 - fFloatValue) * c665240PwN.LJIILJJIL);
        ((C665240PwN) aUListenerS200S0100000_15.l0).LJ.setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$8(AUListenerS200S0100000_15 aUListenerS200S0100000_15, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        C665240PwN c665240PwN = (C665240PwN) aUListenerS200S0100000_15.l0;
        c665240PwN.LIZLLL.setAlpha((1 - fFloatValue) * c665240PwN.LJIILJJIL);
        ((C665240PwN) aUListenerS200S0100000_15.l0).LJ.setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$15(AUListenerS200S0100000_15 aUListenerS200S0100000_15, ValueAnimator it) {
        float fFloatValue;
        Intrinsics.checkNotNullParameter(it, "it");
        KtvAnchorLyricsDisplayView ktvAnchorLyricsDisplayView = (KtvAnchorLyricsDisplayView) aUListenerS200S0100000_15.l0;
        if (it.getAnimatedValue() instanceof Float) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            fFloatValue = ((Float) animatedValue).floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        ktvAnchorLyricsDisplayView.A = fFloatValue;
        KtvAnchorLyricsDisplayView ktvAnchorLyricsDisplayView2 = (KtvAnchorLyricsDisplayView) aUListenerS200S0100000_15.l0;
        ktvAnchorLyricsDisplayView2.f.setTextSize(C1752906my.LIZ(ktvAnchorLyricsDisplayView2.getContext(), ((KtvAnchorLyricsDisplayView) aUListenerS200S0100000_15.l0).getConfig().LIZ * ((KtvAnchorLyricsDisplayView) aUListenerS200S0100000_15.l0).A));
        KtvAnchorLyricsDisplayView ktvAnchorLyricsDisplayView3 = (KtvAnchorLyricsDisplayView) aUListenerS200S0100000_15.l0;
        ktvAnchorLyricsDisplayView3.g.setTextSize(C1752906my.LIZ(ktvAnchorLyricsDisplayView3.getContext(), ((KtvAnchorLyricsDisplayView) aUListenerS200S0100000_15.l0).getConfig().LIZ * ((KtvAnchorLyricsDisplayView) aUListenerS200S0100000_15.l0).A));
        ((KtvAnchorLyricsDisplayView) aUListenerS200S0100000_15.l0).invalidate();
    }

    public static final void onAnimationUpdate$2(AUListenerS200S0100000_15 aUListenerS200S0100000_15, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ImageView imageView = ((KtvMidiViewV2) aUListenerS200S0100000_15.l0).f5820m;
        if (imageView != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            imageView.setY(((Float) animatedValue).floatValue());
        }
        ImageView imageView2 = ((KtvMidiViewV2) aUListenerS200S0100000_15.l0).l;
        if (imageView2 != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = ((Float) animatedValue2).floatValue();
            Intrinsics.checkNotNull(((KtvMidiViewV2) aUListenerS200S0100000_15.l0).f5820m);
            float height = fFloatValue + (r0.getHeight() / 2);
            Intrinsics.checkNotNull(((KtvMidiViewV2) aUListenerS200S0100000_15.l0).l);
            imageView2.setY(height - (r0.getHeight() / 2));
        }
        ConstraintLayout constraintLayout = ((KtvMidiViewV2) aUListenerS200S0100000_15.l0).C;
        if (constraintLayout != null) {
            Object animatedValue3 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue2 = ((Float) animatedValue3).floatValue();
            Intrinsics.checkNotNull(((KtvMidiViewV2) aUListenerS200S0100000_15.l0).C);
            constraintLayout.setY(fFloatValue2 - r0.getHeight());
        }
    }
}
