package X;

import Y.AUListenerS225S0200000_32;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.Keyframe;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.ALambdaS1S01100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* renamed from: X.0rsB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1609360rsB {
    public int LIZ;
    public float LIZIZ;
    public float LIZJ;
    public ImageView LIZLLL;
    public final Boolean LJ;
    public final ValueAnimator LJFF;
    public final ManyAnimator.Controller LJI;

    public C1609360rsB(final C1609280rs3 c1609280rs3, Bitmap bitmap, PointF startPointOnScreen, int i, float f) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(startPointOnScreen, "startPointOnScreen");
        RectF rectF = new RectF();
        this.LIZ = 255;
        this.LIZJ = 1.0f;
        Boolean value = C1609420rsH.LIZ.getValue();
        this.LJ = value;
        ImageView imageViewAcquire = c1609280rs3.b.acquire();
        this.LIZLLL = imageViewAcquire;
        if (imageViewAcquire == null) {
            ImageView imageView = new ImageView(c1609280rs3.getContext());
            this.LIZLLL = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            int i2 = c1609280rs3.c;
            c1609280rs3.addView(imageView, new ViewGroup.LayoutParams(i2, i2));
        }
        ImageView imageView2 = this.LIZLLL;
        if (imageView2 != null) {
            imageView2.setTranslationZ(i);
            imageView2.setImageBitmap(bitmap);
            imageView2.setRotation(f);
            imageView2.setAlpha(1.0f);
        }
        float f2 = startPointOnScreen.x;
        float f3 = c1609280rs3.c / 2;
        float f4 = f2 - f3;
        rectF.left = f4;
        float f5 = startPointOnScreen.y;
        rectF.top = f5 - f3;
        rectF.right = f2 + f3;
        rectF.bottom = f5 + f3;
        ImageView imageView3 = this.LIZLLL;
        if (imageView3 != null) {
            imageView3.setTranslationX(f4);
            imageView3.setTranslationY(startPointOnScreen.y - (c1609280rs3.c / 2));
        }
        if (!value.booleanValue()) {
            ManyAnimator.Companion.getClass();
            if (!C1610470rty.LIZ()) {
                final Ref.IntRef intRef = new Ref.IntRef();
                Keyframe keyframeOfFloat = Keyframe.ofFloat(0.23076923f, 1.5f);
                keyframeOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
                Keyframe keyframeOfFloat2 = Keyframe.ofFloat(0.46153846f, 1.35f);
                keyframeOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
                Keyframe keyframeOfFloat3 = Keyframe.ofFloat(0.61538464f, 1.35f);
                keyframeOfFloat3.setInterpolator(new AccelerateDecelerateInterpolator());
                Keyframe keyframeOfFloat4 = Keyframe.ofFloat(1.0f, 2.3f);
                keyframeOfFloat4.setInterpolator(new AccelerateDecelerateInterpolator());
                Keyframe[] keyframeArr = {Keyframe.ofFloat(0.0f, 0.0f), keyframeOfFloat, keyframeOfFloat2, keyframeOfFloat3, keyframeOfFloat4};
                Keyframe keyframeOfFloat5 = Keyframe.ofFloat(0.23076923f, f - 8.0f);
                keyframeOfFloat5.setInterpolator(new LinearInterpolator());
                Keyframe keyframeOfFloat6 = Keyframe.ofFloat(0.46153846f, 3.0f + f);
                keyframeOfFloat6.setInterpolator(new LinearInterpolator());
                Keyframe keyframeOfFloat7 = Keyframe.ofFloat(0.61538464f, f);
                keyframeOfFloat7.setInterpolator(new LinearInterpolator());
                Keyframe[] keyframeArr2 = {Keyframe.ofFloat(0.0f, f), keyframeOfFloat5, keyframeOfFloat6, keyframeOfFloat7, Keyframe.ofFloat(1.0f, f)};
                Keyframe keyframeOfInt = Keyframe.ofInt(1.0f, 0);
                keyframeOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
                ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofKeyframe("scale", keyframeArr), PropertyValuesHolder.ofKeyframe("rotate", keyframeArr2), PropertyValuesHolder.ofKeyframe("alpha", Keyframe.ofInt(0.0f, 255), Keyframe.ofInt(0.61538464f, 255), keyframeOfInt));
                valueAnimatorOfPropertyValuesHolder.setDuration(650L);
                valueAnimatorOfPropertyValuesHolder.setInterpolator(new LinearInterpolator());
                valueAnimatorOfPropertyValuesHolder.addUpdateListener(new AUListenerS225S0200000_32(this, intRef, 19));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfPropertyValuesHolder, new AnimatorListenerAdapter() { // from class: X.0rs4
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        ImageView imageView4 = this.a.LIZLLL;
                        if (imageView4 != null) {
                            imageView4.setVisibility(0);
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        ImageView imageView4 = this.a.LIZLLL;
                        if (imageView4 == null) {
                            return;
                        }
                        if (!c1609280rs3.b.release(imageView4)) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c1609280rs3, imageView4);
                        }
                        c1609280rs3.a.remove(this.a);
                        if (intRef.element < 5) {
                            ManyAnimator.Companion.getClass();
                            ManyAnimator.animateFallback = true;
                            C1609880rt1.LIZIZ("CustomDiggTapView");
                        }
                    }
                });
                valueAnimatorOfPropertyValuesHolder.start();
                this.LJFF = valueAnimatorOfPropertyValuesHolder;
                return;
            }
        }
        ManyAnimator.Controller controllerLIZIZ = C1963307fo.LIZIZ(new ALambdaS1S01100000_32(this, c1609280rs3, new C1609400rsF(0.0f, 1.5f, 0.0f, 0.23076923f), new AccelerateDecelerateInterpolator(), new C1609400rsF(1.5f, 1.35f, 0.23076923f, 0.46153846f), new C1609400rsF(1.35f, 1.35f, 0.46153846f, 0.61538464f), new C1609400rsF(1.35f, 2.35f, 0.61538464f, 1.0f), new C1609400rsF(0.0f, -8.0f, 0.0f, 0.23076923f), new C1609400rsF(-8.0f, 3.0f, 0.23076923f, 0.46153846f), new C1609400rsF(3.0f, 0.0f, 0.46153846f, 0.61538464f), new C1609400rsF(255.0f, 2.0f, 0.61538464f, 1.0f), 1), true);
        this.LJI = controllerLIZIZ;
        controllerLIZIZ.LIZJ();
    }
}
