package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.shopping.feed.fullproductinflow.view.imagelist.viewholder.ImageViewHolder;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DGB, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DGB extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final List<Object> a = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        C0DD2 c0dd2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i < ((ArrayList) this.a).size() && i >= 0 && (holder instanceof ImageViewHolder)) {
            Object obj = ((ArrayList) this.a).get(i);
            if ((obj instanceof C0DD2) && (c0dd2 = (C0DD2) obj) != null) {
                ((ImageViewHolder) holder).h2(c0dd2);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View viewLIZ = C2162908Sq.LIZ(parent.getContext(), R.layout.__res_0x7f0d0def, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewLIZ, "getView(...)");
        return new ImageViewHolder(context, viewLIZ);
    }
}
