package X;

import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.fluent2.adapter.UIStatusData;
import com.bytedance.ies.fluent2.builder.LogConfig;
import com.bytedance.ies.fluent2.cache.ListCache;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AEW, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AEW<Item> extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final LifecycleOwner a;
    public final InterfaceC2180411AEy<Item> b;
    public final C2180391AEw<Item, ?, ?> c;
    public final InterfaceC2180211AEe<Item, RecyclerView.ViewHolder> d;
    public C1ADX e;
    public final C1AFA f;
    public final ArrayList<UIStatusData> g;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return -4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.g.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.f.LIZJ(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final boolean onFailedToRecycleView(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        return this.d.LJII(holder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.d.LJFF(holder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.d.LJI(holder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.d.onViewRecycled(holder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C1AFA c1afa = this.f;
        c1afa.getClass();
        c1afa.LIZJ = recyclerView;
        if (!c1afa.LIZLLL) {
            c1afa.LIZ(recyclerView);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return this.d.LJIIIIZZ(parent, this.c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.d.LIZ(holder, this.e, this.c);
        this.f.LIZIZ(i, holder);
    }

    public C1AEW(LifecycleOwner lifecycleOwner, LogConfig logConfig, ListCache cache, C1AE8 fluentUIConfig, C2180391AEw manager) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(fluentUIConfig, "fluentUIConfig");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.a = lifecycleOwner;
        this.b = cache;
        this.c = manager;
        InterfaceC2180211AEe<Item, ?> interfaceC2180211AEe = fluentUIConfig.LJI;
        Intrinsics.checkNotNull(interfaceC2180211AEe);
        this.d = interfaceC2180211AEe;
        this.f = new C1AFA(fluentUIConfig, cache);
        ArrayList<UIStatusData> arrayList = new ArrayList<>();
        this.g = arrayList;
        C1AFJ<C1AFH> c1afj = cache.LJFF;
        Executor executor = C1AE2.LIZIZ;
        c1afj.LIZLLL(executor).LJFF(lifecycleOwner, new C1AFQ() { // from class: X.1AEX
            @Override // X.C1AFQ
            public final void update(Object obj) {
                C1AEW this$0 = this.LIZ;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (this$0.b.size() == 0) {
                    if (this$0.g.size() > 0) {
                        this$0.g.clear();
                        this$0.notifyItemRangeRemoved(0, 1);
                        return;
                    }
                    return;
                }
                if (!this$0.g.isEmpty()) {
                    return;
                }
                this$0.g.add(UIStatusData.APPEND);
                this$0.notifyItemRangeInserted(0, 1);
            }
        });
        this.e = manager.LJIIIIZZ().LIZ();
        manager.LJIIIIZZ().LIZLLL(executor).LJFF(lifecycleOwner, new C1AFQ() { // from class: X.1AEY
            @Override // X.C1AFQ
            public final void update(Object obj) {
                C1AEW this$0 = this.LIZ;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.e = (C1ADX) obj;
                if (this$0.g.size() > 0) {
                    this$0.notifyItemRangeChanged(0, 1);
                }
            }
        });
        if (logConfig != null) {
            C1AFD.LIZ(this, logConfig, "FluentFooterAdapter");
        }
        if (cache.size() > 0 && arrayList.isEmpty()) {
            arrayList.add(UIStatusData.APPEND);
        }
    }
}
