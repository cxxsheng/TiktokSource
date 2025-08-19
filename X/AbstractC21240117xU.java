package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.uikit.recyclerview.LoadMoreRecyclerViewAdapter;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.17xU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC21240117xU extends RecyclerView.Adapter {
    public boolean a = true;

    public abstract int getBasicItemCount();

    public int getBasicItemViewType(int i) {
        return 0;
    }

    public abstract void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i);

    public abstract RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.a) {
            return getBasicItemCount() + 1;
        }
        return getBasicItemCount();
    }

    public void setShowFooter(boolean z) {
        this.a = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.a && i == getBasicItemCount()) {
            return Integer.MIN_VALUE;
        }
        return getBasicItemViewType(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (getItemViewType(i) == Integer.MIN_VALUE) {
            LoadMoreRecyclerViewAdapter loadMoreRecyclerViewAdapter = (LoadMoreRecyclerViewAdapter) this;
            if (viewHolder instanceof C21240217xV) {
                C21240217xV c21240217xV = (C21240217xV) viewHolder;
                if (((LoadingStatusView) c21240217xV.itemView).b == -1) {
                    c21240217xV.a.getClass();
                }
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) loadMoreRecyclerViewAdapter.b.itemView.getLayoutParams();
                if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
                    ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(loadMoreRecyclerViewAdapter.b.itemView, layoutParams);
                return;
            }
            return;
        }
        onBindBasicViewHolder(viewHolder, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Resources.NotFoundException {
        if (Integer.MIN_VALUE == i) {
            LoadMoreRecyclerViewAdapter loadMoreRecyclerViewAdapter = (LoadMoreRecyclerViewAdapter) this;
            LoadingStatusView loadingStatusView = new LoadingStatusView(viewGroup.getContext(), null);
            int dimensionPixelSize = viewGroup.getResources().getDimensionPixelSize(R.dimen.default_list_loadmore_height);
            int dimensionPixelSize2 = viewGroup.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07033f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(loadingStatusView, new RecyclerView.LayoutParams(-1, dimensionPixelSize));
            Context context = viewGroup.getContext();
            C07IB c07ib = new C07IB(context);
            c07ib.LIZIZ(dimensionPixelSize2);
            ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(loadMoreRecyclerViewAdapter, 4629);
            TextView textView = (TextView) LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d22a5, (ViewGroup) null);
            textView.setText(R.string.load_status_click_retry);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, aCListenerS40S0100000_2);
            c07ib.LIZLLL = textView;
            c07ib.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d22a4, viewGroup, false);
            loadingStatusView.setBuilder(c07ib);
            C21240217xV c21240217xV = new C21240217xV(loadMoreRecyclerViewAdapter, loadingStatusView);
            loadMoreRecyclerViewAdapter.b = c21240217xV;
            return c21240217xV;
        }
        return onCreateBasicViewHolder(viewGroup, i);
    }
}
