package X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TypeConverter;
import android.animation.TypeEvaluator;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FWL, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FWL {
    public static final Matrix LIZ(Rect fromRect, int i, int i2, Rect rect, C0QYW listItemScaleType) {
        int iWidth;
        int iHeight;
        boolean z;
        boolean z2;
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(fromRect, "fromRect");
        Intrinsics.checkNotNullParameter(listItemScaleType, "listItemScaleType");
        if (rect != null) {
            iWidth = rect.width();
            iHeight = rect.height();
        } else {
            iWidth = 0;
            iHeight = 0;
        }
        if (i != 0 && i2 != 0) {
            z = false;
        } else {
            z = true;
        }
        if (iWidth != 0 && iHeight != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z && !z2 && iHeight / iWidth < i2 / i) {
            f = i;
            f2 = iWidth;
        } else {
            f = i2;
            f2 = iHeight;
        }
        float f3 = f / f2;
        RectF rectF = new RectF(0.0f, 0.0f, iWidth, iHeight);
        Matrix matrix = new Matrix();
        matrix.setScale(f3, f3, iWidth / 2, iHeight / 2);
        matrix.postTranslate((i - iWidth) / 2, (i2 - iHeight) / 2);
        matrix.mapRect(rectF, rectF);
        return listItemScaleType.LIZ(fromRect, rectF);
    }

    public static final AnimatorSet LIZIZ(Matrix startMatrix, Matrix endMatrix, Rect rect, C0QYP animationConfiguration, Function1<? super Matrix, Unit> callback) {
        RectF rectF;
        Intrinsics.checkNotNullParameter(startMatrix, "startMatrix");
        Intrinsics.checkNotNullParameter(endMatrix, "endMatrix");
        Intrinsics.checkNotNullParameter(animationConfiguration, "animationConfiguration");
        Intrinsics.checkNotNullParameter(callback, "callback");
        float[] fArr = new float[9];
        startMatrix.getValues(fArr);
        float[] fArr2 = new float[9];
        endMatrix.getValues(fArr2);
        C1FWP c1fwp = new C1FWP(rect, fArr, callback);
        final float[] fArr3 = new float[9];
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(c1fwp, PropertyValuesHolder.ofObject(C1FWN.LIZ, new TypeEvaluator<float[]>(fArr3) { // from class: X.0WnI
            public final float[] LIZ;

            {
                Intrinsics.checkNotNullParameter(fArr3, "mArray");
                this.LIZ = fArr3;
            }

            @Override // android.animation.TypeEvaluator
            public final float[] evaluate(float f, float[] fArr4, float[] fArr5) {
                float[] startValue = fArr4;
                float[] endValue = fArr5;
                Intrinsics.checkNotNullParameter(startValue, "startValue");
                Intrinsics.checkNotNullParameter(endValue, "endValue");
                float[] fArr6 = this.LIZ;
                int length = fArr6.length;
                for (int i = 0; i < length; i++) {
                    float f2 = startValue[i];
                    fArr6[i] = f2 + ((endValue[i] - f2) * f);
                }
                return fArr6;
            }
        }, fArr, fArr2));
        objectAnimatorOfPropertyValuesHolder.setDuration(animationConfiguration.LJFF);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(animationConfiguration.LIZIZ);
        C0QYQ c0qyq = animationConfiguration.LJIIIIZZ;
        if (rect != null) {
            rectF = new RectF(rect);
        } else {
            rectF = null;
        }
        RectF rectF2 = new RectF(rectF);
        RectF rectF3 = new RectF();
        RectF rectF4 = new RectF();
        startMatrix.mapRect(rectF3, rectF2);
        endMatrix.mapRect(rectF4, rectF2);
        float fCenterX = rectF3.centerX();
        float fCenterY = rectF3.centerY();
        float fCenterX2 = rectF4.centerX();
        float fCenterY2 = rectF4.centerY();
        c0qyq.getClass();
        Path path = new Path();
        path.moveTo(fCenterX, fCenterY);
        path.lineTo(fCenterX2, fCenterY2);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(c1fwp, PropertyValuesHolder.ofObject(C1FWN.LIZIZ, (TypeConverter) null, path));
        objectAnimatorOfPropertyValuesHolder2.setDuration(animationConfiguration.LJ);
        objectAnimatorOfPropertyValuesHolder2.setInterpolator(animationConfiguration.LIZ);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfPropertyValuesHolder, objectAnimatorOfPropertyValuesHolder2);
        return animatorSet;
    }
}
