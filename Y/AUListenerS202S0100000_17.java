package Y;

import X.C0SB6;
import X.C0SCL;
import X.C0SSA;
import X.C0STV;
import X.C0SUB;
import X.C719410S3s;
import X.C719420S3t;
import X.C719480S3z;
import X.C726000STb;
import X.C726200STv;
import X.C727180SXp;
import X.C742870SyI;
import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.generalpost.loading.GeneralPostLoadingScene;
import com.ss.android.ugc.aweme.shortvideo.subtitle.EditSubtitleScene;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.InfiniSubtitleScene;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance.InfiniSubtitleSceneV2;
import com.ss.android.ugc.gamora.editor.image.ImageEditingRootScene;
import com.ss.android.ugc.gamora.editor.sticker.lyric.LyricView;
import com.ss.ugc.android.editor.base.view.ChangeSpeedView;
import com.ss.ugc.android.editor.base.view.CircleSeekBar;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup;
import com.ss.ugc.android.editor.track.widget.HorizontallyState;
import com.ss.ugc.android.editor.track.widget.ItemTrackLayout;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class AUListenerS202S0100000_17 implements ValueAnimator.AnimatorUpdateListener {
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

    public AUListenerS202S0100000_17(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$17(AUListenerS202S0100000_17 aUListenerS202S0100000_17, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((CircleSeekBar) aUListenerS202S0100000_17.l0).invalidate();
    }

    public static final void onAnimationUpdate$18(AUListenerS202S0100000_17 aUListenerS202S0100000_17, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((TrackGroup) aUListenerS202S0100000_17.l0).invalidate();
    }

    public static final void onAnimationUpdate$0(AUListenerS202S0100000_17 aUListenerS202S0100000_17, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        C719410S3s c719410S3s = (C719410S3s) aUListenerS202S0100000_17.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        c719410S3s.LJI = ((Float) animatedValue).floatValue();
    }

    public static final void onAnimationUpdate$1(AUListenerS202S0100000_17 aUListenerS202S0100000_17, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        C719420S3t c719420S3t = (C719420S3t) aUListenerS202S0100000_17.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        c719420S3t.LJI = ((Float) animatedValue).floatValue();
    }

    public static final void onAnimationUpdate$12(AUListenerS202S0100000_17 aUListenerS202S0100000_17, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getAnimatedFraction() > 0.9f) {
            LottieAnimationView lottieAnimationViewLLLILZ = ((ImageEditingRootScene) aUListenerS202S0100000_17.l0).LLLILZ();
            Intrinsics.checkNotNull(lottieAnimationViewLLLILZ);
            lottieAnimationViewLLLILZ.setAlpha(0.0f);
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS202S0100000_17 aUListenerS202S0100000_17, ValueAnimator it) {
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            ((GeneralPostLoadingScene) aUListenerS202S0100000_17.l0).T1(num.intValue());
        }
    }

    public static final void onAnimationUpdate$22(AUListenerS202S0100000_17 aUListenerS202S0100000_17, ValueAnimator valueAnimator) {
        ((C742870SyI) aUListenerS202S0100000_17.l0).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static final void onAnimationUpdate$23(AUListenerS202S0100000_17 aUListenerS202S0100000_17, ValueAnimator valueAnimator) {
        ((C727180SXp) aUListenerS202S0100000_17.l0).LIZ(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static final void onAnimationUpdate$3(AUListenerS202S0100000_17 aUListenerS202S0100000_17, ValueAnimator it) {
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            ((GeneralPostLoadingScene) aUListenerS202S0100000_17.l0).T1(num.intValue());
        }
    }

    public static final void onAnimationUpdate$6(AUListenerS202S0100000_17 aUListenerS202S0100000_17, ValueAnimator valueAnimator) {
        ((C0SB6) aUListenerS202S0100000_17.l0).LIZ.a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static final void onAnimationUpdate$7(AUListenerS202S0100000_17 aUListenerS202S0100000_17, ValueAnimator valueAnimator) {
        C719480S3z c719480S3z = (C719480S3z) aUListenerS202S0100000_17.l0;
        c719480S3z.getClass();
        c719480S3z.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
    }

    public static final void onAnimationUpdate$10(AUListenerS202S0100000_17 aUListenerS202S0100000_17, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        LinearLayout linearLayoutLLLIIL = ((InfiniSubtitleSceneV2) aUListenerS202S0100000_17.l0).LLLIIL();
        FragmentActivity fragmentActivity = ((InfiniSubtitleSceneV2) aUListenerS202S0100000_17.l0).r;
        if (fragmentActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity = null;
        }
        linearLayoutLLLIIL.setTranslationY(UIUtils.dip2Px(fragmentActivity, 40.0f) * animation.getAnimatedFraction());
        ((InfiniSubtitleSceneV2) aUListenerS202S0100000_17.l0).LLLIIL().setAlpha(1 - animation.getAnimatedFraction());
    }

    public static final void onAnimationUpdate$11(AUListenerS202S0100000_17 aUListenerS202S0100000_17, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        LinearLayout linearLayoutLLLIILIL = ((InfiniSubtitleScene) aUListenerS202S0100000_17.l0).LLLIILIL();
        FragmentActivity fragmentActivity = ((InfiniSubtitleScene) aUListenerS202S0100000_17.l0).r;
        if (fragmentActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity = null;
        }
        linearLayoutLLLIILIL.setTranslationY(UIUtils.dip2Px(fragmentActivity, 40.0f) * animation.getAnimatedFraction());
        ((InfiniSubtitleScene) aUListenerS202S0100000_17.l0).LLLIILIL().setAlpha(1 - animation.getAnimatedFraction());
    }

    public static final void onAnimationUpdate$13(AUListenerS202S0100000_17 aUListenerS202S0100000_17, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        ((C0SCL) aUListenerS202S0100000_17.l0).LIZ.setTranslationY(r1.LIZIZ * animatedFraction);
        ((C0SCL) aUListenerS202S0100000_17.l0).LIZ.setAlpha(1 - animatedFraction);
    }

    public static final void onAnimationUpdate$14(AUListenerS202S0100000_17 aUListenerS202S0100000_17, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        C0SCL c0scl = (C0SCL) aUListenerS202S0100000_17.l0;
        c0scl.LIZ.setTranslationY(c0scl.LIZIZ + ((-r0) * animatedFraction));
        ((C0SCL) aUListenerS202S0100000_17.l0).LIZ.setAlpha(animatedFraction);
    }

    public static final void onAnimationUpdate$15(AUListenerS202S0100000_17 aUListenerS202S0100000_17, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ImageView imageView = ((LyricView) aUListenerS202S0100000_17.l0).n;
        if (imageView != null) {
            Object animatedValue = animation.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            imageView.setX(((Float) animatedValue).floatValue());
        }
        ImageView imageView2 = ((LyricView) aUListenerS202S0100000_17.l0).n;
        if (imageView2 != null) {
            imageView2.requestLayout();
        }
    }

    public static final void onAnimationUpdate$16(AUListenerS202S0100000_17 aUListenerS202S0100000_17, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Paint paint = ((ChangeSpeedView) aUListenerS202S0100000_17.l0).d;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        paint.setAlpha((int) (((Float) animatedValue).floatValue() * 255));
        ((ChangeSpeedView) aUListenerS202S0100000_17.l0).invalidate();
    }

    public static final void onAnimationUpdate$5(AUListenerS202S0100000_17 aUListenerS202S0100000_17, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        LinearLayout linearLayoutLLLJIL = ((EditSubtitleScene) aUListenerS202S0100000_17.l0).LLLJIL();
        FragmentActivity fragmentActivity = ((EditSubtitleScene) aUListenerS202S0100000_17.l0).v;
        if (fragmentActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity = null;
        }
        linearLayoutLLLJIL.setTranslationY(UIUtils.dip2Px(fragmentActivity, 40.0f) * animation.getAnimatedFraction());
        ((EditSubtitleScene) aUListenerS202S0100000_17.l0).LLLJIL().setAlpha(1 - animation.getAnimatedFraction());
    }

    public static final void onAnimationUpdate$19(AUListenerS202S0100000_17 aUListenerS202S0100000_17, ValueAnimator it) {
        HorizontallyState horizontallyState;
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(it, "it");
        C0STV c0stv = (C0STV) aUListenerS202S0100000_17.l0;
        HorizontallyState horizontallyState2 = c0stv.LJJ;
        HorizontallyState horizontallyState3 = HorizontallyState.NULL;
        if (horizontallyState2 != horizontallyState3 && (horizontallyState = c0stv.LJIJ) != horizontallyState3) {
            HorizontallyState horizontallyState4 = HorizontallyState.LEFT;
            if (horizontallyState == horizontallyState4) {
                int i = C726000STb.LIZ;
                f = -C726000STb.LJFF;
                f2 = c0stv.LJJIJ;
            } else {
                int i2 = C726000STb.LIZ;
                f = C726000STb.LJFF;
                f2 = c0stv.LJJIJ;
            }
            float f3 = f * f2;
            if (horizontallyState2 == horizontallyState4) {
                c0stv.LJFF(c0stv.LJIJJLI.right + C0SUB.LIZIZ + f3, true);
            } else {
                c0stv.LJI((c0stv.LJIL.left - C0SUB.LIZIZ) + f3, true);
            }
            ((C0STV) aUListenerS202S0100000_17.l0).LIZ.invalidate();
        }
    }

    public static final void onAnimationUpdate$21(AUListenerS202S0100000_17 aUListenerS202S0100000_17, ValueAnimator it) {
        int i;
        float f;
        Intrinsics.checkNotNullParameter(it, "it");
        ItemTrackLayout itemTrackLayout = (ItemTrackLayout) aUListenerS202S0100000_17.l0;
        if (itemTrackLayout.R == HorizontallyState.NULL) {
            return;
        }
        int i2 = C726200STv.LIZ[itemTrackLayout.Q.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    float f2 = C726000STb.LJFF;
                    ItemTrackLayout itemTrackLayout2 = (ItemTrackLayout) aUListenerS202S0100000_17.l0;
                    i = (int) (f2 * itemTrackLayout2.x);
                    f = itemTrackLayout2.G;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i = (int) ((-C726000STb.LJFF) * ((ItemTrackLayout) aUListenerS202S0100000_17.l0).x);
                f = 0.0f;
            }
            ItemTrackLayout itemTrackLayout3 = (ItemTrackLayout) aUListenerS202S0100000_17.l0;
            itemTrackLayout3.LIZJ(itemTrackLayout3.R, i, f);
            C0SSA c0ssa = ((ItemTrackLayout) aUListenerS202S0100000_17.l0).S;
            if (c0ssa != null) {
                c0ssa.LJJJ(i, 0, false, true, false);
            }
        }
    }

    public static final void onAnimationUpdate$4(AUListenerS202S0100000_17 aUListenerS202S0100000_17, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        LinearLayout linearLayoutLLLJIL = ((EditSubtitleScene) aUListenerS202S0100000_17.l0).LLLJIL();
        FragmentActivity fragmentActivity = ((EditSubtitleScene) aUListenerS202S0100000_17.l0).v;
        FragmentActivity fragmentActivity2 = null;
        if (fragmentActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity = null;
        }
        float fDip2Px = UIUtils.dip2Px(fragmentActivity, 40.0f);
        float f = 0;
        FragmentActivity fragmentActivity3 = ((EditSubtitleScene) aUListenerS202S0100000_17.l0).v;
        if (fragmentActivity3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
        } else {
            fragmentActivity2 = fragmentActivity3;
        }
        linearLayoutLLLJIL.setTranslationY(fDip2Px + ((f - UIUtils.dip2Px(fragmentActivity2, 40.0f)) * animation.getAnimatedFraction()));
        ((EditSubtitleScene) aUListenerS202S0100000_17.l0).LLLJIL().setAlpha(animation.getAnimatedFraction());
    }

    public static final void onAnimationUpdate$8(AUListenerS202S0100000_17 aUListenerS202S0100000_17, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        LinearLayout linearLayoutLLLIILIL = ((InfiniSubtitleScene) aUListenerS202S0100000_17.l0).LLLIILIL();
        FragmentActivity fragmentActivity = ((InfiniSubtitleScene) aUListenerS202S0100000_17.l0).r;
        FragmentActivity fragmentActivity2 = null;
        if (fragmentActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity = null;
        }
        float fDip2Px = UIUtils.dip2Px(fragmentActivity, 40.0f);
        float f = 0;
        FragmentActivity fragmentActivity3 = ((InfiniSubtitleScene) aUListenerS202S0100000_17.l0).r;
        if (fragmentActivity3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
        } else {
            fragmentActivity2 = fragmentActivity3;
        }
        linearLayoutLLLIILIL.setTranslationY(fDip2Px + ((f - UIUtils.dip2Px(fragmentActivity2, 40.0f)) * animation.getAnimatedFraction()));
        ((InfiniSubtitleScene) aUListenerS202S0100000_17.l0).LLLIILIL().setAlpha(animation.getAnimatedFraction());
    }

    public static final void onAnimationUpdate$9(AUListenerS202S0100000_17 aUListenerS202S0100000_17, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        LinearLayout linearLayoutLLLIIL = ((InfiniSubtitleSceneV2) aUListenerS202S0100000_17.l0).LLLIIL();
        FragmentActivity fragmentActivity = ((InfiniSubtitleSceneV2) aUListenerS202S0100000_17.l0).r;
        FragmentActivity fragmentActivity2 = null;
        if (fragmentActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity = null;
        }
        float fDip2Px = UIUtils.dip2Px(fragmentActivity, 40.0f);
        float f = 0;
        FragmentActivity fragmentActivity3 = ((InfiniSubtitleSceneV2) aUListenerS202S0100000_17.l0).r;
        if (fragmentActivity3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
        } else {
            fragmentActivity2 = fragmentActivity3;
        }
        linearLayoutLLLIIL.setTranslationY(fDip2Px + ((f - UIUtils.dip2Px(fragmentActivity2, 40.0f)) * animation.getAnimatedFraction()));
        ((InfiniSubtitleSceneV2) aUListenerS202S0100000_17.l0).LLLIIL().setAlpha(animation.getAnimatedFraction());
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009a A[PHI: r0
      0x009a: PHI (r0v37 int) = (r0v36 int), (r0v44 int) binds: [B:23:0x0097, B:14:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onAnimationUpdate$20(Y.AUListenerS202S0100000_17 r4, android.animation.ValueAnimator r5) {
        /*
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Object r0 = r4.l0
            X.0STX r0 = (X.C0STX) r0
            com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup r0 = r0.LIZ
            int r2 = r0.getScrollX()
            java.lang.Object r3 = r4.l0
            X.0STX r3 = (X.C0STX) r3
            int r1 = r3.LJIJJLI
            int r0 = r3.LJIL
            int r1 = r1 + r0
            r3.LJIJJLI = r1
            int r0 = X.C0SUF.LIZ
            if (r1 <= r0) goto L20
            r3.LJIJJLI = r0
        L20:
            com.ss.ugc.android.editor.track.widget.HorizontallyState r0 = r3.LJJ
            int[] r1 = X.C726020STd.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r3 = 1
            if (r1 == r3) goto L78
            r0 = 2
            if (r1 == r0) goto La3
            r0 = 3
            if (r1 != r0) goto Lb1
            java.lang.Object r0 = r4.l0
            X.0STX r0 = (X.C0STX) r0
            com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup r0 = r0.LIZ
            boolean r0 = r0.getCanMoveOutOfMainVideo$davinci_editor_trackpanel_release()
            if (r0 != 0) goto L79
            java.lang.Object r0 = r4.l0
            X.0STX r0 = (X.C0STX) r0
            com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup r0 = r0.LIZ
            float r0 = r0.getMainVideoLength$davinci_editor_trackpanel_release()
            int r5 = (int) r0
            int r5 = r5 - r2
            java.lang.Object r0 = r4.l0
            X.0STX r0 = (X.C0STX) r0
            int r0 = r0.LJIJJLI
            if (r5 >= r0) goto L9a
        L53:
            java.lang.Object r4 = r4.l0
            X.0STX r4 = (X.C0STX) r4
            float r0 = r4.LJIIIZ
            float r1 = (float) r5
            float r0 = r0 + r1
            r4.LJIIIZ = r0
            float r0 = r4.LJIIJJI
            float r0 = r0 + r1
            r4.LJIIJJI = r0
            X.0SSB r2 = r4.LIZLLL()
            if (r2 == 0) goto L6e
            com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup r1 = r4.LIZ
            r0 = 0
            r2.LJII(r1, r5, r0, r3)
        L6e:
            com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup r1 = r4.LIZ
            X.0SUD r0 = new X.0SUD
            r0.<init>()
            t.TimonTransmit.android_view_View_postOnAnimation(r1, r0)
        L78:
            return
        L79:
            java.lang.Object r0 = r4.l0
            X.0STX r0 = (X.C0STX) r0
            com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup r0 = r0.LIZ
            boolean r0 = r0.getCanMoveOutOfVideos$davinci_editor_trackpanel_release()
            if (r0 != 0) goto L9c
            java.lang.Object r0 = r4.l0
            X.0STX r0 = (X.C0STX) r0
            com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup r0 = r0.LIZ
            float r0 = r0.getVideosLength$davinci_editor_trackpanel_release()
            int r5 = (int) r0
            int r5 = r5 - r2
            java.lang.Object r0 = r4.l0
            X.0STX r0 = (X.C0STX) r0
            int r0 = r0.LJIJJLI
            if (r5 >= r0) goto L9a
            goto L53
        L9a:
            r5 = r0
            goto L53
        L9c:
            java.lang.Object r0 = r4.l0
            X.0STX r0 = (X.C0STX) r0
            int r5 = r0.LJIJJLI
            goto L53
        La3:
            java.lang.Object r0 = r4.l0
            X.0STX r0 = (X.C0STX) r0
            int r1 = r0.LJIJJLI
            int r0 = r2 - r1
            if (r0 >= 0) goto Laf
            int r5 = -r2
            goto L53
        Laf:
            int r5 = -r1
            goto L53
        Lb1:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AUListenerS202S0100000_17.onAnimationUpdate$20(Y.AUListenerS202S0100000_17, android.animation.ValueAnimator):void");
    }
}
