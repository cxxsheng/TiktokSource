package X;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.List;

/* renamed from: X.0XMa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C851570XMa extends C0XMU<C851580XMb> {
    public int h;
    public final List<String> i;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.i.size();
    }

    public C851570XMa(List<String> list) {
        this.i = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C851580XMb(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d0abc, viewGroup, false));
    }

    @Override // X.C0XMU, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        super.onBindViewHolder(viewHolder, i);
        if (i == 0) {
            ((C851580XMb) viewHolder).a.setVisibility(8);
        }
        if (viewHolder instanceof C851580XMb) {
            C851580XMb c851580XMb = (C851580XMb) viewHolder;
            c851580XMb.b.setText(this.i.get(i));
            if (this.h == i) {
                c851580XMb.c.setVisibility(0);
                c851580XMb.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(C1345780l13.LIZ().getApplication().getResources(), R.color.__res_0x7f0624c0));
            } else {
                c851580XMb.c.setVisibility(8);
                c851580XMb.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(C1345780l13.LIZ().getApplication().getResources(), R.color.__res_0x7f0624be));
            }
        }
    }
}
