package X;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0zja, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1911550zja {
    public final RecyclerView.LayoutManager LIZ;

    public C1911550zja(RecyclerView.LayoutManager layoutManager) {
        this.LIZ = layoutManager;
    }

    public final void LIZ(int i, int i2) {
        RecyclerView.LayoutManager layoutManager = this.LIZ;
        if (layoutManager != null) {
            if (layoutManager instanceof LinearLayoutManager) {
                ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(i, i2);
            } else if (layoutManager instanceof StaggeredGridLayoutManager) {
                ((StaggeredGridLayoutManager) layoutManager).scrollToPositionWithOffset(i, i2);
            }
        }
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("执行handleScrollToPositionWithOffset， position = ");
        sb.append(i);
        sb.append(", offset = ");
        sb.append(i2);
        c1916390zrO.d("DitoScrollHelper", StringBuilderCache.release(sb));
    }
}
