package X;

import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.ec.hybrid.list.view.ECVirtualLayoutManager;
import com.bytedance.android.ec.vlayout.VirtualLayoutManager;

/* renamed from: X.0NNe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C597070NNe {
    public static final int LIZ(ECHybridListEngine eCHybridListEngine) {
        ECHybridRecyclerView recyclerView;
        VirtualLayoutManager layoutManager = null;
        if (eCHybridListEngine != null && (recyclerView = eCHybridListEngine.getRecyclerView()) != null) {
            layoutManager = recyclerView.getLayoutManager();
        }
        if ((layoutManager instanceof ECVirtualLayoutManager) && layoutManager != null) {
            return layoutManager.findFirstVisibleItemPosition();
        }
        return -1;
    }

    public static final int LIZIZ(ECHybridListEngine eCHybridListEngine) {
        ECHybridRecyclerView recyclerView;
        VirtualLayoutManager layoutManager = null;
        if (eCHybridListEngine != null && (recyclerView = eCHybridListEngine.getRecyclerView()) != null) {
            layoutManager = recyclerView.getLayoutManager();
        }
        if ((layoutManager instanceof ECVirtualLayoutManager) && layoutManager != null) {
            return layoutManager.findLastCompletelyVisibleItemPosition();
        }
        return -1;
    }
}
