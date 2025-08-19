package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;

/* renamed from: X.17NB, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17NB extends RecyclerView.OnScrollListener {
    public final String a = "feed_drawer_slide";

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        if (i != 0 && ServiceManager.getService(IPerformanceManager.class) != null) {
            ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).monitorPerformance(this.a);
        }
    }
}
