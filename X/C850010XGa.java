package X;

import Y.ARunnableS356S0100000_20;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import com.bytedance.ies.ezlist.adapter.footer.FooterState;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0XGa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C850010XGa<Key, Value> {
    public final EzListAdapter<Key, Value> LIZ;
    public final C850040XGd LIZIZ;
    public volatile boolean LIZJ;
    public C850070XGg LIZLLL;
    public RecyclerView LJ;

    public final void LIZ(FooterState state) {
        this.LIZLLL.getClass();
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZLLL = new C850070XGg(state);
        if (this.LIZJ) {
            RecyclerView recyclerView = this.LJ;
            if (recyclerView != null && recyclerView.isComputingLayout()) {
                RecyclerView recyclerView2 = this.LJ;
                if (recyclerView2 != null) {
                    TimonTransmit.android_view_View_post(recyclerView2, new ARunnableS356S0100000_20(this, 10));
                    return;
                }
                return;
            }
            EzListAdapter<Key, Value> ezListAdapter = this.LIZ;
            ezListAdapter.notifyItemChanged(ezListAdapter.getItemCount() - 1);
        }
    }

    public C850010XGa(EzListAdapter<Key, Value> adapter, C850040XGd concatConfig) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(concatConfig, "concatConfig");
        this.LIZ = adapter;
        this.LIZIZ = concatConfig;
        this.LIZLLL = new C850070XGg(FooterState.LOAD_STATE_NORMAL);
    }
}
