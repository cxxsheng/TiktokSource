package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0diO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1065130diO extends RecyclerView.Adapter<C1065140diP> {
    public final List<QUIModule> a;
    public final Context b;
    public final C1069070dok c;

    public void LLLLIL(C1065140diP holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        LLLLIL((C1065140diP) viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLJI, reason: merged with bridge method [inline-methods] */
    public C1065140diP onCreateViewHolder(int i, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        QUIManager qUIManager = new QUIManager();
        qUIManager.init(this.a.get(i), this.b, true);
        qUIManager.bind(this.a.get(i).getClass(), this.c);
        return new C1065140diP(qUIManager);
    }

    public C1065130diO(List<QUIModule> list, Context context, C1069070dok model) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        this.a = list;
        this.b = context;
        this.c = model;
    }
}
