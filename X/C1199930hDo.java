package X;

import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hDo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1199930hDo {
    public final C1199990hDu LIZ = new C1199990hDu();
    public final C1199990hDu LIZIZ = new C1199990hDu();
    public final C1199990hDu LIZJ = new C1199990hDu();
    public final C1199990hDu LIZLLL = new C1199990hDu();

    public final float LIZJ(C1199990hDu originEdge, RectF imageRect) {
        Intrinsics.checkNotNullParameter(originEdge, "originEdge");
        Intrinsics.checkNotNullParameter(imageRect, "imageRect");
        float f = originEdge.LIZ;
        if (Intrinsics.areEqual(originEdge, this.LIZ)) {
            originEdge.LIZ = imageRect.left;
        } else if (Intrinsics.areEqual(originEdge, this.LIZIZ)) {
            originEdge.LIZ = imageRect.top;
        } else if (Intrinsics.areEqual(originEdge, this.LIZJ)) {
            originEdge.LIZ = imageRect.right;
        } else if (Intrinsics.areEqual(originEdge, this.LIZLLL)) {
            originEdge.LIZ = imageRect.bottom;
        }
        return originEdge.LIZ - f;
    }

    public final boolean LIZIZ(C1199990hDu originEdge, RectF rect, float f) {
        Intrinsics.checkNotNullParameter(originEdge, "originEdge");
        Intrinsics.checkNotNullParameter(rect, "rect");
        if (Intrinsics.areEqual(originEdge, this.LIZ)) {
            if (originEdge.LIZ - rect.left < f) {
                return true;
            }
            return false;
        }
        if (Intrinsics.areEqual(originEdge, this.LIZIZ)) {
            if (originEdge.LIZ - rect.top < f) {
                return true;
            }
            return false;
        }
        if (Intrinsics.areEqual(originEdge, this.LIZJ)) {
            if (rect.right - originEdge.LIZ < f) {
                return true;
            }
            return false;
        }
        if (rect.bottom - originEdge.LIZ < f) {
            return true;
        }
        return false;
    }

    public final void LIZ(C1199990hDu originEdge, float f, float f2, RectF imageRect, float f3) {
        Intrinsics.checkNotNullParameter(originEdge, "originEdge");
        Intrinsics.checkNotNullParameter(imageRect, "imageRect");
        float f4 = Float.POSITIVE_INFINITY;
        if (Intrinsics.areEqual(originEdge, this.LIZ)) {
            float fMin = imageRect.left;
            if (f - fMin >= f3) {
                float f5 = this.LIZJ.LIZ;
                float f6 = C1199990hDu.LIZIZ;
                float f7 = f5 - f6;
                if (f < f7) {
                    f7 = Float.POSITIVE_INFINITY;
                }
                if ((f5 - f) / 1.0f <= f6) {
                    f4 = f5 - (f6 * 1.0f);
                }
                fMin = Math.min(f, Math.min(f7, f4));
            }
            originEdge.LIZ = fMin;
            return;
        }
        if (Intrinsics.areEqual(originEdge, this.LIZIZ)) {
            float fMin2 = imageRect.top;
            if (f2 - fMin2 >= f3) {
                float f8 = this.LIZLLL.LIZ;
                float f9 = C1199990hDu.LIZIZ;
                float f10 = f8 - f9;
                if (f2 < f10) {
                    f10 = Float.POSITIVE_INFINITY;
                }
                if ((f8 - f2) * 1.0f <= f9) {
                    f4 = f8 - (f9 / 1.0f);
                }
                fMin2 = Math.min(f2, Math.min(f10, f4));
            }
            originEdge.LIZ = fMin2;
            return;
        }
        float f11 = Float.NEGATIVE_INFINITY;
        if (Intrinsics.areEqual(originEdge, this.LIZJ)) {
            float fMax = imageRect.right;
            if (fMax - f >= f3) {
                float f12 = this.LIZ.LIZ;
                float f13 = C1199990hDu.LIZIZ;
                float f14 = f13 + f12;
                if (f > f14) {
                    f14 = Float.NEGATIVE_INFINITY;
                }
                if ((f - f12) / 1.0f <= f13) {
                    f11 = f12 + (f13 * 1.0f);
                }
                fMax = Math.max(f, Math.max(f14, f11));
            }
            originEdge.LIZ = fMax;
            return;
        }
        if (!Intrinsics.areEqual(originEdge, this.LIZLLL)) {
            return;
        }
        float fMax2 = imageRect.bottom;
        if (fMax2 - f2 >= f3) {
            float f15 = this.LIZIZ.LIZ;
            float f16 = C1199990hDu.LIZIZ;
            float f17 = f16 + f15;
            if (f2 > f17) {
                f17 = Float.NEGATIVE_INFINITY;
            }
            if ((f2 - f15) * 1.0f <= f16) {
                f11 = f15 + (f16 / 1.0f);
            }
            fMax2 = Math.max(f2, Math.max(f11, f17));
        }
        originEdge.LIZ = fMax2;
    }
}
