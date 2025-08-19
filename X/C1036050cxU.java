package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cxU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1036050cxU extends RecyclerView.Adapter<C1036060cxV> {
    public final List<QUIModule> a;
    public final Context b;
    public final SharePanelModel c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final QUIManager qUIManager = new QUIManager();
        qUIManager.init(this.a.get(i), this.b, true);
        qUIManager.bind(this.a.get(i).getClass(), this.c);
        return new RecyclerView.ViewHolder(qUIManager) { // from class: X.0cxV
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(qUIManager.rootView());
                Intrinsics.checkNotNullParameter(qUIManager, "uiManager");
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1036050cxU(List<? extends QUIModule> list, Context context, SharePanelModel model) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        this.a = list;
        this.b = context;
        this.c = model;
    }
}
