package X;

import android.graphics.Camera;
import android.graphics.Matrix;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X5f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C847200X5f extends Animation {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final byte f = 1;
    public final boolean g = true;
    public final Function1<Float, Unit> h = null;
    public Camera i;

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation t2) {
        Matrix matrix;
        Intrinsics.checkNotNullParameter(t2, "t");
        float f2 = this.a;
        float f3 = f2 + ((this.b - f2) * f);
        float f4 = this.c;
        float f5 = this.d;
        Camera camera = this.i;
        if (camera == null || (matrix = t2.getMatrix()) == null) {
            return;
        }
        camera.save();
        if (this.g) {
            camera.translate(0.0f, 0.0f, this.e * f);
        } else {
            camera.translate(0.0f, 0.0f, this.e * (1.0f - f));
        }
        byte b = this.f;
        if (b == 0) {
            camera.rotateX(f3);
        } else if (1 == b) {
            camera.rotateY(f3);
        } else {
            camera.rotateZ(f3);
        }
        camera.getMatrix(matrix);
        camera.restore();
        Function1<Float, Unit> function1 = this.h;
        if (function1 != null) {
            function1.invoke(Float.valueOf(f));
        }
        float f6 = 90;
        matrix.setScale(Math.abs((f6 - f3) / f6), 1.0f);
        matrix.preTranslate(-f4, -f5);
        matrix.postTranslate(f4, f5);
    }

    @Override // android.view.animation.Animation
    public final void initialize(int i, int i2, int i3, int i4) {
        super.initialize(i, i2, i3, i4);
        this.i = new Camera();
    }

    public C847200X5f(float f, float f2, float f3, float f4, float f5) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
    }
}
