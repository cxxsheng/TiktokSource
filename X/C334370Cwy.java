package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.bst.api.ext.ExtKt;
import com.bytedance.android.shopping.anchorv4.log.VisibleLogManager;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cwy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C334370Cwy extends C334360Cwx implements InterfaceC337720D5r {
    public final ViewGroup g;
    public final RecyclerView h;
    public final AnchorV4VM i;

    @Override // X.InterfaceC337720D5r
    public final int J() {
        return 0;
    }

    @Override // X.InterfaceC337720D5r
    public final int LLLFZ() {
        return 0;
    }

    @Override // X.C334360Cwx, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C334360Cwx, X.InterfaceC327120ClH
    public final View LJJIIZ() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    @Override // X.InterfaceC337720D5r
    public final void LJJIIZI() {
        boolean z = this.itemView instanceof C0D6I;
    }

    @Override // X.InterfaceC337720D5r
    public final void onShow() {
        boolean z = this.itemView instanceof C0D6I;
    }

    @Override // X.C334360Cwx, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final /* bridge */ /* synthetic */ void onBind(C332620Cu9 c332620Cu9) {
        onBind(c332620Cu9);
    }

    @Override // X.C334360Cwx
    /* renamed from: i2 */
    public final void onBind(C332620Cu9 item) {
        int itemCount;
        Intrinsics.checkNotNullParameter(item, "item");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBind (");
        int adapterPosition = getAdapterPosition();
        RecyclerView.Adapter adapter = this.h.getAdapter();
        int itemCount2 = 0;
        if (adapter != null) {
            itemCount = adapter.getItemCount();
        } else {
            itemCount = 0;
        }
        int i = (adapterPosition - itemCount) + this.c.g1 + 1;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("a1.b8094.c7615.d7024_i");
        sb2.append(i);
        sb.append(StringBuilderCache.release(sb2));
        sb.append(')');
        ExtKt.bstLog("AnchorV4GuessLynxVH", StringBuilderCache.release(sb));
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv3.view.AnchorV3GuessULikeLynxView");
        C0D6I c0d6i = (C0D6I) view;
        int adapterPosition2 = getAdapterPosition();
        RecyclerView.Adapter adapter2 = this.h.getAdapter();
        if (adapter2 != null) {
            itemCount2 = adapter2.getItemCount();
        }
        c0d6i.LIZ(item, (adapterPosition2 - itemCount2) + this.c.g1 + 1, this.i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C334370Cwy(ViewGroup viewGroup, VisibleLogManager logManager, AnchorV4Adapter adapter, RecyclerView recyclerView, AnchorV4VM viewModel) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(logManager, "logManager");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super(new C0D6I(context), logManager, recyclerView, viewModel);
        this.g = viewGroup;
        this.h = recyclerView;
        this.i = viewModel;
    }
}
