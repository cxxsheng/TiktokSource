package X;

import Y.AUListenerS23S0100100_32;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.Keyframe;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.interactivity.like.utils.LikeAnimUtil;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.LongRange;
import t.TimonTransmit;

/* renamed from: X.0rsA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1609350rsA implements InterfaceC1608960rrX {
    public final C1609390rsE LIZ;
    public float LIZIZ;
    public float LIZJ;
    public final ValueAnimator LIZLLL;
    public ImageView LJ;
    public ImageView LJFF;
    public final /* synthetic */ C1608970rrY LJI;

    @Override // X.InterfaceC1608960rrX
    public final void clear() {
        this.LIZLLL.cancel();
    }

    @Override // X.InterfaceC1608960rrX
    public final void pause() {
        this.LIZLLL.pause();
    }

    @Override // X.InterfaceC1608960rrX
    public final void resume() {
        this.LIZLLL.resume();
    }

    public final ImageView LIZ(Bitmap bitmap, int i, int i2, float f, float f2, float f3, float f4) {
        ImageView imageViewAcquire = this.LJI.c.acquire();
        if (imageViewAcquire == null) {
            imageViewAcquire = new ImageView(this.LJI.getContext());
            C1608970rrY c1608970rrY = this.LJI;
            imageViewAcquire.setScaleType(ImageView.ScaleType.FIT_CENTER);
            c1608970rrY.addView(imageViewAcquire, new ViewGroup.LayoutParams(i, i2));
            imageViewAcquire.layout(0, 0, i, i2);
        }
        imageViewAcquire.setImageBitmap(bitmap);
        imageViewAcquire.getLayoutParams().height = i2;
        imageViewAcquire.getLayoutParams().width = i;
        imageViewAcquire.setRotation(f3);
        imageViewAcquire.setScaleX(f);
        imageViewAcquire.setScaleY(f);
        imageViewAcquire.setAlpha(f2);
        imageViewAcquire.setTranslationZ(f4);
        return imageViewAcquire;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1609350rsA(final C1608970rrY c1608970rrY, Bitmap iconBitmap, PointF startPoint, PointF endPoint, C1609390rsE styleInfo, boolean z, Bitmap bitmap, long j, int i) {
        ValueAnimator valueAnimatorOfPropertyValuesHolder;
        long j2 = j;
        Bitmap bitmap2 = bitmap;
        z = (i & 16) != 0 ? false : z;
        bitmap2 = (i & 32) != 0 ? null : bitmap2;
        j2 = (i & 64) != 0 ? 0L : j2;
        Intrinsics.checkNotNullParameter(iconBitmap, "iconBitmap");
        Intrinsics.checkNotNullParameter(startPoint, "startPoint");
        Intrinsics.checkNotNullParameter(endPoint, "endPoint");
        Intrinsics.checkNotNullParameter(styleInfo, "styleInfo");
        this.LJI = c1608970rrY;
        this.LIZ = styleInfo;
        this.LIZIZ = 1.0f;
        if (bitmap2 != null) {
            this.LJ = LIZ(bitmap2, styleInfo.LIZ, styleInfo.LIZIZ, styleInfo.LIZLLL, styleInfo.LIZJ, styleInfo.LJ, styleInfo.LJFF);
        }
        this.LJFF = LIZ(iconBitmap, styleInfo.LJIIIIZZ, styleInfo.LJIIIZ, styleInfo.LJIIJJI, styleInfo.LJIIJ, styleInfo.LJIIL, styleInfo.LJIILIIL);
        long j3 = styleInfo.LJIILL;
        Random.Default r10 = Random.Default;
        final long jNextLong = r10.nextLong(250L, 500L);
        if (z) {
            int iNextInt = r10.nextInt(100, CameraPositionSearchWaitTime.DEFAULT);
            c1608970rrY.getClass();
            final long j4 = (iNextInt / 2) + jNextLong;
            Keyframe keyframeOfObject = Keyframe.ofObject(1.0f, endPoint);
            keyframeOfObject.setInterpolator(styleInfo.LJI);
            PropertyValuesHolder propertyValuesHolderOfKeyframe = PropertyValuesHolder.ofKeyframe("total", Keyframe.ofObject(0.0f, startPoint), keyframeOfObject);
            propertyValuesHolderOfKeyframe.setEvaluator(new C835520WjL());
            Object value = LikeAnimUtil.LJFF.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            Object value2 = LikeAnimUtil.LJI.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            float f = jNextLong;
            float f2 = 1000L;
            float f3 = f / f2;
            float f4 = (50 + f) / f2;
            Keyframe keyframeOfFloat = Keyframe.ofFloat(f4, 1.3f);
            keyframeOfFloat.setInterpolator(LikeAnimUtil.LIZ());
            Keyframe[] keyframeArr = {Keyframe.ofFloat(0.0f, 1.0f), Keyframe.ofFloat(f3, 1.0f), keyframeOfFloat, Keyframe.ofFloat(1.0f, 1.3f)};
            float f5 = 255;
            Keyframe keyframeOfInt = Keyframe.ofInt((75 + f) / f2, 0);
            keyframeOfInt.setInterpolator(styleInfo.LJII);
            Keyframe[] keyframeArr2 = {Keyframe.ofInt(0.0f, (int) (styleInfo.LIZJ * f5)), Keyframe.ofInt(f3, (int) (styleInfo.LIZJ * f5)), keyframeOfInt, Keyframe.ofInt(1.0f, 0)};
            Keyframe keyframeOfFloat2 = Keyframe.ofFloat(f4, 1.1f);
            keyframeOfFloat2.setInterpolator(LikeAnimUtil.LIZ());
            float f6 = 100 + f;
            float f7 = f6 / f2;
            Keyframe keyframeOfFloat3 = Keyframe.ofFloat(f7, 0.9f);
            keyframeOfFloat3.setInterpolator(LikeAnimUtil.LIZ());
            Keyframe keyframeOfFloat4 = Keyframe.ofFloat((f6 + 1) / f2, 1.1f);
            keyframeOfFloat4.setInterpolator(LikeAnimUtil.LIZ());
            Keyframe keyframeOfFloat5 = Keyframe.ofFloat((f + CameraPositionSearchWaitTime.DEFAULT) / f2, 1.0f);
            keyframeOfFloat5.setInterpolator(LikeAnimUtil.LIZ());
            Keyframe[] keyframeArr3 = {Keyframe.ofFloat(0.0f, 1.0f), Keyframe.ofFloat(f3, 1.0f), keyframeOfFloat2, keyframeOfFloat3, keyframeOfFloat4, keyframeOfFloat5, Keyframe.ofFloat(1.0f, 1.0f)};
            Keyframe keyframeOfInt2 = Keyframe.ofInt(f7, c1608970rrY.g);
            keyframeOfInt2.setInterpolator(LikeAnimUtil.LIZ());
            Keyframe[] keyframeArr4 = {Keyframe.ofInt(0.0f, 0), Keyframe.ofInt(f4, 0), keyframeOfInt2, Keyframe.ofInt(1.0f, c1608970rrY.g)};
            Keyframe keyframeOfInt3 = Keyframe.ofInt(j4 / f2, c1608970rrY.g);
            keyframeOfInt3.setInterpolator(new DecelerateInterpolator());
            valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(propertyValuesHolderOfKeyframe, value, value2, PropertyValuesHolder.ofKeyframe("selfScale", keyframeArr), PropertyValuesHolder.ofKeyframe("selfAlpha", keyframeArr2), PropertyValuesHolder.ofKeyframe("iconScale", keyframeArr3), PropertyValuesHolder.ofKeyframe("iconAlpha", keyframeArr4), PropertyValuesHolder.ofKeyframe("iconAlpha2", Keyframe.ofInt(0.0f, c1608970rrY.g), keyframeOfInt3, Keyframe.ofInt(1.0f, 0)));
            valueAnimatorOfPropertyValuesHolder.setDuration(1000L);
            valueAnimatorOfPropertyValuesHolder.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0rsC
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it) {
                    ImageView imageView;
                    int alpha;
                    Integer num;
                    int alpha2;
                    Integer num2;
                    float fFloatValue;
                    Float f8;
                    int alpha3;
                    Integer num3;
                    float fFloatValue2;
                    Float f9;
                    float fFloatValue3;
                    Float f10;
                    float fFloatValue4;
                    Float f11;
                    Intrinsics.checkNotNullParameter(it, "it");
                    C1609350rsA c1609350rsA = this.a;
                    ImageView imageView2 = c1609350rsA.LJFF;
                    if (imageView2 == null || (imageView = c1609350rsA.LJ) == null) {
                        return;
                    }
                    if (new LongRange(0L, 100L).contains(it.getCurrentPlayTime())) {
                        C1609350rsA c1609350rsA2 = this.a;
                        Object animatedValue = it.getAnimatedValue("self1");
                        if ((animatedValue instanceof Float) && (f11 = (Float) animatedValue) != null) {
                            fFloatValue4 = f11.floatValue();
                        } else {
                            fFloatValue4 = this.a.LIZIZ;
                        }
                        c1609350rsA2.LIZIZ = fFloatValue4;
                    }
                    if (new LongRange(100L, 150L).contains(it.getCurrentPlayTime())) {
                        C1609350rsA c1609350rsA3 = this.a;
                        Object animatedValue2 = it.getAnimatedValue("self2");
                        if ((animatedValue2 instanceof Float) && (f10 = (Float) animatedValue2) != null) {
                            fFloatValue3 = f10.floatValue();
                        } else {
                            fFloatValue3 = this.a.LIZIZ;
                        }
                        c1609350rsA3.LIZIZ = fFloatValue3;
                    }
                    long j5 = jNextLong;
                    c1608970rrY.getClass();
                    long j6 = 50;
                    if (new LongRange(j5, j5 + j6).contains(it.getCurrentPlayTime())) {
                        C1609350rsA c1609350rsA4 = this.a;
                        Object animatedValue3 = it.getAnimatedValue("selfScale");
                        if ((animatedValue3 instanceof Float) && (f9 = (Float) animatedValue3) != null) {
                            fFloatValue2 = f9.floatValue();
                        } else {
                            fFloatValue2 = this.a.LIZIZ;
                        }
                        c1609350rsA4.LIZIZ = fFloatValue2;
                    }
                    if (new LongRange(jNextLong, 1000L).contains(it.getCurrentPlayTime())) {
                        Object animatedValue4 = it.getAnimatedValue("selfAlpha");
                        if ((animatedValue4 instanceof Integer) && (num3 = (Integer) animatedValue4) != null) {
                            alpha3 = num3.intValue();
                        } else {
                            alpha3 = (int) (imageView.getAlpha() * 255);
                        }
                        imageView.setAlpha(alpha3 / 255.0f);
                    }
                    long j7 = jNextLong;
                    c1608970rrY.getClass();
                    if (new LongRange(j7, CameraPositionSearchWaitTime.DEFAULT + j7).contains(it.getCurrentPlayTime())) {
                        C1609350rsA c1609350rsA5 = this.a;
                        Object animatedValue5 = it.getAnimatedValue("iconScale");
                        if ((animatedValue5 instanceof Float) && (f8 = (Float) animatedValue5) != null) {
                            fFloatValue = f8.floatValue();
                        } else {
                            fFloatValue = this.a.LIZJ;
                        }
                        c1609350rsA5.LIZJ = fFloatValue;
                    }
                    long j8 = jNextLong;
                    c1608970rrY.getClass();
                    long j9 = j8 + j6;
                    long j10 = jNextLong;
                    c1608970rrY.getClass();
                    if (new LongRange(j9, j10 + 100).contains(it.getCurrentPlayTime())) {
                        Object animatedValue6 = it.getAnimatedValue("iconAlpha");
                        if ((animatedValue6 instanceof Integer) && (num2 = (Integer) animatedValue6) != null) {
                            alpha2 = num2.intValue();
                        } else {
                            alpha2 = (int) (imageView2.getAlpha() * 255);
                        }
                        imageView2.setAlpha(alpha2 / 255.0f);
                    }
                    if (new LongRange(j4, 1000L).contains(it.getCurrentPlayTime())) {
                        Object animatedValue7 = it.getAnimatedValue("iconAlpha2");
                        if ((animatedValue7 instanceof Integer) && (num = (Integer) animatedValue7) != null) {
                            alpha = num.intValue();
                        } else {
                            alpha = (int) (imageView2.getAlpha() * 255);
                        }
                        imageView2.setAlpha(alpha / 255.0f);
                    }
                    Object animatedValue8 = it.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue8, "null cannot be cast to non-null type android.graphics.PointF");
                    PointF pointF = (PointF) animatedValue8;
                    C1609350rsA c1609350rsA6 = this.a;
                    imageView.setTranslationX(pointF.x - (c1609350rsA6.LIZ.LIZ * 0.5f));
                    imageView.setTranslationY(pointF.y - (c1609350rsA6.LIZ.LIZIZ * 0.5f));
                    imageView.setScaleX(c1609350rsA6.LIZIZ);
                    imageView.setScaleY(c1609350rsA6.LIZIZ);
                    imageView2.setTranslationX(pointF.x - (c1609350rsA6.LIZ.LIZ * 0.5f));
                    imageView2.setTranslationY(pointF.y - (c1609350rsA6.LIZ.LIZIZ * 0.5f));
                    imageView2.setScaleX(c1609350rsA6.LIZJ);
                    imageView2.setScaleY(c1609350rsA6.LIZJ);
                }
            });
        } else {
            this.LIZIZ = 0.0f;
            ImageView imageView = this.LJ;
            if (imageView != null) {
                imageView.setAlpha(0.0f);
            }
            this.LIZJ = 0.0f;
            ImageView imageView2 = this.LJFF;
            if (imageView2 != null) {
                imageView2.setAlpha(c1608970rrY.g / 255.0f);
            }
            Keyframe keyframeOfObject2 = Keyframe.ofObject(1.0f, endPoint);
            keyframeOfObject2.setInterpolator(styleInfo.LJIILJJIL);
            PropertyValuesHolder propertyValuesHolderOfKeyframe2 = PropertyValuesHolder.ofKeyframe("total", Keyframe.ofObject(0.0f, startPoint), keyframeOfObject2);
            propertyValuesHolderOfKeyframe2.setEvaluator(new TypeEvaluator<PointF>() { // from class: X.0DYj
                @Override // android.animation.TypeEvaluator
                public final PointF evaluate(float f8, PointF pointF, PointF pointF2) {
                    PointF startValue = pointF;
                    PointF endValue = pointF2;
                    Intrinsics.checkNotNullParameter(startValue, "startValue");
                    Intrinsics.checkNotNullParameter(endValue, "endValue");
                    float f9 = endValue.y - startValue.y;
                    float f10 = endValue.x - startValue.x;
                    if (f8 < 0.5f) {
                        float f11 = 2;
                        float f12 = f11 * f8;
                        float f13 = startValue.x;
                        float f14 = 1 - f12;
                        return new PointF((f14 * f14 * f13) + (f11 * f12 * f14 * (f13 - 8)) + (f12 * f12 * f13), startValue.y + (f9 * f8));
                    }
                    double d = (f8 - 0.5d) * 2;
                    float f15 = startValue.x;
                    float f16 = 1 - ((float) d);
                    return new PointF((float) ((f16 * f16 * f15) + (2 * r10 * f16 * (8 + f15)) + (r10 * r10 * f15) + (d * f10)), startValue.y + (f9 * f8));
                }
            });
            float f8 = j3;
            Keyframe keyframeOfFloat6 = Keyframe.ofFloat(250.0f / f8, 1.0f);
            Object value3 = LikeAnimUtil.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            keyframeOfFloat6.setInterpolator((TimeInterpolator) value3);
            Keyframe[] keyframeArr5 = {Keyframe.ofFloat(0.0f, 0.0f), keyframeOfFloat6, Keyframe.ofFloat(1.0f, 1.0f)};
            Keyframe keyframeOfInt4 = Keyframe.ofInt(1.0f, 0);
            keyframeOfInt4.setInterpolator(LikeAnimUtil.LIZ());
            valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(propertyValuesHolderOfKeyframe2, PropertyValuesHolder.ofKeyframe("iconScale", keyframeArr5), PropertyValuesHolder.ofKeyframe("iconAlpha", Keyframe.ofInt(0.0f, c1608970rrY.g), Keyframe.ofInt((j3 - (j3 / 4)) / f8, c1608970rrY.g), keyframeOfInt4));
            valueAnimatorOfPropertyValuesHolder.setDuration(j3);
            valueAnimatorOfPropertyValuesHolder.addUpdateListener(new AUListenerS23S0100100_32(this, j3, 1));
        }
        valueAnimatorOfPropertyValuesHolder.setDuration(j3);
        valueAnimatorOfPropertyValuesHolder.setInterpolator(new LinearInterpolator());
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfPropertyValuesHolder, new AnimatorListenerAdapter() { // from class: X.0rry
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ImageView imageView3 = this.LJ;
                if (imageView3 != null) {
                    C1608970rrY c1608970rrY2 = c1608970rrY;
                    imageView3.setVisibility(0);
                    if (c1608970rrY2.b) {
                        imageView3.setLayerType(2, null);
                    }
                }
                ImageView imageView4 = this.LJFF;
                if (imageView4 != null) {
                    C1608970rrY c1608970rrY3 = c1608970rrY;
                    imageView4.setVisibility(0);
                    if (c1608970rrY3.b) {
                        imageView4.setLayerType(2, null);
                    }
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C635800Opz c635800Opz = new SSettingKey<Boolean>() { // from class: X.0Opz
                    {
                        Boolean bool = Boolean.FALSE;
                    }
                };
                if (c635800Opz.getValue().booleanValue()) {
                    ((LinkedList) c1608970rrY.a).remove(this);
                }
                ImageView imageView3 = this.LJFF;
                if (imageView3 == null) {
                    return;
                }
                if (c1608970rrY.b) {
                    imageView3.setLayerType(0, null);
                }
                if (!c1608970rrY.c.release(imageView3)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c1608970rrY, imageView3);
                }
                ImageView imageView4 = this.LJ;
                if (imageView4 == null) {
                    return;
                }
                if (c1608970rrY.b) {
                    imageView3.setLayerType(0, null);
                }
                if (!c1608970rrY.c.release(imageView4)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c1608970rrY, imageView4);
                }
                if (!c635800Opz.getValue().booleanValue()) {
                    ((LinkedList) c1608970rrY.a).remove(this);
                }
            }
        });
        valueAnimatorOfPropertyValuesHolder.setStartDelay(j2);
        valueAnimatorOfPropertyValuesHolder.start();
        Intrinsics.checkNotNull(valueAnimatorOfPropertyValuesHolder);
        this.LIZLLL = valueAnimatorOfPropertyValuesHolder;
    }
}
