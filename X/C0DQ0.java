package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.shopping.anchorv3.matchpurchase.module.CombinationCardModule;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DQ0, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DQ0 extends RecyclerView.Adapter<C0DQ1> {
    public final Fragment a;
    public final boolean b;
    public final AsyncListDiffer<C342820DPh> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.getCurrentList().size();
    }

    public C0DQ0(Fragment fragment, boolean z) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = z;
        this.c = new AsyncListDiffer<>(this, new DiffUtil.ItemCallback<C342820DPh>() { // from class: X.0DPk
            public final Object LIZ = new Object();

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final Object getChangePayload(C342820DPh oldItem, C342820DPh newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return this.LIZ;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(C342820DPh c342820DPh, C342820DPh c342820DPh2) {
                C342820DPh oldItem = c342820DPh;
                C342820DPh newItem = c342820DPh2;
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                if (Intrinsics.areEqual(oldItem, newItem) && oldItem.f1516m == newItem.f1516m) {
                    return true;
                }
                return false;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(C342820DPh c342820DPh, C342820DPh c342820DPh2) {
                C342820DPh oldItem = c342820DPh;
                C342820DPh newItem = c342820DPh2;
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return Intrinsics.areEqual(oldItem.b, newItem.b);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C0DQ1 holder = (C0DQ1) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<C342820DPh> currentList = this.c.getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        C342820DPh c342820DPh = (C342820DPh) CollectionsKt___CollectionsKt.getOrNull(currentList, i);
        if (c342820DPh != null) {
            c342820DPh.o = i;
            holder.a.bind(CombinationCardModule.class, c342820DPh);
        } else {
            holder.getClass();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        View viewInflate;
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = C0DQ1.b;
        Fragment fragment = this.a;
        boolean z = this.b;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        QUIManager qUIManager = new QUIManager();
        if (z) {
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            viewInflate = PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d3481, parent, false);
        } else {
            Context context2 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            viewInflate = PluginResourcesKt.inflate(context2, R.layout.__res_0x7f0d3479, parent, false);
        }
        CombinationCardModule combinationCardModule = new CombinationCardModule(viewInflate);
        Context context3 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        qUIManager.init(combinationCardModule, context3, fragment);
        return new C0DQ1(viewInflate, qUIManager);
    }
}
