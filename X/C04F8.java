package X;

import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.04F8, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04F8 {
    public static final Integer LIZ(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str.length() <= 6) {
            return null;
        }
        Paint paint = new Paint();
        paint.setTextSize(DimensUtilKt.getDpFloat(12));
        if (z) {
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        }
        Rect rect = new Rect();
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < str.length(); i3++) {
            char cCharAt = str.charAt(i3);
            i++;
            if (19968 <= cCharAt && cCharAt < 40870) {
                i2 += 2;
            } else {
                i2++;
            }
            if (i2 > 10) {
                paint.getTextBounds(str, 0, i, rect);
                return Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(rect.width(), ECDensityUtil.INSTANCE.getDp(60)));
            }
        }
        return null;
    }
}
