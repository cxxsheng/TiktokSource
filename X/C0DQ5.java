package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.shopping.inflow.common.recycler.FeedCardProductGlobalRecycler;
import com.bytedance.android.shopping.inflow.common.ui.vh.ListStyleProductCardVH;
import com.bytedance.android.shopping.jedi.JediBaseSingleTypeAdapter;
import com.bytedance.jedi.ext.adapter.JediViewHolder;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DQ5, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DQ5 extends JediBaseSingleTypeAdapter<C0DQ9> {
    public final FeedCardProductGlobalRecycler w;
    public boolean x;

    @Override // com.bytedance.android.shopping.jedi.JediBaseSingleTypeAdapter
    public final JediViewHolder LLLLLLJ(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new ListStyleProductCardVH(new C0DQ8(context), this.w);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DQ5(LifecycleOwner parent, FeedCardProductGlobalRecycler feedCardRecycler) {
        super(parent, null, 6);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(feedCardRecycler, "feedCardRecycler");
        this.w = feedCardRecycler;
        this.x = true;
    }

    @Override // X.C0DW0, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindViewHolder(holder, i, payloads);
        if (this.x) {
            this.x = false;
            C342330DNk.LIZ(System.currentTimeMillis(), "render_end");
            C342330DNk.LIZIZ();
        }
    }
}
