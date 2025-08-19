package X;

import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gKD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1165460gKD extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final List<SearchSugEntity> a;
    public InterfaceC1164900gJJ b;
    public String c;
    public String d;
    public String e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    public C1165460gKD(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = new ArrayList();
        this.c = "";
        this.d = "";
        this.e = "";
    }

    public final void LLLLIL(List<? extends SearchSugEntity> list) {
        ((ArrayList) this.a).clear();
        if (list != null && !list.isEmpty()) {
            ((ArrayList) this.a).addAll(list);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = C1165440gKB.e;
        return new C1165440gKB(SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d3046, parent), this.b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        InterfaceC1165450gKC interfaceC1165450gKC;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof InterfaceC1165450gKC) && (interfaceC1165450gKC = (InterfaceC1165450gKC) holder) != null) {
            interfaceC1165450gKC.LLZLLLL((SearchSugEntity) ((ArrayList) this.a).get(i), this.c, this.d, this.e, i);
        }
    }
}
