package X;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0X6d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C847440X6d {
    @JvmStatic
    public static Rect LIZ(Rect rect, View view) {
        if (view != null && rect != null) {
            Context context = view.getContext();
            Rect rect2 = new Rect();
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
            int i = iArr[0];
            rect2.left = i;
            rect2.top = iArr[1];
            rect2.right = i + view.getWidth();
            rect2.bottom = rect2.top + view.getHeight();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            Point point = new Point(rect2.centerX(), rect2.centerY());
            if (point.x >= 0 && point.y >= 0) {
                rect2.left = RangesKt___RangesKt.coerceIn(rect2.left - ((int) C2198208cb.LIZIZ(context, rect.left)), 0, point.x);
                rect2.top = RangesKt___RangesKt.coerceIn(rect2.top - ((int) C2198208cb.LIZIZ(context, rect.top)), 0, point.y);
                rect2.right = RangesKt___RangesKt.coerceAtLeast(rect2.right + ((int) C2198208cb.LIZIZ(context, rect.right)), point.x);
                rect2.bottom = RangesKt___RangesKt.coerceAtLeast(rect2.bottom + ((int) C2198208cb.LIZIZ(context, rect.bottom)), point.y);
            }
            return rect2;
        }
        return null;
    }
}
