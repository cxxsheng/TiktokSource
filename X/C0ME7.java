package X;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ME7, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0ME7 {
    public static final void LIZ(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
    }

    public static final void LIZJ(RecyclerView recyclerView) {
        if (recyclerView == null) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            int i = staggeredGridLayoutManager.findFirstVisibleItemPositions(null)[0];
            if (i >= 0 && i < 3) {
                staggeredGridLayoutManager.invalidateSpanAssignments();
            }
        }
    }

    public static final String LIZIZ(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("%.");
        sb.append(2);
        sb.append('f');
        String str = String.format(StringBuilderCache.release(sb), Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
