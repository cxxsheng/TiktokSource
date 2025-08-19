package X;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0zPb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1899160zPb {
    public static final Rect LIZ = new Rect();
    public static final RectF LIZIZ = new RectF();
    public static final RectF LIZJ = new RectF();
    public static final float[] LIZLLL = new float[6];
    public static final float[] LJ = new float[6];

    public static float LIZIZ(float[] points) {
        Intrinsics.checkNotNullParameter(points, "points");
        return Math.max(Math.max(Math.max(points[1], points[3]), points[5]), points[7]);
    }

    public static float LIZJ(float[] points) {
        Intrinsics.checkNotNullParameter(points, "points");
        return (LJI(points) + LJFF(points)) / 2.0f;
    }

    public static float LIZLLL(float[] points) {
        Intrinsics.checkNotNullParameter(points, "points");
        return (LIZIZ(points) + LJII(points)) / 2.0f;
    }

    public static float LJFF(float[] points) {
        Intrinsics.checkNotNullParameter(points, "points");
        return Math.min(Math.min(Math.min(points[0], points[2]), points[4]), points[6]);
    }

    public static float LJI(float[] points) {
        Intrinsics.checkNotNullParameter(points, "points");
        return Math.max(Math.max(Math.max(points[0], points[2]), points[4]), points[6]);
    }

    public static float LJII(float[] points) {
        Intrinsics.checkNotNullParameter(points, "points");
        return Math.min(Math.min(Math.min(points[1], points[3]), points[5]), points[7]);
    }

    public static Rect LJ(int i, float[] points, int i2) {
        Intrinsics.checkNotNullParameter(points, "points");
        return new Rect(MathKt__MathJVMKt.roundToInt(Math.max(0.0f, LJFF(points))), MathKt__MathJVMKt.roundToInt(Math.max(0.0f, LJII(points))), MathKt__MathJVMKt.roundToInt(Math.min(i, LJI(points))), MathKt__MathJVMKt.roundToInt(Math.min(i2, LIZIZ(points))));
    }

    public static Bitmap LIZ(Bitmap bitmap, float[] fArr, int i, float f, boolean z, boolean z2) {
        float f2;
        Bitmap bitmapCopy;
        int i2;
        int iAbs;
        int iAbs2;
        int iAbs3;
        Rect rectLJ = LJ(bitmap.getWidth(), fArr, bitmap.getHeight());
        Matrix matrix = new Matrix();
        matrix.setRotate(i, bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
        if (z) {
            f2 = -f;
        } else {
            f2 = f;
        }
        if (z2) {
            f = -f;
        }
        matrix.postScale(f2, f);
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cropBitmapObjectWithScale: rect.width()=");
        sb.append(rectLJ.width());
        sb.append(" || rect.height()=");
        sb.append(rectLJ.height());
        C1G59.LIZJ(c1776250wDM, StringBuilderCache.release(sb));
        if (rectLJ.width() > 0 && rectLJ.height() > 0) {
            bitmapCopy = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, rectLJ.left, rectLJ.top, rectLJ.width(), rectLJ.height(), matrix, true);
        } else {
            bitmapCopy = bitmap;
        }
        int iAbs4 = 0;
        if (Intrinsics.areEqual(bitmapCopy, bitmap)) {
            bitmapCopy = bitmap.copy(bitmap.getConfig(), false);
        }
        if (i % 90 != 0) {
            double radians = Math.toRadians(i);
            if (i < 90 || (181 <= i && i < 270)) {
                i2 = rectLJ.left;
            } else {
                i2 = rectLJ.right;
            }
            int i3 = 0;
            while (true) {
                if (i3 < fArr.length) {
                    float f3 = fArr[i3];
                    if (f3 >= i2 - 1 && f3 <= i2 + 1) {
                        int i4 = i3 + 1;
                        iAbs = (int) Math.abs(Math.sin(radians) * (rectLJ.bottom - fArr[i4]));
                        iAbs3 = (int) Math.abs(Math.cos(radians) * (fArr[i4] - rectLJ.top));
                        iAbs4 = (int) Math.abs((fArr[i4] - rectLJ.top) / Math.sin(radians));
                        iAbs2 = (int) Math.abs((rectLJ.bottom - fArr[i4]) / Math.cos(radians));
                        break;
                    }
                    i3 += 2;
                } else {
                    iAbs = 0;
                    iAbs2 = 0;
                    iAbs3 = 0;
                    break;
                }
            }
            rectLJ.set(iAbs, iAbs3, iAbs4 + iAbs, iAbs2 + iAbs3);
            Intrinsics.checkNotNull(bitmapCopy);
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCopy, rectLJ.left, rectLJ.top, rectLJ.width(), rectLJ.height());
            if (!Intrinsics.areEqual(bitmapCopy, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap) && bitmapCopy != null) {
                bitmapCopy.recycle();
            }
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
        return bitmapCopy;
    }
}
