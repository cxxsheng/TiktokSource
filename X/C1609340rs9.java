package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.Keyframe;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Path;
import android.graphics.PointF;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.interactivity.api.base.utils.InteractivityOpt;
import com.bytedance.android.livesdk.interactivity.api.like.utils.DiggABHelper;
import com.bytedance.android.livesdk.interactivity.like.utils.LikeAnimUtil;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.jvm.internal.ALambdaS0S0400200_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.random.Random;
import kotlin.ranges.LongRange;
import t.TimonTransmit;

/* renamed from: X.0rs9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1609340rs9 implements InterfaceC1608960rrX {
    public final C1609390rsE LIZ;
    public final long LIZIZ;
    public float LIZJ;
    public final Boolean LIZLLL;
    public final ValueAnimator LJ;
    public final ManyAnimator.Controller LJFF;
    public ImageView LJI;
    public final /* synthetic */ C1608970rrY LJII;

    @Override // X.InterfaceC1608960rrX
    public final void clear() {
        if (!this.LIZLLL.booleanValue()) {
            ManyAnimator.Companion.getClass();
            if (!C1610470rty.LIZ()) {
                ValueAnimator valueAnimator = this.LJ;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    return;
                }
                return;
            }
        }
        ManyAnimator.Controller controller = this.LJFF;
        if (controller == null) {
            return;
        }
        controller.LIZ();
    }

    @Override // X.InterfaceC1608960rrX
    public final void pause() {
        if (!this.LIZLLL.booleanValue()) {
            ManyAnimator.Companion.getClass();
            if (!C1610470rty.LIZ()) {
                ValueAnimator valueAnimator = this.LJ;
                if (valueAnimator != null) {
                    valueAnimator.pause();
                    return;
                }
                return;
            }
        }
        ManyAnimator.Controller controller = this.LJFF;
        if (controller == null) {
            return;
        }
        controller.pause();
    }

    @Override // X.InterfaceC1608960rrX
    public final void resume() {
        if (!this.LIZLLL.booleanValue()) {
            ManyAnimator.Companion.getClass();
            if (!C1610470rty.LIZ()) {
                ValueAnimator valueAnimator = this.LJ;
                if (valueAnimator != null) {
                    valueAnimator.resume();
                    return;
                }
                return;
            }
        }
        ManyAnimator.Controller controller = this.LJFF;
        if (controller == null) {
            return;
        }
        controller.resume();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1609340rs9(final C1608970rrY c1608970rrY, Bitmap iconBitmap, PointF startPoint, PointF endPoint, C1609390rsE styleInfo, long j) {
        Object value;
        Intrinsics.checkNotNullParameter(iconBitmap, "iconBitmap");
        Intrinsics.checkNotNullParameter(startPoint, "startPoint");
        Intrinsics.checkNotNullParameter(endPoint, "endPoint");
        Intrinsics.checkNotNullParameter(styleInfo, "styleInfo");
        this.LJII = c1608970rrY;
        this.LIZ = styleInfo;
        this.LIZIZ = j;
        Boolean bool = (Boolean) InteractivityOpt.LIZJ(C1609420rsH.LIZ);
        this.LIZLLL = bool;
        long jNanoTime = System.nanoTime();
        int i = styleInfo.LJIIIIZZ;
        int i2 = styleInfo.LJIIIZ;
        float f = styleInfo.LJIIJJI;
        float f2 = styleInfo.LJIIJ;
        float f3 = styleInfo.LJIIL;
        float f4 = styleInfo.LJIILIIL;
        ImageView imageViewAcquire = c1608970rrY.c.acquire();
        int i3 = 0;
        if (imageViewAcquire == null) {
            imageViewAcquire = new ImageView(c1608970rrY.getContext());
            imageViewAcquire.setScaleType(ImageView.ScaleType.FIT_CENTER);
            c1608970rrY.addView(imageViewAcquire, new ViewGroup.LayoutParams(i, i2));
            imageViewAcquire.layout(0, 0, i, i2);
        }
        imageViewAcquire.setImageBitmap(iconBitmap);
        imageViewAcquire.getLayoutParams().height = i2;
        imageViewAcquire.getLayoutParams().width = i;
        imageViewAcquire.setRotation(f3);
        imageViewAcquire.setScaleX(f);
        imageViewAcquire.setScaleY(f);
        imageViewAcquire.setAlpha(f2);
        imageViewAcquire.setTranslationZ(f4);
        this.LJI = imageViewAcquire;
        if (!bool.booleanValue()) {
            ManyAnimator.Companion.getClass();
            if (!C1610470rty.LIZ()) {
                final long j2 = styleInfo.LJIILL;
                final Ref.IntRef intRef = new Ref.IntRef();
                this.LIZJ = 0.0f;
                ImageView imageView = this.LJI;
                if (imageView != null) {
                    imageView.setAlpha(c1608970rrY.g / 255.0f);
                }
                PropertyValuesHolder[] propertyValuesHolderArr = new PropertyValuesHolder[3];
                Keyframe keyframeOfObject = Keyframe.ofObject(1.0f, endPoint);
                keyframeOfObject.setInterpolator(styleInfo.LJIILJJIL);
                PropertyValuesHolder propertyValuesHolderOfKeyframe = PropertyValuesHolder.ofKeyframe("total", Keyframe.ofObject(0.0f, startPoint), keyframeOfObject);
                propertyValuesHolderOfKeyframe.setEvaluator(new C835520WjL());
                propertyValuesHolderArr[0] = propertyValuesHolderOfKeyframe;
                Keyframe keyframeOfFloat = Keyframe.ofFloat(250.0f / j2, 1.0f);
                Object value2 = LikeAnimUtil.LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                keyframeOfFloat.setInterpolator((TimeInterpolator) value2);
                propertyValuesHolderArr[1] = PropertyValuesHolder.ofKeyframe("iconScale", Keyframe.ofFloat(0.0f, 0.0f), keyframeOfFloat, Keyframe.ofFloat(1.0f, 1.0f));
                if (c1608970rrY.f) {
                    value = LikeAnimUtil.LJ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                } else {
                    value = LikeAnimUtil.LIZLLL.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                }
                propertyValuesHolderArr[2] = value;
                ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(propertyValuesHolderArr);
                Intrinsics.checkNotNullExpressionValue(valueAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
                valueAnimatorOfPropertyValuesHolder.setDuration(j2);
                valueAnimatorOfPropertyValuesHolder.setInterpolator(new LinearInterpolator());
                valueAnimatorOfPropertyValuesHolder.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0rsD
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator it) {
                        int alpha;
                        Integer num;
                        float fFloatValue;
                        Float f5;
                        Intrinsics.checkNotNullParameter(it, "it");
                        C1609340rs9 c1609340rs9 = this.a;
                        c1609340rs9.getClass();
                        ImageView imageView2 = c1609340rs9.LJI;
                        if (imageView2 == null) {
                            return;
                        }
                        if (new LongRange(0L, 250L).contains(it.getCurrentPlayTime())) {
                            C1609340rs9 c1609340rs92 = this.a;
                            Object animatedValue = it.getAnimatedValue("iconScale");
                            if ((animatedValue instanceof Float) && (f5 = (Float) animatedValue) != null) {
                                fFloatValue = f5.floatValue();
                            } else {
                                fFloatValue = this.a.LIZJ;
                            }
                            c1609340rs92.LIZJ = fFloatValue;
                        }
                        long j3 = j2;
                        if (new LongRange(j3 - (j3 / 4), j3).contains(it.getCurrentPlayTime())) {
                            Object animatedValue2 = it.getAnimatedValue("iconAlpha");
                            if ((animatedValue2 instanceof Integer) && (num = (Integer) animatedValue2) != null) {
                                alpha = num.intValue();
                            } else {
                                alpha = (int) (imageView2.getAlpha() * 255);
                            }
                            imageView2.setAlpha(alpha / 255.0f);
                        }
                        Object animatedValue3 = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type android.graphics.PointF");
                        PointF pointF = (PointF) animatedValue3;
                        C1609340rs9 c1609340rs93 = this.a;
                        imageView2.setTranslationX(pointF.x - (c1609340rs93.LIZ.LJIIIIZZ * 0.5f));
                        imageView2.setTranslationY(pointF.y - (c1609340rs93.LIZ.LJIIIZ * 0.5f));
                        imageView2.setScaleX(c1609340rs93.LIZJ);
                        imageView2.setScaleY(c1609340rs93.LIZJ);
                        intRef.element++;
                    }
                });
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfPropertyValuesHolder, new AnimatorListenerAdapter() { // from class: X.0rrx
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        ImageView imageView2;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        if (c1608970rrY.b && (imageView2 = this.a.LJI) != null) {
                            imageView2.setLayerType(2, null);
                        }
                        ImageView imageView3 = this.a.LJI;
                        if (imageView3 != null) {
                            imageView3.setVisibility(0);
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        ImageView imageView2 = this.a.LJI;
                        if (imageView2 == null) {
                            return;
                        }
                        if (c1608970rrY.b) {
                            imageView2.setLayerType(0, null);
                        }
                        if (!c1608970rrY.c.release(imageView2)) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c1608970rrY, imageView2);
                        }
                        ((LinkedList) c1608970rrY.a).remove(this.a);
                        if (intRef.element < 5) {
                            if (c1608970rrY.e >= DiggABHelper.LIZ().getValueAnimConsecutiveFailedTime()) {
                                ManyAnimator.Companion.getClass();
                                ManyAnimator.animateFallback = true;
                                C1609880rt1.LIZIZ("BottomSelfDiggOptimizeView");
                                return;
                            } else {
                                c1608970rrY.e++;
                                return;
                            }
                        }
                        c1608970rrY.e = 0;
                    }
                });
                valueAnimatorOfPropertyValuesHolder.setStartDelay(j);
                valueAnimatorOfPropertyValuesHolder.start();
                this.LJ = valueAnimatorOfPropertyValuesHolder;
                Boolean bool2 = C1608720rr9.LIZ;
                C1608720rr9.LIZLLL += System.nanoTime() - jNanoTime;
                C1608720rr9.LJ++;
                return;
            }
        }
        if (!(!((ArrayList) c1608970rrY.d).isEmpty())) {
            do {
                int iNextInt = Random.Default.nextInt(-16, 16);
                int i4 = C1608980rrZ.LIZIZ;
                Path path = new Path();
                float f5 = iNextInt;
                path.moveTo(C1621630sBy.LIZJ(41.0f) + f5, C1621630sBy.LIZJ(200.0f));
                path.quadTo((C1621630sBy.LIZJ(41.0f) + f5) - (i4 / 2), C1621630sBy.LIZJ(150.0f) / 2, C1621630sBy.LIZJ(41.0f) + f5, C1621630sBy.LIZJ(112.0f));
                ((ArrayList) c1608970rrY.d).add(path);
                i3++;
            } while (i3 < 5);
        }
        long j3 = this.LIZIZ;
        long j4 = this.LIZ.LJIILL;
        C1609410rsG c1609410rsG = new C1609410rsG(0.0f, 1.0f, 0.0f, 250.0f / j4);
        C1609410rsG c1609410rsG2 = new C1609410rsG(this.LJII.g, 0.0f, 0.75f, 1.0f);
        ImageView imageView2 = this.LJI;
        if (imageView2 != null) {
            imageView2.setAlpha(this.LJII.g / 255.0f);
        }
        ManyAnimator.Controller controllerLIZIZ = C1963307fo.LIZIZ(new ALambdaS0S0400200_32(j4, j3, this.LJII, this, c1609410rsG, c1609410rsG2, 1), true);
        this.LJFF = controllerLIZIZ;
        controllerLIZIZ.LIZJ();
    }
}
