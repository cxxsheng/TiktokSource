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
import com.bytedance.android.livesdk.interactivity.api.base.utils.InteractivityOpt;
import com.bytedance.android.livesdk.interactivity.api.like.utils.DiggABHelper;
import com.bytedance.android.livesdk.interactivity.like.utils.LikeAnimUtil;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.ALambdaS1S01100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* renamed from: X.0rs8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1609330rs8 implements InterfaceC1608960rrX {
    public final C1608700rr7 LIZ;
    public int LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public ImageView LJ;
    public final Boolean LJFF;
    public final ValueAnimator LJI;
    public final ManyAnimator.Controller LJII;

    @Override // X.InterfaceC1608960rrX
    public final void pause() {
    }

    @Override // X.InterfaceC1608960rrX
    public final void resume() {
    }

    @Override // X.InterfaceC1608960rrX
    public final void clear() {
        if (!this.LJFF.booleanValue()) {
            ManyAnimator.Companion.getClass();
            if (!C1610470rty.LIZ()) {
                ValueAnimator valueAnimator = this.LJI;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    return;
                }
                return;
            }
        }
        ManyAnimator.Controller controller = this.LJII;
        if (controller == null) {
            return;
        }
        controller.LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1609330rs8(final C1609270rs2 c1609270rs2, Bitmap bitmap, PointF startPointOnScreen, int i, float f, C1608700rr7 degradeConfigV2) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(startPointOnScreen, "startPointOnScreen");
        Intrinsics.checkNotNullParameter(degradeConfigV2, "degradeConfigV2");
        this.LIZ = degradeConfigV2;
        RectF rectF = new RectF();
        this.LIZIZ = 255;
        this.LIZLLL = 1.0f;
        Boolean bool = (Boolean) InteractivityOpt.LIZJ(C1609420rsH.LIZ);
        this.LJFF = bool;
        ImageView imageViewAcquire = c1609270rs2.b.acquire();
        this.LJ = imageViewAcquire;
        if (imageViewAcquire == null) {
            ImageView imageView = new ImageView(c1609270rs2.getContext());
            this.LJ = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            int i2 = C1609270rs2.d;
            c1609270rs2.addView(imageView, new ViewGroup.LayoutParams(i2, i2));
            imageView.layout(0, 0, i2, i2);
        }
        ImageView imageView2 = this.LJ;
        if (imageView2 != null) {
            imageView2.setTranslationZ(i);
            imageView2.setImageBitmap(bitmap);
            imageView2.setRotation(f);
            imageView2.setAlpha(1.0f);
        }
        int i3 = -InteractivityOpt.LIZ(36.0f);
        float f2 = startPointOnScreen.x;
        float f3 = C1609270rs2.d / 2;
        float f4 = f2 - f3;
        rectF.left = f4;
        float f5 = startPointOnScreen.y;
        float f6 = i3;
        rectF.top = (f5 - f3) + f6;
        rectF.right = f2 + f3;
        rectF.bottom = f5 + f3 + f6;
        ImageView imageView3 = this.LJ;
        if (imageView3 != null) {
            imageView3.setTranslationX(f4);
            imageView3.setTranslationY((startPointOnScreen.y - f3) + f6);
        }
        if (!bool.booleanValue()) {
            ManyAnimator.Companion.getClass();
            if (!C1610470rty.LIZ()) {
                final Ref.IntRef intRef = new Ref.IntRef();
                Object value = LikeAnimUtil.LJII.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                Keyframe keyframeOfFloat = Keyframe.ofFloat(0.23076923f, f - 8.0f);
                keyframeOfFloat.setInterpolator(LikeAnimUtil.LIZIZ());
                Keyframe keyframeOfFloat2 = Keyframe.ofFloat(0.46153846f, 3.0f + f);
                keyframeOfFloat2.setInterpolator(LikeAnimUtil.LIZIZ());
                Keyframe keyframeOfFloat3 = Keyframe.ofFloat(0.61538464f, f);
                keyframeOfFloat3.setInterpolator(LikeAnimUtil.LIZIZ());
                Keyframe[] keyframeArr = {Keyframe.ofFloat(0.0f, f), keyframeOfFloat, keyframeOfFloat2, keyframeOfFloat3, Keyframe.ofFloat(1.0f, f)};
                Object value2 = LikeAnimUtil.LJIIIIZZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(value, PropertyValuesHolder.ofKeyframe("rotate", keyframeArr), value2);
                valueAnimatorOfPropertyValuesHolder.setDuration(650L);
                valueAnimatorOfPropertyValuesHolder.setInterpolator(new LinearInterpolator());
                valueAnimatorOfPropertyValuesHolder.addUpdateListener(new AUListenerS225S0200000_32(this, intRef, 20));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfPropertyValuesHolder, new AnimatorListenerAdapter() { // from class: X.0rs1
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        ImageView imageView4 = this.a.LJ;
                        if (imageView4 != null) {
                            imageView4.setVisibility(0);
                            imageView4.setLayerType(2, null);
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        ImageView imageView4 = this.a.LJ;
                        if (imageView4 == null) {
                            return;
                        }
                        imageView4.setLayerType(0, null);
                        if (!c1609270rs2.b.release(imageView4)) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c1609270rs2, imageView4);
                        }
                        c1609270rs2.a.remove(this.a);
                        if (intRef.element < 5) {
                            if (c1609270rs2.c >= DiggABHelper.LIZ().getValueAnimConsecutiveFailedTime()) {
                                ManyAnimator.Companion.getClass();
                                ManyAnimator.animateFallback = true;
                                C1609880rt1.LIZIZ("DiggTapOptimizeView");
                                return;
                            } else {
                                c1609270rs2.c++;
                                return;
                            }
                        }
                        c1609270rs2.c = 0;
                    }
                });
                valueAnimatorOfPropertyValuesHolder.start();
                this.LJI = valueAnimatorOfPropertyValuesHolder;
                return;
            }
        }
        ManyAnimator.Controller controllerLIZIZ = C1963307fo.LIZIZ(new ALambdaS1S01100000_32(this, c1609270rs2, new C1609410rsG(0.0f, 1.5f, 0.0f, 0.23076923f), new AccelerateDecelerateInterpolator(), new C1609410rsG(1.5f, 1.35f, 0.23076923f, 0.46153846f), new C1609410rsG(1.35f, 1.35f, 0.46153846f, 0.61538464f), new C1609410rsG(1.35f, 2.35f, 0.61538464f, 1.0f), new C1609410rsG(0.0f, -8.0f, 0.0f, 0.23076923f), new C1609410rsG(-8.0f, 3.0f, 0.23076923f, 0.46153846f), new C1609410rsG(3.0f, 0.0f, 0.46153846f, 0.61538464f), new C1609410rsG(255.0f, 2.0f, 0.61538464f, 1.0f), 3), true);
        this.LJII = controllerLIZIZ;
        controllerLIZIZ.LIZJ();
    }
}
