package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bfj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C298200Bfj extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final List<C298240Bfn> a = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        C298230Bfm c298230Bfm;
        Intrinsics.checkNotNullParameter(holder, "holder");
        View view = holder.itemView;
        if ((view instanceof C298230Bfm) && (c298230Bfm = (C298230Bfm) view) != null) {
            c298230Bfm.setContent((C298240Bfn) CollectionsKt___CollectionsKt.getOrNull(this.a, i));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final C298230Bfm c298230Bfm = new C298230Bfm(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c298230Bfm, new ViewGroup.LayoutParams(-1, -2));
        return new RecyclerView.ViewHolder(c298230Bfm) { // from class: X.0Bfk
        };
    }
}
