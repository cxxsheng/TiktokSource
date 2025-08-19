package X;

import android.graphics.drawable.GradientDrawable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QZ3, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QZ3 {
    public static final float[] LJIIJ = new float[0];
    public Integer LIZ;
    public Integer LIZIZ;
    public int[] LIZJ;
    public Integer LIZLLL;
    public Integer LJ;
    public Integer LJFF;
    public Integer LJI;
    public Float LJII;
    public float[] LJIIIIZZ = LJIIJ;
    public GradientDrawable.Orientation LJIIIZ;

    public final GradientDrawable LIZ() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        Integer num = this.LIZ;
        if (num != null) {
            gradientDrawable.setShape(num.intValue());
        }
        Integer num2 = this.LIZIZ;
        if (num2 != null) {
            gradientDrawable.setColor(num2.intValue());
        }
        int[] iArr = this.LIZJ;
        if (iArr != null) {
            gradientDrawable.setColors(iArr);
        }
        Integer num3 = this.LIZLLL;
        if (num3 != null) {
            int iIntValue = num3.intValue();
            Integer num4 = this.LJ;
            Intrinsics.checkNotNull(num4);
            gradientDrawable.setStroke(num4.intValue(), iIntValue);
        }
        Integer num5 = this.LJFF;
        if (num5 != null) {
            int iIntValue2 = num5.intValue();
            Integer num6 = this.LJI;
            Intrinsics.checkNotNull(num6);
            gradientDrawable.setSize(iIntValue2, num6.intValue());
        }
        Float f = this.LJII;
        if (f != null) {
            gradientDrawable.setCornerRadius(f.floatValue());
        }
        float[] fArr = this.LJIIIIZZ;
        if (fArr != LJIIJ) {
            gradientDrawable.setCornerRadii(fArr);
        }
        GradientDrawable.Orientation orientation = this.LJIIIZ;
        if (orientation != null) {
            gradientDrawable.setOrientation(orientation);
        }
        return gradientDrawable;
    }

    public final void LIZIZ(int i) {
        this.LIZIZ = Integer.valueOf(i);
    }

    public final void LIZJ(float f) {
        this.LJII = Float.valueOf(f);
    }

    public final void LIZLLL(int i) {
        this.LIZ = Integer.valueOf(i);
    }

    public final void LJ(int i, int i2) {
        this.LIZLLL = Integer.valueOf(i);
        this.LJ = Integer.valueOf(i2);
    }
}
