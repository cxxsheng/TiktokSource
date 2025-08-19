package X;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.monitor.MonitorSceneWrapper;
import com.bytedance.android.ec.core.monitor.fps.FpsMonitorFactory;
import com.bytedance.android.shopping.feed.cardlist.anchor.list.AnchorInflowCardAdapter;
import com.bytedance.jedi.arch.ext.list.DiffableAdapter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DOv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C342700DOv extends AbstractC342710DOw {
    public static final /* synthetic */ int g = 0;
    public final InterfaceC1392405Qh d;
    public final RecyclerView e;
    public final AnchorInflowCardAdapter f;

    @Override // X.AbstractC342710DOw
    public final RecyclerView LIZLLL() {
        return this.e;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(List<? extends Object> list) {
        List<? extends Object> t2 = list;
        Intrinsics.checkNotNullParameter(t2, "t");
        AnchorInflowCardAdapter anchorInflowCardAdapter = this.f;
        anchorInflowCardAdapter.getClass();
        DiffableAdapter.DefaultImpls.submitList(anchorInflowCardAdapter, t2);
    }

    public C342700DOv(C342740DOz host, RecyclerView listView, AnchorInflowCardAdapter adapter) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(listView, "listView");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.d = host;
        this.e = listView;
        this.f = adapter;
        adapter.setShowFooter(false);
        MonitorSceneWrapper monitorSceneWrapper = new MonitorSceneWrapper("ec_inflow_card_list", null);
        FpsMonitorFactory.Companion.getClass();
        FpsMonitorFactory.Companion.LIZJ(monitorSceneWrapper).startRecyclerView(listView);
        di(new C0DP7() { // from class: X.0DOu
            @Override // X.C0DP7
            public final void LIZ() {
            }

            @Override // X.C0DP7
            public final void LIZIZ(int i) {
                LinearLayoutManager linearLayoutManager;
                if (i != 0 && i != 1) {
                    return;
                }
                RecyclerView.LayoutManager layoutManager = this.LIZ.e.getLayoutManager();
                if (!(layoutManager instanceof LinearLayoutManager) || (linearLayoutManager = (LinearLayoutManager) layoutManager) == null) {
                    return;
                }
                C342700DOv c342700DOv = this.LIZ;
                int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                int itemCount = linearLayoutManager.getItemCount();
                if (itemCount <= 2 || (itemCount - 1) - iFindLastVisibleItemPosition > 5) {
                    return;
                }
                c342700DOv.d.fi(null);
            }
        });
    }
}
