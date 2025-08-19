package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;

/* renamed from: X.1AUe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2184371AUe {
    public static final RuntimeException LIZ(PostAwemeAdapter postAwemeAdapter, RecyclerView.State state) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("adapterItemCount =[");
        sb.append(postAwemeAdapter.getItemCount());
        sb.append("],stateItemCount=[");
        sb.append(state.getItemCount());
        sb.append("],label=[");
        sb.append(postAwemeAdapter);
        sb.append("],state=[");
        sb.append(state);
        sb.append(']');
        return new RuntimeException(StringBuilderCache.release(sb));
    }
}
