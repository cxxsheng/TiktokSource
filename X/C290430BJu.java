package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.model.FitModelItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS943S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BJu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C290430BJu extends RecyclerView.Adapter<C290420BJt> {
    public final Function1<Integer, Unit> a;
    public List<FitModelItem> b;
    public int c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C290430BJu(Function1<? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = callback;
        this.b = new ArrayList();
        this.c = -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1d0d, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C290420BJt(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ALambdaS943S0100000_6(this, 19));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        C290420BJt holder = (C290420BJt) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        FitModelItem item = this.b.get(i);
        int i2 = this.c;
        holder.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        holder.b = item;
        holder.c = i;
        holder.d = i2;
        holder.a.setText(item.getName());
        if (i2 == i) {
            z = true;
        } else {
            z = false;
        }
        holder.h2(z);
        if (z) {
            holder.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(holder.itemView.getContext(), R.color.__res_0x7f06028b));
        } else {
            holder.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(holder.itemView.getContext(), R.color.__res_0x7f060198));
        }
    }
}
