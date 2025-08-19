package X;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.1D2A, reason: invalid class name */
/* loaded from: classes44.dex */
public abstract class C1D2A extends C1D2B {
    public TextView c;
    public RecyclerView e;
    public C2251901CyH f;
    public InterfaceC1344650kzE g;
    public int b = -1;
    public long d = -1;
    public final int h = -1;

    public final void LLLLL() {
        C2251901CyH c2251901CyH = this.f;
        if (c2251901CyH != null) {
            ((DmtStatusView) c2251901CyH.itemView).showEmpty();
        }
        this.b = 1;
    }

    @Override // X.C1D2B, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (getBasicItemCount() == 0) {
            return 0;
        }
        return super.getItemCount();
    }

    public final void resetLoadMoreState() {
        C2251901CyH c2251901CyH = this.f;
        if (c2251901CyH != null) {
            ((DmtStatusView) c2251901CyH.itemView).reset();
        }
        this.b = -1;
        this.d = -1L;
    }

    public final void showLoadMoreLoading() {
        C2251901CyH c2251901CyH = this.f;
        if (c2251901CyH != null) {
            ((DmtStatusView) c2251901CyH.itemView).showLoading();
        }
        this.b = 0;
        if (this.d == -1) {
            this.d = System.currentTimeMillis();
        }
    }

    public final void LLLLJI() {
        C2251901CyH c2251901CyH = this.f;
        if (c2251901CyH != null) {
            DmtStatusView dmtStatusView = (DmtStatusView) c2251901CyH.itemView;
            dmtStatusView.reset();
            dmtStatusView.setVisibility(8);
        }
        this.b = -1;
        this.d = -1L;
        notifyItemRangeRemoved(getItemCount() - 1, 1);
    }

    public int LLLLIL(View view) {
        return view.getResources().getDimensionPixelSize(R.dimen.default_list_loadmore_height);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.e = recyclerView;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            final GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.1D29
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    if (this.LIZIZ.getItemViewType(i) == Integer.MIN_VALUE) {
                        return gridLayoutManager.getSpanCount();
                    }
                    this.LIZIZ.getClass();
                    return 1;
                }
            });
        }
    }

    @Override // X.C1D2B
    public void onBindFooterViewHolder(RecyclerView.ViewHolder viewHolder) {
        InterfaceC1344650kzE interfaceC1344650kzE;
        C2251901CyH c2251901CyH = (C2251901CyH) viewHolder;
        DmtStatusView dmtStatusView = (DmtStatusView) c2251901CyH.itemView;
        dmtStatusView.setStatus(c2251901CyH.c.b);
        if (dmtStatusView.isReset() && (interfaceC1344650kzE = c2251901CyH.c.g) != null) {
            interfaceC1344650kzE.loadMore();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewDetachedFromWindow(viewHolder);
        if (this.d != -1 && !TextUtils.isEmpty(null)) {
            this.d = -1L;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        boolean z;
        super.onViewAttachedToWindow(viewHolder);
        ViewGroup.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
        if (layoutParams != null && (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams)) {
            StaggeredGridLayoutManager.LayoutParams layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) layoutParams;
            if (getItemViewType(viewHolder.getLayoutPosition()) == Integer.MIN_VALUE) {
                z = true;
            } else {
                z = false;
            }
            layoutParams2.setFullSpan(z);
        }
    }

    @Override // X.C1D2B
    public RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
        DmtStatusView dmtStatusView = new DmtStatusView(viewGroup.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtStatusView, new RecyclerView.LayoutParams(this.h, LLLLIL(viewGroup)));
        TextView textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.view_default_empty_list, (ViewGroup) null);
        this.c = textView;
        textView.setGravity(17);
        TextView textView2 = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.__res_0x7f0d4472, (ViewGroup) null);
        textView2.setText(R.string.load_status_click_retry);
        textView2.setGravity(17);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(viewGroup.getContext());
        builderCreateDefaultBuilder.setEmptyView(this.c);
        builderCreateDefaultBuilder.setErrorView(textView2);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        C2251901CyH c2251901CyH = new C2251901CyH(this, dmtStatusView, textView2);
        this.f = c2251901CyH;
        return c2251901CyH;
    }
}
