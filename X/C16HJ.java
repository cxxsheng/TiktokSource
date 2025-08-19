package X;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.16HJ, reason: invalid class name */
/* loaded from: classes38.dex */
public abstract class C16HJ extends RecyclerView.Adapter {
    public boolean a = true;

    public abstract int getBasicItemCount();

    public abstract void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i);

    public abstract RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.a) {
            return getBasicItemCount() + 1;
        }
        return getBasicItemCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.a && i == getBasicItemCount()) {
            return Integer.MIN_VALUE;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (getItemViewType(i) == Integer.MIN_VALUE) {
            if (viewHolder instanceof C16HM) {
                C16HM c16hm = (C16HM) viewHolder;
                c16hm.a.setMovementMethod(null);
                DmtStatusView dmtStatusView = (DmtStatusView) c16hm.itemView;
                dmtStatusView.setStatus(c16hm.b.b);
                c16hm.b.getClass();
                if (dmtStatusView.isReset()) {
                    c16hm.b.getClass();
                    return;
                }
                return;
            }
            return;
        }
        onBindBasicViewHolder(viewHolder, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Resources.NotFoundException {
        if (Integer.MIN_VALUE == i) {
            C16HI c16hi = (C16HI) this;
            DmtStatusView dmtStatusView = new DmtStatusView(viewGroup.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtStatusView, new RecyclerView.LayoutParams(c16hi.i, viewGroup.getResources().getDimensionPixelSize(R.dimen.default_list_loadmore_height)));
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.__res_0x7f0d2d63, (ViewGroup) null);
            TextView textView = (TextView) viewInflate;
            c16hi.f = textView;
            if (textView != null) {
                int i2 = c16hi.c;
                if (i2 != 0) {
                    textView.setTextColor(i2);
                }
                int i3 = c16hi.e;
                if (i3 != 0) {
                    c16hi.f.setText(i3);
                }
                c16hi.f.setGravity(17);
            }
            TextView textView2 = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.__res_0x7f0d2d64, (ViewGroup) null);
            textView2.setText(R.string.load_status_click_retry);
            textView2.setGravity(17);
            int i4 = c16hi.d;
            if (i4 != 0) {
                textView2.setTextColor(i4);
            }
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(viewGroup.getContext());
            builderCreateDefaultBuilder.setEmptyView(viewInflate);
            builderCreateDefaultBuilder.setErrorView(textView2);
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            C16HM c16hm = new C16HM(c16hi, dmtStatusView, textView2);
            c16hi.h = c16hm;
            return c16hm;
        }
        return onCreateBasicViewHolder(viewGroup, i);
    }
}
