package X;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.feed.cocreate.panel.CoCreatorPanel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19cY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21619919cY extends RecyclerView.Adapter<C21620219cb> {
    public final C21620019cZ a;
    public final /* synthetic */ InterfaceC21620419cd b;
    public final /* synthetic */ CoCreatorPanel c;
    public final /* synthetic */ boolean d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.LIZIZ.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.c.LIZIZ.get(i).LIZ;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C21620219cb holder = (C21620219cb) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.h2(this.c.LIZIZ.get(i), this.d);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        InterfaceC21620419cd interfaceC21620419cd = this.b;
        LayoutInflater layoutInflater = this.c.LIZJ;
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "access$getInflate$p(...)");
        return interfaceC21620419cd.LIZIZ(i, layoutInflater, parent);
    }

    public C21619919cY(List list, C21619219cR c21619219cR, CoCreatorPanel coCreatorPanel, boolean z) {
        this.b = c21619219cR;
        this.c = coCreatorPanel;
        this.d = z;
        this.a = new C21620019cZ(list);
    }
}
