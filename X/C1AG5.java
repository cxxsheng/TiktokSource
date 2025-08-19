package X;

import Y.ARunnableS177S0200000_46;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListUpdateCallback;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AG5, reason: invalid class name */
/* loaded from: classes42.dex */
public abstract class C1AG5<Item, PageItem> extends C1AG2<Item> {
    public static final /* synthetic */ int k = 0;
    public final ExecutorService i;
    public final C1AJ0<PageItem> j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.1AG8] */
    public C1AG5(C10F1 viewHolderRegistry, final C2180671AFy itemDiffer, final C2180481AFf fluentManager, C1AG1 holderManager) {
        super(viewHolderRegistry, fluentManager, holderManager);
        Intrinsics.checkNotNullParameter(viewHolderRegistry, "viewHolderRegistry");
        Intrinsics.checkNotNullParameter(itemDiffer, "itemDiffer");
        Intrinsics.checkNotNullParameter(fluentManager, "fluentManager");
        Intrinsics.checkNotNullParameter(holderManager, "holderManager");
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        this.j = new C1AJ0<>((C1AG8) new ListUpdateCallback(this, this.d) { // from class: X.1AG8
            public final RecyclerView.Adapter<?> a;
            public final C1AG6 b;

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onInserted(int i, int i2) {
                this.a.notifyItemRangeInserted(this.b.LIZIZ(i), i2);
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onRemoved(int i, int i2) {
                this.a.notifyItemRangeRemoved(this.b.LIZIZ(i), i2);
            }

            {
                Intrinsics.checkNotNullParameter(this, "adapter");
                Intrinsics.checkNotNullParameter(posStrategy, "posStrategy");
                this.a = this;
                this.b = posStrategy;
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onMoved(int i, int i2) {
                this.a.notifyItemMoved(this.b.LIZIZ(i), this.b.LIZIZ(i2));
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onChanged(int i, int i2, Object obj) {
                this.a.notifyItemRangeChanged(this.b.LIZIZ(i), i2, obj);
            }
        }, new AsyncDifferConfig(new DiffUtil.ItemCallback<Object>() { // from class: X.1AGD
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(Object obj, Object obj2) {
                itemDiffer.LIZ();
                return false;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(Object obj, Object obj2) {
                itemDiffer.LIZIZ();
                return false;
            }
        }, fluentManager.LJIIJ, new Executor() { // from class: X.1AGB
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                C2180481AFf fluentManager2 = fluentManager;
                C1AG5 this$0 = this;
                Intrinsics.checkNotNullParameter(fluentManager2, "$fluentManager");
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                fluentManager2.LJIIIZ = true;
                this$0.i.execute(new ARunnableS177S0200000_46(runnable, fluentManager2, 7));
            }
        }));
    }
}
