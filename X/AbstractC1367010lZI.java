package X;

import Y.AObjectS300S0100000_9;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.tools.view.widget.statusview.AVStatusView;

/* renamed from: X.0lZI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1367010lZI extends AbstractC1367000lZH {
    public int c;
    public int d;
    public Spanned e;
    public TextView f;
    public View.OnClickListener g;
    public RecyclerView i;
    public C1367030lZK j;
    public InterfaceC1367050lZM k;
    public GridLayoutManager.SpanSizeLookup l;
    public int b = -1;
    public long h = -1;

    @Override // X.AbstractC1367000lZH, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (getBasicItemCount() == 0) {
            return 0;
        }
        return super.getItemCount();
    }

    public final void LLLLJI() {
        C1367030lZK c1367030lZK = this.j;
        if (c1367030lZK != null) {
            AVStatusView aVStatusView = (AVStatusView) c1367030lZK.itemView;
            aVStatusView.setVisibility(0);
            aVStatusView.setStatus(1);
        }
        this.b = 1;
    }

    public final void resetLoadMoreState() {
        C1367030lZK c1367030lZK = this.j;
        if (c1367030lZK != null) {
            ((AVStatusView) c1367030lZK.itemView).LIZIZ();
        }
        this.b = -1;
        this.h = -1L;
    }

    public final void showLoadMoreLoading() {
        C1367030lZK c1367030lZK = this.j;
        if (c1367030lZK != null) {
            AVStatusView aVStatusView = (AVStatusView) c1367030lZK.itemView;
            aVStatusView.setVisibility(0);
            aVStatusView.setStatus(0);
        }
        this.b = 0;
        if (this.h == -1) {
            this.h = System.currentTimeMillis();
        }
    }

    public final void LLLLL() {
        RecyclerView recyclerView = this.i;
        if (recyclerView != null) {
            C1367030lZK c1367030lZK = this.j;
            if (c1367030lZK != null) {
                AVStatusView aVStatusView = (AVStatusView) c1367030lZK.itemView;
                if (!TextUtils.equals(c1367030lZK.b.getText(), c1367030lZK.b.getResources().getString(R.string.__res_0x7f117258))) {
                    c1367030lZK.b.setText(R.string.__res_0x7f117258);
                }
                aVStatusView.setVisibility(0);
                aVStatusView.setStatus(2);
                if (c1367030lZK.a == null) {
                    c1367030lZK.a = new C1367020lZJ(recyclerView, c1367030lZK.c.k);
                }
                c1367030lZK.a.c = true;
            }
            this.b = 2;
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11540f, recyclerView.getContext());
        }
    }

    public final void LLLLIL(View.OnClickListener onClickListener) {
        TextView textView = this.f;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, onClickListener);
        }
        this.g = onClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.i = recyclerView;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            final GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0lZL
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    if (this.LIZIZ.getItemViewType(i) == Integer.MIN_VALUE) {
                        return gridLayoutManager.getSpanCount();
                    }
                    GridLayoutManager.SpanSizeLookup spanSizeLookup = this.LIZIZ.l;
                    if (spanSizeLookup != null) {
                        return spanSizeLookup.getSpanSize(i);
                    }
                    return 1;
                }
            });
        }
    }

    @Override // X.AbstractC1367000lZH
    public void onBindFooterViewHolder(RecyclerView.ViewHolder viewHolder) {
        InterfaceC1367050lZM interfaceC1367050lZM;
        C1367030lZK c1367030lZK = (C1367030lZK) viewHolder;
        AVStatusView aVStatusView = (AVStatusView) c1367030lZK.itemView;
        aVStatusView.setStatus(c1367030lZK.c.b);
        if (aVStatusView.b == -1 && (interfaceC1367050lZM = c1367030lZK.c.k) != null) {
            interfaceC1367050lZM.loadMore();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewDetachedFromWindow(viewHolder);
        if (this.h != -1 && !TextUtils.isEmpty(null)) {
            CreativeMonitorExperiment.LJIIJ("aweme_feed_load_more_duration", new AObjectS300S0100000_9(this, 0));
            this.h = -1L;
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

    @Override // X.AbstractC1367000lZH
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
        AVStatusView aVStatusView = new AVStatusView(viewGroup.getContext(), null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(aVStatusView, new RecyclerView.LayoutParams(-1, viewGroup.getResources().getDimensionPixelSize(R.dimen.default_list_loadmore_height)));
        TextView textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.view_default_empty_list, (ViewGroup) null);
        this.f = textView;
        int i = this.c;
        if (i != 0) {
            textView.setTextColor(i);
        }
        int i2 = this.d;
        if (i2 != 0) {
            this.f.setText(i2);
        }
        Spanned spanned = this.e;
        if (spanned != null) {
            this.f.setText(spanned);
        }
        View.OnClickListener onClickListener = this.g;
        if (onClickListener != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f, onClickListener);
        }
        this.f.setGravity(17);
        TextView textView2 = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.__res_0x7f0d371a, (ViewGroup) null);
        textView2.setText(R.string.load_status_click_retry);
        textView2.setGravity(17);
        C1327960kYJ c1327960kYJLIZ = C1327960kYJ.LIZ(viewGroup.getContext());
        TextView textView3 = this.f;
        c1327960kYJLIZ.LIZJ = textView3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView3, new FrameLayout.LayoutParams(-1, -1));
        c1327960kYJLIZ.LIZLLL = textView2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, new FrameLayout.LayoutParams(-1, -1));
        C2268221DjV.LIZ().getUiService().getClass();
        aVStatusView.LIZJ(c1327960kYJLIZ, C1485805kz.LIZ.LIZ);
        C1367030lZK c1367030lZK = new C1367030lZK(this, aVStatusView, textView2);
        this.j = c1367030lZK;
        return c1367030lZK;
    }
}
