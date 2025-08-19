package X;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.ImageView;
import com.ss.android.ugc.aweme.infoSticker.customsticker.crop.CropOverlayView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AQp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class AnimationAnimationListenerC2183441AQp extends Animation implements Animation.AnimationListener {
    public final ImageView a;
    public final CropOverlayView b;
    public final float[] c;
    public final float[] d;
    public final RectF e;
    public final RectF f;
    public final float[] g;
    public final float[] h;

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.a.clearAnimation();
    }

    public AnimationAnimationListenerC2183441AQp(ImageView imageView, CropOverlayView cropOverlayView) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(cropOverlayView, "cropOverlayView");
        this.a = imageView;
        this.b = cropOverlayView;
        this.c = new float[8];
        this.d = new float[8];
        this.e = new RectF();
        this.f = new RectF();
        this.g = new float[9];
        this.h = new float[9];
        setDuration(200L);
        setFillAfter(true);
        setInterpolator(new AccelerateDecelerateInterpolator());
        setAnimationListener(this);
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        RectF rectF = new RectF();
        RectF rectF2 = this.e;
        float f2 = rectF2.left;
        RectF rectF3 = this.f;
        rectF.left = f2 + ((rectF3.left - f2) * f);
        float f3 = rectF2.top;
        rectF.top = f3 + ((rectF3.top - f3) * f);
        float f4 = rectF2.right;
        rectF.right = f4 + ((rectF3.right - f4) * f);
        float f5 = rectF2.bottom;
        rectF.bottom = f5 + ((rectF3.bottom - f5) * f);
        float[] fArr = new float[8];
        int i = 0;
        int i2 = 0;
        do {
            float f6 = this.c[i2];
            fArr[i2] = f6 + ((this.d[i2] - f6) * f);
            i2++;
        } while (i2 < 8);
        CropOverlayView cropOverlayView = this.b;
        cropOverlayView.setCropWindowRect(rectF);
        cropOverlayView.LJ(this.a.getWidth(), fArr, this.a.getHeight());
        cropOverlayView.invalidate();
        float[] fArr2 = new float[9];
        do {
            float f7 = this.g[i];
            fArr2[i] = f7 + ((this.h[i] - f7) * f);
            i++;
        } while (i < 9);
        ImageView imageView = this.a;
        imageView.getImageMatrix().setValues(fArr2);
        imageView.invalidate();
    }

    public final void LIZ(float[] boundPoints, Matrix imageMatrix, RectF cropWindowRect) {
        Intrinsics.checkNotNullParameter(boundPoints, "boundPoints");
        Intrinsics.checkNotNullParameter(imageMatrix, "imageMatrix");
        Intrinsics.checkNotNullParameter(cropWindowRect, "cropWindowRect");
        System.arraycopy(boundPoints, 0, this.d, 0, 8);
        this.f.set(cropWindowRect);
        imageMatrix.getValues(this.h);
    }

    public final void LIZIZ(float[] boundPoints, Matrix imageMatrix, RectF cropWindowRect) {
        Intrinsics.checkNotNullParameter(boundPoints, "boundPoints");
        Intrinsics.checkNotNullParameter(imageMatrix, "imageMatrix");
        Intrinsics.checkNotNullParameter(cropWindowRect, "cropWindowRect");
        reset();
        System.arraycopy(boundPoints, 0, this.c, 0, 8);
        this.e.set(cropWindowRect);
        imageMatrix.getValues(this.g);
    }
}
