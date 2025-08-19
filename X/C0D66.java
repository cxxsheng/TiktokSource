package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.DiffUtil;
import com.bytedance.jedi.arch.ext.list.DiffableAdapter;
import com.bytedance.jedi.arch.ext.list.differ.JediAsyncListDiffer;
import com.bytedance.jedi.arch.ext.list.differ.JediDifferConfig;
import com.bytedance.jedi.arch.ext.list.differ.JediDifferConfigKt;
import com.bytedance.jedi.arch.ext.list.differ.JediListPrefetcher;
import com.bytedance.jedi.ext.adapter.JediListUpdateCallback;
import com.bytedance.jedi.ext.adapter.JediViewHolder;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D66, reason: invalid class name */
/* loaded from: classes53.dex */
public abstract class C0D66<T> extends C0DW2<JediViewHolder> implements DiffableAdapter<T> {
    public final JediAsyncListDiffer<T> s;

    @Override // com.bytedance.jedi.arch.ext.list.DiffableAdapter
    public final JediAsyncListDiffer<T> getMDiffer() {
        return this.s;
    }

    @Override // com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return this.s.getItemCount();
    }

    @Override // com.bytedance.jedi.arch.ext.list.DiffableAdapter
    public final List<T> getCurrentList() {
        return DiffableAdapter.DefaultImpls.getCurrentList(this);
    }

    @Override // X.AbstractC342630DOo, com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return super.getItemCount();
    }

    @Override // com.bytedance.jedi.arch.ext.list.DiffableAdapter
    public final void submitList(List<? extends T> list) {
        DiffableAdapter.DefaultImpls.submitList(this, list);
    }

    @Override // com.bytedance.jedi.arch.ext.list.DiffableAdapter
    public final void submitList(List<? extends T> list, Function0<Unit> function0) {
        DiffableAdapter.DefaultImpls.submitList(this, list, function0);
    }

    @Override // com.bytedance.jedi.arch.ext.list.DiffableAdapter
    public final T getItem(int i, boolean z) {
        return (T) DiffableAdapter.DefaultImpls.getItem(this, i, z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0D66(LifecycleOwner parent, DiffUtil.ItemCallback diffCallback) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diffCallback, "diffCallback");
        JediDifferConfig config = JediDifferConfigKt.asDifferConfig(diffCallback, null);
        Intrinsics.checkNotNullParameter(config, "config");
        this.s = new JediAsyncListDiffer<>(new JediListUpdateCallback(this, new ALambdaS891S0100000_7(this, (C0D66<Object>) 36)), config, (JediListPrefetcher) null);
    }
}
