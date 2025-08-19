package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0hcS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1215210hcS {
    public static final int LIZ(LinearLayoutManager linearLayoutManager, RecyclerView rvPercentage, int i, boolean z) {
        Intrinsics.checkNotNullParameter(linearLayoutManager, "<this>");
        Intrinsics.checkNotNullParameter(rvPercentage, "rvPercentage");
        return LIZIZ(linearLayoutManager, rvPercentage, i, new IntRange(linearLayoutManager.findFirstVisibleItemPosition(), linearLayoutManager.findLastVisibleItemPosition()), z);
    }

    public static final int LIZJ(LinearLayoutManager linearLayoutManager, RecyclerView rvPercentage, int i, boolean z) {
        Intrinsics.checkNotNullParameter(linearLayoutManager, "<this>");
        Intrinsics.checkNotNullParameter(rvPercentage, "rvPercentage");
        return LIZIZ(linearLayoutManager, rvPercentage, i, RangesKt___RangesKt.downTo(linearLayoutManager.findLastVisibleItemPosition(), linearLayoutManager.findFirstVisibleItemPosition()), z);
    }

    public static final int LIZIZ(LinearLayoutManager layoutManager, RecyclerView rvPercentage, int i, IntProgression range, boolean z) {
        int height;
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(rvPercentage, "rvPercentage");
        Intrinsics.checkNotNullParameter(range, "range");
        Rect rect = new Rect();
        rvPercentage.getGlobalVisibleRect(rect);
        Iterator<Integer> it = range.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            Rect rect2 = new Rect();
            View viewFindViewByPosition = layoutManager.findViewByPosition(iIntValue);
            if (viewFindViewByPosition != null) {
                viewFindViewByPosition.getGlobalVisibleRect(rect2);
                int i2 = 100;
                if (!z || rect2.height() >= (viewFindViewByPosition.getHeight() * i) / 100) {
                    int i3 = rect2.bottom;
                    int i4 = rect.bottom;
                    if (i3 >= i4) {
                        height = ((i4 - rect2.top) * 100) / viewFindViewByPosition.getHeight();
                    } else {
                        height = ((i3 - rect.top) * 100) / viewFindViewByPosition.getHeight();
                    }
                    if (height <= 100) {
                        i2 = height;
                    }
                    if (i2 > i) {
                        return iIntValue;
                    }
                }
            }
        }
        return -1;
    }
}
