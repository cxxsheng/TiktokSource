package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.DiffUtil;
import com.bytedance.jedi.arch.ext.list.DiffableAdapter;
import com.bytedance.jedi.arch.ext.list.ListMiddleware;
import com.bytedance.jedi.arch.ext.list.differ.JediAsyncListDiffer;
import com.bytedance.jedi.arch.ext.list.differ.JediDifferConfig;
import com.bytedance.jedi.arch.ext.list.differ.JediDifferConfigKt;
import com.bytedance.jedi.arch.ext.list.differ.JediListPrefetcher;
import com.bytedance.jedi.arch.ext.list.differ.JediListPrefetcherKt;
import com.bytedance.jedi.ext.adapter.JediListUpdateCallback;
import com.bytedance.jedi.ext.adapter.JediViewHolder;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DXE, reason: invalid class name */
/* loaded from: classes53.dex */
public abstract class C0DXE<T> extends C0DXF<JediViewHolder> implements DiffableAdapter<T> {
    public final JediAsyncListDiffer<T> y;

    @Override // com.bytedance.jedi.arch.ext.list.DiffableAdapter
    public final JediAsyncListDiffer<T> getMDiffer() {
        return this.y;
    }

    @Override // com.bytedance.jedi.arch.ext.list.DiffableAdapter
    public final List<T> getCurrentList() {
        return DiffableAdapter.DefaultImpls.getCurrentList(this);
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return super.getItemCount();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return this.y.getItemCount() + LLLLLZ();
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

    @Override // X.C0DXG
    public final T LLLLLZIL(int i, boolean z) {
        return this.y.getItem(i - LLLLLZ(), z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DXE(LifecycleOwner parent, DiffUtil.ItemCallback<T> diffCallback, JediListPrefetcher.Fetcher fetcher) {
        JediListPrefetcher jediListPrefetcherAsPrefetcher;
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diffCallback, "diffCallback");
        if (fetcher != null) {
            jediListPrefetcherAsPrefetcher = JediListPrefetcherKt.asPrefetcher(fetcher, true, 10);
        } else {
            jediListPrefetcherAsPrefetcher = null;
        }
        JediDifferConfig config = JediDifferConfigKt.asDifferConfig(diffCallback, null);
        Intrinsics.checkNotNullParameter(config, "config");
        this.y = new JediAsyncListDiffer<>(new JediListUpdateCallback(this, new ALambdaS891S0100000_7(this, (C0DXE<Object>) 515)), config, jediListPrefetcherAsPrefetcher);
    }

    public /* synthetic */ C0DXE(LifecycleOwner lifecycleOwner, DiffUtil.ItemCallback itemCallback, ListMiddleware listMiddleware, int i) {
        this(lifecycleOwner, (i & 2) != 0 ? new C0DXH() : itemCallback, (i & 4) != 0 ? null : listMiddleware);
    }
}
