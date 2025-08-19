package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.widget.LoadMoreStatusView;
import com.bytedance.android.ecom.arch.slice.slices.ISlcViewHolder;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DOo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public abstract class AbstractC342630DOo extends RecyclerViewWithFooterAdapter {
    public int b;
    public int c;
    public String d;
    public TextView e;
    public int h;
    public int i;
    public Integer k;
    public View n;
    public C0BCQ o;
    public Function0<Unit> p;
    public int a = -1;
    public long f = -1;
    public int g = C357840Dtj.LIZIZ(16);
    public int j = C357840Dtj.LIZIZ(16);
    public final String l = "";

    /* renamed from: m, reason: collision with root package name */
    public final FrameLayout.LayoutParams f1514m = new FrameLayout.LayoutParams(C357840Dtj.LIZIZ(210), C357840Dtj.LIZIZ(20));
    public final int q = 17;

    @Override // com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (getBasicItemCount() == 0) {
            return 0;
        }
        return super.getItemCount();
    }

    public void LLLLIL() {
        C0BCQ c0bcq = this.o;
        if (c0bcq != null) {
            Intrinsics.checkNotNull(c0bcq);
            View view = c0bcq.itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.ec.core.widget.LoadMoreStatusView");
            ((LoadMoreStatusView) view).showECEmpty();
        }
        this.a = 1;
    }

    public final void resetLoadMoreState() {
        C0BCQ c0bcq = this.o;
        if (c0bcq != null) {
            Intrinsics.checkNotNull(c0bcq);
            View view = c0bcq.itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.ec.core.widget.LoadMoreStatusView");
            ((LoadMoreStatusView) view).resetEC();
        }
        this.a = -1;
        this.f = -1L;
    }

    public final void showLoadMoreLoading() {
        C0BCQ c0bcq = this.o;
        if (c0bcq != null) {
            View view = c0bcq.itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.ec.core.widget.LoadMoreStatusView");
            ((LoadMoreStatusView) view).showECLoading();
        }
        this.a = 0;
        if (this.f == -1) {
            this.f = System.currentTimeMillis();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        final RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            ((GridLayoutManager) layoutManager).setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0DP2
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    if (this.LIZ.getItemViewType(i) == Integer.MIN_VALUE) {
                        return ((GridLayoutManager) layoutManager).getSpanCount();
                    }
                    this.LIZ.getClass();
                    return 1;
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if (this.f != -1 && !TextUtils.isEmpty(null)) {
            this.f = -1L;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        ViewGroup.LayoutParams layoutParams;
        boolean z;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (!(holder instanceof ISlcViewHolder) && (layoutParams = holder.itemView.getLayoutParams()) != null && (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams)) {
            StaggeredGridLayoutManager.LayoutParams layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) layoutParams;
            if (getItemViewType(holder.getLayoutPosition()) == Integer.MIN_VALUE) {
                z = true;
            } else {
                z = false;
            }
            layoutParams2.setFullSpan(z);
        }
    }

    @Override // com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter
    public final void onBindFooterViewHolder(RecyclerView.ViewHolder holder) {
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C0BCQ c0bcq = (C0BCQ) holder;
        View view = c0bcq.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.ec.core.widget.LoadMoreStatusView");
        LoadMoreStatusView loadMoreStatusView = (LoadMoreStatusView) view;
        loadMoreStatusView.setECStatus(c0bcq.c.a);
        c0bcq.c.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(loadMoreStatusView, new RecyclerView.LayoutParams(-1, -2));
        AbstractC342630DOo abstractC342630DOo = c0bcq.c;
        loadMoreStatusView.setPadding(abstractC342630DOo.h, abstractC342630DOo.j, abstractC342630DOo.i, abstractC342630DOo.g);
        if (loadMoreStatusView.isECReset() && (function0 = c0bcq.c.p) != null) {
            function0.invoke();
        }
    }

    @Override // com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LoadMoreStatusView.Companion companion = LoadMoreStatusView.Companion;
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LoadMoreStatusView loadMoreStatusViewCreateLoadMoreStatusView$default = LoadMoreStatusView.Companion.createLoadMoreStatusView$default(companion, context, this.l, this.f1514m, 0, 0, 24, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(loadMoreStatusViewCreateLoadMoreStatusView$default, new RecyclerView.LayoutParams(-1, -2));
        loadMoreStatusViewCreateLoadMoreStatusView$default.setPadding(this.h, this.j, this.i, this.g);
        Context context2 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        TextView textView = (TextView) PluginResourcesKt.inflate(context2, R.layout.__res_0x7f0d0ee1, null, false);
        this.e = textView;
        if (this.b != 0) {
            Intrinsics.checkNotNull(textView);
            textView.setTextColor(this.b);
        }
        if (this.d != null) {
            TextView textView2 = this.e;
            Intrinsics.checkNotNull(textView2);
            textView2.setText(this.d);
        }
        if (this.k != null) {
            TextView textView3 = this.e;
            Intrinsics.checkNotNull(textView3);
            Intrinsics.checkNotNull(this.k);
            textView3.setTextSize(r0.intValue());
        }
        TextView textView4 = this.e;
        Intrinsics.checkNotNull(textView4);
        textView4.setGravity(this.q);
        Context context3 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        View viewInflate = PluginResourcesKt.inflate(context3, R.layout.__res_0x7f0d0ee2, null, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView5 = (TextView) viewInflate;
        textView5.setText(R.string.load_status_click_retry);
        textView5.setGravity(17);
        int i = this.c;
        if (i != 0) {
            textView5.setTextColor(i);
        }
        View view = this.n;
        if (view != null) {
            loadMoreStatusViewCreateLoadMoreStatusView$default.setViews(view, this.e, textView5);
        } else {
            Context context4 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            loadMoreStatusViewCreateLoadMoreStatusView$default.setEmptyViewAndErrorView(context4, this.e, textView5);
        }
        C0BCQ c0bcq = new C0BCQ(this, loadMoreStatusViewCreateLoadMoreStatusView$default, textView5);
        this.o = c0bcq;
        Intrinsics.checkNotNull(c0bcq);
        return c0bcq;
    }
}
