package X;

import android.graphics.Rect;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0NLq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C596670NLq {
    public static final boolean LIZ(Rect recyclerViewRectCache, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(recyclerViewRectCache, "recyclerViewRectCache");
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        if (!rect.intersect(recyclerViewRectCache)) {
            return false;
        }
        if (RangesKt___RangesKt.coerceAtMost(view.getHeight(), recyclerViewRectCache.height()) != RangesKt___RangesKt.coerceAtMost(rect.bottom, recyclerViewRectCache.bottom) - RangesKt___RangesKt.coerceAtLeast(rect.top, recyclerViewRectCache.top)) {
            return false;
        }
        return true;
    }

    public static final boolean LIZIZ(View view, Rect recyclerViewRectCache, float f) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(recyclerViewRectCache, "recyclerViewRectCache");
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        if (rect.intersect(recyclerViewRectCache)) {
            if ((RangesKt___RangesKt.coerceAtMost(rect.bottom, recyclerViewRectCache.bottom) - RangesKt___RangesKt.coerceAtLeast(rect.top, recyclerViewRectCache.top)) / RangesKt___RangesKt.coerceAtMost(view.getHeight(), recyclerViewRectCache.height()) >= fCoerceIn) {
                return true;
            }
            return false;
        }
        return false;
    }
}
