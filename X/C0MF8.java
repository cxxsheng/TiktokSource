package X;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0MF8, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MF8 extends RecyclerView.OnScrollListener {
    public final int[] a;
    public final int[] b;
    public final int c;

    public C0MF8(int i) {
        this.a = new int[i];
        this.b = new int[i];
        this.c = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
        try {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (!(layoutManager instanceof StaggeredGridLayoutManager)) {
                return;
            }
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            staggeredGridLayoutManager.findFirstVisibleItemPositions(this.a);
            if (this.a[0] < this.c) {
                staggeredGridLayoutManager.invalidateSpanAssignments();
            }
            staggeredGridLayoutManager.findLastVisibleItemPositions(this.b);
            if (this.b[0] >= staggeredGridLayoutManager.getItemCount() - this.c) {
                staggeredGridLayoutManager.invalidateSpanAssignments();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.f.fix4", "oscr1sta1cha1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
