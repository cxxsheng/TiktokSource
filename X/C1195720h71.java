package X;

import android.graphics.PointF;
import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.visualsearch.model.BBox;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h71, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1195720h71 {
    public static final C1195710h70 LIZ(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        C1195710h70 c1195710h70 = new C1195710h70();
        c1195710h70.LJI(rectF.left);
        c1195710h70.LJIIIIZZ(rectF.top);
        c1195710h70.LJFF(rectF.right);
        c1195710h70.LJII(rectF.bottom);
        return c1195710h70;
    }

    public static final RectF LJI(C1195710h70 boxDetection) {
        Intrinsics.checkNotNullParameter(boxDetection, "boxDetection");
        return new RectF(boxDetection.LIZJ(), boxDetection.LJ(), boxDetection.LIZIZ(), boxDetection.LIZLLL());
    }

    public static final C1195710h70 LIZIZ(BBox bbox) {
        Intrinsics.checkNotNullParameter(bbox, "bbox");
        C1195710h70 c1195710h70 = new C1195710h70();
        c1195710h70.LJI(bbox.getXmin());
        c1195710h70.LJIIIIZZ(bbox.getYmin());
        c1195710h70.LJFF(bbox.getXmax());
        c1195710h70.LJII(bbox.getYmax());
        return c1195710h70;
    }

    public static final String LIZJ(RectF rectF) {
        if (rectF == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(rectF.left);
        sb.append(',');
        sb.append(rectF.top);
        sb.append(',');
        sb.append(rectF.right);
        sb.append(',');
        sb.append(rectF.bottom);
        return StringBuilderCache.release(sb);
    }

    public static final String LIZLLL(C1195710h70 c1195710h70) {
        if (c1195710h70 == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c1195710h70.LIZJ());
        sb.append(',');
        sb.append(c1195710h70.LJ());
        sb.append(',');
        sb.append(c1195710h70.LIZIZ());
        sb.append(',');
        sb.append(c1195710h70.LIZLLL());
        return StringBuilderCache.release(sb);
    }

    public static final RectF LJ(int i, int i2, PointF center) {
        Intrinsics.checkNotNullParameter(center, "center");
        float f = center.x;
        float f2 = i / 2.0f;
        float f3 = center.y;
        float f4 = i2 / 2.0f;
        return new RectF(f - f2, f3 - f4, f + f2, f3 + f4);
    }

    public static final RectF LJFF(RectF rectF, int i, int i2) {
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        float f = i;
        float f2 = i2;
        return new RectF(rectF.left * f, rectF.top * f2, rectF.right * f, rectF.bottom * f2);
    }

    public static final RectF LJII(RectF oldRect, float f, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(oldRect, "oldRect");
        float f5 = f3 - oldRect.left;
        float f6 = 1;
        float f7 = (f6 - f3) - oldRect.right;
        float f8 = f4 - oldRect.top;
        float f9 = (f6 - f4) - oldRect.bottom;
        if (f < f5) {
            f = f5;
        } else if (f > f7) {
            f = f7;
        }
        if (f2 < f8) {
            f2 = f8;
        } else if (f2 > f9) {
            f2 = f9;
        }
        return new RectF(oldRect.left + f, oldRect.top + f2, oldRect.right + f, oldRect.bottom + f2);
    }

    public static final RectF LJIIIIZZ(RectF oldRect, float f, float f2, int i, float f3, float f4, float f5, float f6) {
        Intrinsics.checkNotNullParameter(oldRect, "oldRect");
        RectF rectF = new RectF(oldRect);
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        float f7 = rectF.right;
                        if (f >= f7 - f3) {
                            f = f7 - f3;
                        }
                        rectF.left = f;
                        float f8 = rectF.top;
                        if (f2 <= f8 + f4) {
                            f2 = f8 + f4;
                        }
                        rectF.bottom = f2;
                    }
                } else {
                    float f9 = rectF.left;
                    if (f <= f9 + f3) {
                        f = f9 + f3;
                    }
                    rectF.right = f;
                    float f10 = rectF.top;
                    if (f2 <= f10 + f4) {
                        f2 = f10 + f4;
                    }
                    rectF.bottom = f2;
                }
            } else {
                float f11 = rectF.left;
                if (f <= f11 + f3) {
                    f = f11 + f3;
                }
                rectF.right = f;
                float f12 = rectF.bottom;
                if (f2 >= f12 - f4) {
                    f2 = f12 - f4;
                }
                rectF.top = f2;
            }
        } else {
            float f13 = rectF.right;
            if (f >= f13 - f3) {
                f = f13 - f3;
            }
            rectF.left = f;
            float f14 = rectF.bottom;
            if (f2 >= f14 - f4) {
                f2 = f14 - f4;
            }
            rectF.top = f2;
        }
        return new RectF(Math.max(f5 + 0.0f, rectF.left), Math.max(0.0f + f6, rectF.top), Math.min(1.0f - f5, rectF.right), Math.min(1.0f - f6, rectF.bottom));
    }
}
