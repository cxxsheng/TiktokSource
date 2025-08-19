package X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import com.ss.ugc.android.editor.track.TrackPanel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SLZ, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SLZ {
    public final View LIZ;
    public final View LIZIZ;
    public final TrackPanel LIZJ;
    public final View LIZLLL;
    public final View LJ;
    public float LJFF;
    public float LJI;
    public float LJII;

    public final void LIZ() {
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LIZ, "translationY", -r3.getMeasuredHeight(), 0.0f);
        objectAnimatorOfFloat.setDuration(500L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.LIZ, "alpha", 0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
        objectAnimatorOfFloat2.setDuration(500L);
        this.LIZ.setAlpha(0.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.LIZLLL, "translationY", r4.getMeasuredHeight() + this.LJ.getMeasuredHeight(), 0.0f);
        objectAnimatorOfFloat3.setStartDelay(200L);
        objectAnimatorOfFloat3.setDuration(300L);
        this.LIZLLL.setTranslationY(r3.getMeasuredHeight() + this.LJ.getMeasuredHeight());
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.LJ, "translationY", r3.getMeasuredHeight(), 0.0f);
        objectAnimatorOfFloat4.setStartDelay(200L);
        objectAnimatorOfFloat4.setDuration(300L);
        this.LJ.setTranslationY(r1.getMeasuredHeight());
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.LIZIZ, "translationY", this.LJI, 0.0f);
        objectAnimatorOfFloat5.setStartDelay(50L);
        objectAnimatorOfFloat5.setDuration(450L);
        this.LIZIZ.setTranslationY(this.LJI);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.LIZIZ, "alpha", 0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat6, "ofFloat(...)");
        objectAnimatorOfFloat6.setStartDelay(50L);
        objectAnimatorOfFloat6.setDuration(450L);
        this.LIZIZ.setAlpha(0.0f);
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(this.LIZJ, "translationY", this.LJFF, 0.0f);
        objectAnimatorOfFloat7.setStartDelay(50L);
        objectAnimatorOfFloat7.setDuration(450L);
        TrackPanel trackPanel = this.LIZJ;
        if (trackPanel != null) {
            trackPanel.setTranslationY(this.LJFF);
        }
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(this.LIZJ, "alpha", 0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat8, "ofFloat(...)");
        objectAnimatorOfFloat8.setStartDelay(50L);
        objectAnimatorOfFloat8.setDuration(450L);
        TrackPanel trackPanel2 = this.LIZJ;
        if (trackPanel2 != null) {
            trackPanel2.setAlpha(0.0f);
        }
        animatorSet.setInterpolator(new InterpolatorC729360ScV());
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4).with(objectAnimatorOfFloat7).with(objectAnimatorOfFloat8).with(objectAnimatorOfFloat5).with(objectAnimatorOfFloat6);
        animatorSet.start();
    }

    public final void LIZIZ() {
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LIZ, "translationY", 0.0f, -r3.getMeasuredHeight());
        objectAnimatorOfFloat.setDuration(500L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.LIZ, "alpha", 1.0f, 0.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
        objectAnimatorOfFloat2.setDuration(500L);
        this.LIZ.setAlpha(1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.LIZLLL, "translationY", 0.0f, r4.getMeasuredHeight() + this.LJ.getMeasuredHeight());
        objectAnimatorOfFloat3.setDuration(200L);
        this.LIZLLL.setTranslationY(0.0f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.LJ, "translationY", 0.0f, r5.getMeasuredHeight());
        objectAnimatorOfFloat4.setDuration(200L);
        this.LJ.setTranslationY(0.0f);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.LIZIZ, "translationY", 0.0f, this.LJI);
        objectAnimatorOfFloat5.setStartDelay(50L);
        objectAnimatorOfFloat5.setDuration(450L);
        this.LIZIZ.setTranslationY(0.0f);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.LIZIZ, "alpha", 1.0f, 0.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat6, "ofFloat(...)");
        objectAnimatorOfFloat6.setStartDelay(50L);
        objectAnimatorOfFloat6.setDuration(450L);
        this.LIZIZ.setAlpha(1.0f);
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(this.LIZJ, "translationY", 0.0f, this.LJFF);
        objectAnimatorOfFloat7.setStartDelay(50L);
        objectAnimatorOfFloat7.setDuration(450L);
        TrackPanel trackPanel = this.LIZJ;
        if (trackPanel != null) {
            trackPanel.setTranslationY(0.0f);
        }
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(this.LIZJ, "alpha", 1.0f, 0.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat8, "ofFloat(...)");
        objectAnimatorOfFloat8.setStartDelay(50L);
        objectAnimatorOfFloat8.setDuration(450L);
        TrackPanel trackPanel2 = this.LIZJ;
        if (trackPanel2 != null) {
            trackPanel2.setAlpha(1.0f);
        }
        animatorSet.setInterpolator(new InterpolatorC729360ScV());
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4).with(objectAnimatorOfFloat7).with(objectAnimatorOfFloat8).with(objectAnimatorOfFloat5).with(objectAnimatorOfFloat6);
        animatorSet.start();
    }

    public C0SLZ(View topBar, View controllPanel, TrackPanel trackPanel, View bottomPanel, View indicator) {
        Intrinsics.checkNotNullParameter(topBar, "topBar");
        Intrinsics.checkNotNullParameter(controllPanel, "controllPanel");
        Intrinsics.checkNotNullParameter(bottomPanel, "bottomPanel");
        Intrinsics.checkNotNullParameter(indicator, "indicator");
        this.LIZ = topBar;
        this.LIZIZ = controllPanel;
        this.LIZJ = trackPanel;
        this.LIZLLL = bottomPanel;
        this.LJ = indicator;
        this.LJFF = 80.0f;
        this.LJI = 80.0f;
    }
}
