package X;

import X.AbstractC328880Co7;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Co7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public abstract class AbstractC328880Co7<T> extends C0DW3<JediViewHolder> implements DiffableAdapter<T> {
    public final JediAsyncListDiffer<T> v;

    public AbstractC328880Co7() {
        throw null;
    }

    @Override // com.bytedance.jedi.arch.ext.list.DiffableAdapter
    public final JediAsyncListDiffer<T> getMDiffer() {
        return this.v;
    }

    @Override // com.bytedance.jedi.arch.ext.list.DiffableAdapter
    public List<T> getCurrentList() {
        return DiffableAdapter.DefaultImpls.getCurrentList(this);
    }

    @Override // X.AbstractC342640DOp, com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return super.getItemCount();
    }

    @Override // com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter
    public int getBasicItemCount() {
        return this.v.getItemCount() + LLLLLJIL();
    }

    @Override // com.bytedance.jedi.arch.ext.list.DiffableAdapter
    public void submitList(List<? extends T> list) {
        DiffableAdapter.DefaultImpls.submitList(this, list);
    }

    @Override // com.bytedance.jedi.arch.ext.list.DiffableAdapter
    public void submitList(List<? extends T> list, Function0<Unit> function0) {
        DiffableAdapter.DefaultImpls.submitList(this, list, function0);
    }

    @Override // com.bytedance.jedi.arch.ext.list.DiffableAdapter
    public T getItem(int i, boolean z) {
        return (T) DiffableAdapter.DefaultImpls.getItem(this, i, z);
    }

    @Override // X.C0DW0
    public T LLLLLJLJLL(int i, boolean z) {
        return this.v.getItem(i - LLLLLJIL(), true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC328880Co7(LifecycleOwner parent, DiffUtil.ItemCallback diffCallback, int i) {
        super(parent);
        diffCallback = (i & 2) != 0 ? new C329230Cog() : diffCallback;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diffCallback, "diffCallback");
        JediDifferConfig config = JediDifferConfigKt.asDifferConfig(diffCallback, null);
        Intrinsics.checkNotNullParameter(config, "config");
        this.v = new JediAsyncListDiffer<>(new JediListUpdateCallback(this, new Function1<Integer, Integer>(this) { // from class: com.bytedance.android.shopping.jedi.JediBaseMultiTypeAdapter$mDiffer$1
            public final /* synthetic */ AbstractC328880Co7<Object> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
                return Integer.valueOf(num.intValue() + this.this$0.LLLLLJIL());
            }
        }), config, (JediListPrefetcher) null);
    }
}
