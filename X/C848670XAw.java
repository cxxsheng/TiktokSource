package X;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Range;
import android.view.View;
import com.GlobalProxyLancet;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0XAw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C848670XAw {
    public static final int[] LIZ = new int[2];
    public static final float[] LIZIZ = new float[2];
    public static final Matrix LIZJ = new Matrix();

    public static float LIZJ(Pair pair, Pair pair2) {
        boolean z;
        int iIntValue;
        int iIntValue2;
        Object first = pair.getFirst();
        if (((Number) first).intValue() > ((Number) pair2.getFirst()).intValue()) {
            z = true;
        } else {
            z = false;
        }
        Object obj = null;
        if (!z) {
            first = null;
        }
        Integer num = (Integer) first;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = ((Number) pair2.getFirst()).intValue();
        }
        Object second = pair.getSecond();
        if (((Number) second).intValue() < ((Number) pair2.getSecond()).intValue()) {
            obj = second;
        }
        Integer num2 = (Integer) obj;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = ((Number) pair2.getSecond()).intValue();
        }
        return (iIntValue2 - iIntValue) / (((Number) pair.getSecond()).intValue() - ((Number) pair.getFirst()).intValue());
    }

    public static Range LIZLLL(Pair pair, Pair pair2) {
        float fIntValue;
        int iIntValue = ((Number) pair2.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        float fIntValue2 = 0.0f;
        Float fValueOf = Float.valueOf(0.0f);
        if (iIntValue >= iIntValue2) {
            return new Range(fValueOf, fValueOf);
        }
        if (((Number) pair2.getSecond()).intValue() <= ((Number) pair.getFirst()).intValue()) {
            return new Range(fValueOf, fValueOf);
        }
        float fIntValue3 = ((Number) pair.getSecond()).intValue() - ((Number) pair.getFirst()).intValue();
        if (((Number) pair.getFirst()).intValue() < ((Number) pair2.getFirst()).intValue()) {
            fIntValue2 = (((Number) pair2.getFirst()).intValue() - ((Number) pair.getFirst()).intValue()) / fIntValue3;
        }
        if (((Number) pair.getSecond()).intValue() <= ((Number) pair2.getSecond()).intValue()) {
            fIntValue = 1.0f;
        } else {
            fIntValue = (fIntValue3 - (((Number) pair.getSecond()).intValue() - ((Number) pair2.getSecond()).intValue())) / fIntValue3;
        }
        return new Range(Float.valueOf(Math.min(fIntValue2, fIntValue)), Float.valueOf(Math.max(fIntValue2, fIntValue)));
    }

    public static void LIZIZ(View view, Rect rect, boolean z) {
        float[] fArr;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(rect, "rect");
        int[] iArr = LIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        if (z) {
            int i = 0;
            int i2 = 0;
            while (true) {
                fArr = LIZIZ;
                if (i >= 2) {
                    break;
                }
                fArr[i2] = iArr[i];
                i++;
                i2++;
            }
            View view2 = view;
            do {
                Matrix matrixCom_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix(view2);
                Object parent = view2.getParent();
                if (parent instanceof View) {
                    view2 = (View) parent;
                } else {
                    view2 = null;
                }
                Matrix matrix = LIZJ;
                if (matrixCom_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix.invert(matrix)) {
                    matrix.mapPoints(fArr);
                }
            } while (view2 != null);
            int i3 = 0;
            int i4 = 0;
            do {
                iArr[i4] = (int) fArr[i3];
                i3++;
                i4++;
            } while (i3 < 2);
        }
        int i5 = iArr[0];
        rect.set(i5, iArr[1], view.getWidth() + i5, iArr[1] + view.getHeight());
    }

    public static float LJ(Rect parentRect, int i, Rect childRect) {
        Intrinsics.checkNotNullParameter(parentRect, "parentRect");
        Intrinsics.checkNotNullParameter(childRect, "childRect");
        if (i == 0) {
            return LIZJ(TuplesKt.to(Integer.valueOf(childRect.left), Integer.valueOf(childRect.right)), TuplesKt.to(Integer.valueOf(parentRect.left), Integer.valueOf(parentRect.right)));
        }
        return LIZJ(TuplesKt.to(Integer.valueOf(childRect.top), Integer.valueOf(childRect.bottom)), TuplesKt.to(Integer.valueOf(parentRect.top), Integer.valueOf(parentRect.bottom)));
    }

    public static void LIZ(Rect rect, float f, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        int iWidth = rect.width();
        int iHeight = rect.height();
        int i = rect.left;
        int i2 = rect.top;
        float f5 = i;
        float f6 = iWidth;
        rect.left = MathKt__MathJVMKt.roundToInt((f * f6) + f5);
        float f7 = i2;
        float f8 = iHeight;
        rect.top = MathKt__MathJVMKt.roundToInt((f2 * f8) + f7);
        rect.right = MathKt__MathJVMKt.roundToInt(f5 + (f3 * f6));
        rect.bottom = MathKt__MathJVMKt.roundToInt(f7 + (f4 * f8));
    }
}
