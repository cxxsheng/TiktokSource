package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.06vL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1804806vL extends RecyclerView.Adapter<AbstractC1804706vK> {
    public final Context a;
    public final List<C1881607Il> b = new ArrayList();
    public final String c;
    public final long d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ((AbstractC1804706vK) viewHolder).LJJJI(((ArrayList) this.b).get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        return new C1804606vJ(this.a, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d3c92, viewGroup, false), this.c, this.d);
    }

    public C1804806vL(Context context, String str, long j) {
        this.a = context;
        this.c = str;
        this.d = j;
    }
}
