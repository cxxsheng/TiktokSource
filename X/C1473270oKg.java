package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.model.MiniAppEntranceCell;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oKg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1473270oKg extends RecyclerView.Adapter<C1473280oKh> {
    public List<MiniAppEntranceCell> a;
    public final Function2<MiniAppEntranceCell, Integer, Unit> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1473270oKg(List<MiniAppEntranceCell> recentlyUsedList, Function2<? super MiniAppEntranceCell, ? super Integer, Unit> clickCallback) {
        Intrinsics.checkNotNullParameter(recentlyUsedList, "recentlyUsedList");
        Intrinsics.checkNotNullParameter(clickCallback, "clickCallback");
        this.a = recentlyUsedList;
        this.b = clickCallback;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3f69, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1473280oKh(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1473280oKh holder = (C1473280oKh) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        MiniAppEntranceCell item = this.a.get(i);
        holder.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        C945190aaw.LIZ(holder.c, holder.b, holder.f, holder.d, holder.e, holder.g, holder.a, item, i);
    }
}
