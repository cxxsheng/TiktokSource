package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.05Fi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1363905Fi extends RecyclerView.Adapter<C1363805Fh> {
    public final Context a;
    public final List<C1364105Fk> b = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    public C1363905Fi(Context context) {
        this.a = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        ((ArrayList) this.b).get(i).getClass();
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1363805Fh c1363805Fh = (C1363805Fh) viewHolder;
        C1364105Fk c1364105Fk = (C1364105Fk) ((ArrayList) this.b).get(i);
        c1363805Fh.b = c1364105Fk;
        TextView textView = c1363805Fh.a;
        c1364105Fk.getClass();
        textView.setText((CharSequence) null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d3ce7, viewGroup, false);
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackgroundResource(R.drawable.__res_0x7f086373);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackgroundResource(R.drawable.__res_0x7f086372);
                    }
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackgroundResource(R.drawable.__res_0x7f086374);
                }
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackgroundResource(R.drawable.__res_0x7f086375);
            }
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackgroundResource(R.drawable.__res_0x7f086373);
        }
        return new C1363805Fh(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }
}
