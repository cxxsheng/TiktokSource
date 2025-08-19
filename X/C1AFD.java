package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.fluent2.builder.LogConfig;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AFD, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AFD {
    public static final <VH extends RecyclerView.ViewHolder> void LIZ(RecyclerView.Adapter<VH> adapter, final LogConfig<?> logConfig, final String TAG) {
        Intrinsics.checkNotNullParameter(adapter, "<this>");
        Intrinsics.checkNotNullParameter(TAG, "TAG");
        if (logConfig == null) {
            return;
        }
        adapter.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.1AFE
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                logConfig.LIZ(TAG, "刷新了，触发 notifyDataSetChanged");
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2) {
                LogConfig<?> logConfig2 = logConfig;
                String str = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("有数据变更，触发 notifyItemRangeChanged(positionStart: ");
                sb.append(i);
                sb.append(", itemCount: ");
                sb.append(i2);
                sb.append(')');
                logConfig2.LIZ(str, StringBuilderCache.release(sb));
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i, int i2) {
                LogConfig<?> logConfig2 = logConfig;
                String str = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("有数据插入，触发 notifyItemRangeInserted(positionStart: ");
                sb.append(i);
                sb.append(", itemCount: ");
                sb.append(i2);
                sb.append(')');
                logConfig2.LIZ(str, StringBuilderCache.release(sb));
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeRemoved(int i, int i2) {
                LogConfig<?> logConfig2 = logConfig;
                String str = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("有数据删除，触发 notifyItemRangeRemoved(positionStart: ");
                sb.append(i);
                sb.append(", itemCount: ");
                sb.append(i2);
                sb.append(')');
                logConfig2.LIZ(str, StringBuilderCache.release(sb));
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeMoved(int i, int i2, int i3) {
                LogConfig<?> logConfig2 = logConfig;
                String str = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("有数据移动，触发 notifyItemRangeMoved(fromPosition: ");
                sb.append(i);
                sb.append(", toPosition: ");
                sb.append(i2);
                sb.append(", itemCount: ");
                sb.append(i3);
                sb.append(')');
                logConfig2.LIZ(str, StringBuilderCache.release(sb));
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2, Object obj) {
                LogConfig<?> logConfig2 = logConfig;
                String str = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("有数据变更，触发 notifyItemRangeChanged(positionStart: ");
                sb.append(i);
                sb.append(", itemCount: ");
                sb.append(i2);
                sb.append(", payload: ");
                sb.append(obj);
                sb.append(')');
                logConfig2.LIZ(str, StringBuilderCache.release(sb));
            }
        });
    }
}
