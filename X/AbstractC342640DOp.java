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
import com.bytedance.android.ec.hybrid.tools.UIToolsKt;
import com.bytedance.android.ecom.arch.slice.slices.ISlcViewHolder;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DOp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public abstract class AbstractC342640DOp extends RecyclerViewWithFooterAdapter {
    public int b;
    public int c;
    public String d;
    public TextView e;
    public int g;
    public int i;
    public int j;
    public Integer l;

    /* renamed from: m, reason: collision with root package name */
    public Integer f1515m;
    public View p;
    public C0BCR q;
    public Function0<Unit> r;
    public int a = -1;
    public long f = -1;
    public int h = C357840Dtj.LIZIZ(16);
    public int k = C357840Dtj.LIZIZ(16);
    public final String n = "";
    public final FrameLayout.LayoutParams o = new FrameLayout.LayoutParams(C357840Dtj.LIZIZ(210), C357840Dtj.LIZIZ(20));
    public int s = 17;

    static {
        new Object() { // from class: X.0CRG
        };
    }

    public final void LLLLL() {
        TextView textView = this.e;
        if (textView != null) {
            textView.setGravity(49);
        }
        this.s = 49;
    }

    @Override // com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (getBasicItemCount() == 0) {
            return 0;
        }
        return super.getItemCount();
    }

    public final void LLLLLILLIL() {
        C0BCR c0bcr = this.q;
        if (c0bcr != null) {
            Intrinsics.checkNotNull(c0bcr);
            View view = c0bcr.itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.ec.core.widget.LoadMoreStatusView");
            ((LoadMoreStatusView) view).showECEmpty();
        }
        this.a = 1;
    }

    public final void resetLoadMoreState() {
        C0BCR c0bcr = this.q;
        if (c0bcr != null) {
            Intrinsics.checkNotNull(c0bcr);
            View view = c0bcr.itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.ec.core.widget.LoadMoreStatusView");
            ((LoadMoreStatusView) view).resetEC();
        }
        this.a = -1;
        this.f = -1L;
    }

    public final void LLLLIL() {
        C0BCR c0bcr = this.q;
        if (c0bcr != null) {
            Intrinsics.checkNotNull(c0bcr);
            View view = c0bcr.itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.ec.core.widget.LoadMoreStatusView");
            ((LoadMoreStatusView) view).resetEC();
            c0bcr.itemView.setVisibility(8);
        }
        this.a = -1;
        this.f = -1L;
        notifyItemRangeRemoved(getItemCount() - 1, 1);
    }

    public final void showLoadMoreLoading() {
        C0BCR c0bcr = this.q;
        if (c0bcr != null) {
            View view = c0bcr.itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.ec.core.widget.LoadMoreStatusView");
            ((LoadMoreStatusView) view).showECLoading();
        }
        this.a = 0;
        if (this.f == -1) {
            this.f = System.currentTimeMillis();
        }
    }

    public final void LLLLJI(String str) {
        TextView textView = this.e;
        if (textView != null) {
            textView.setText(str);
        }
        this.d = str;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        final RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            ((GridLayoutManager) layoutManager).setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0DP3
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
    public void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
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
    public void onBindFooterViewHolder(RecyclerView.ViewHolder holder) {
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C0BCR c0bcr = (C0BCR) holder;
        View view = c0bcr.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.ec.core.widget.LoadMoreStatusView");
        LoadMoreStatusView loadMoreStatusView = (LoadMoreStatusView) view;
        loadMoreStatusView.setECStatus(c0bcr.c.a);
        int i = c0bcr.c.g;
        if (i <= 0) {
            i = -2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(loadMoreStatusView, new RecyclerView.LayoutParams(-1, i));
        AbstractC342640DOp abstractC342640DOp = c0bcr.c;
        loadMoreStatusView.setPadding(abstractC342640DOp.i, abstractC342640DOp.k, abstractC342640DOp.j, abstractC342640DOp.h);
        if (loadMoreStatusView.isECReset() && (function0 = c0bcr.c.r) != null) {
            function0.invoke();
        }
    }

    @Override // com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LoadMoreStatusView.Companion companion = LoadMoreStatusView.Companion;
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LoadMoreStatusView loadMoreStatusViewCreateLoadMoreStatusView$default = LoadMoreStatusView.Companion.createLoadMoreStatusView$default(companion, context, this.n, this.o, 0, 0, 24, null);
        int i = this.g;
        if (i <= 0) {
            i = -2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(loadMoreStatusViewCreateLoadMoreStatusView$default, new RecyclerView.LayoutParams(-1, i));
        loadMoreStatusViewCreateLoadMoreStatusView$default.setPadding(this.i, this.k, this.j, this.h);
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
        if (this.f1515m != null) {
            TextView textView3 = this.e;
            Intrinsics.checkNotNull(textView3);
            Intrinsics.checkNotNull(this.f1515m);
            textView3.setTextSize(r0.intValue());
        }
        TextView textView4 = this.e;
        Intrinsics.checkNotNull(textView4);
        textView4.setGravity(this.s);
        Integer num = this.l;
        if (num != null) {
            num.intValue();
            TextView textView5 = this.e;
            Intrinsics.checkNotNull(textView5);
            Integer num2 = this.l;
            Intrinsics.checkNotNull(num2);
            textView5.setPadding(0, num2.intValue(), 0, 0);
        }
        Context context3 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        View viewInflate = PluginResourcesKt.inflate(context3, R.layout.__res_0x7f0d0ee2, null, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView6 = (TextView) viewInflate;
        textView6.setText(R.string.load_status_click_retry);
        textView6.setGravity(17);
        int i2 = this.c;
        if (i2 != 0) {
            textView6.setTextColor(i2);
        }
        View view = this.p;
        if (view != null) {
            UIToolsKt.LIZIZ(view);
            loadMoreStatusViewCreateLoadMoreStatusView$default.setViews(this.p, this.e, textView6);
        } else {
            Context context4 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            loadMoreStatusViewCreateLoadMoreStatusView$default.setEmptyViewAndErrorView(context4, this.e, textView6);
        }
        C0BCR c0bcr = new C0BCR(this, loadMoreStatusViewCreateLoadMoreStatusView$default, textView6);
        this.q = c0bcr;
        Intrinsics.checkNotNull(c0bcr);
        return c0bcr;
    }

    public final void LLLLLIL(int i, int i2) {
        this.i = 0;
        this.k = i;
        this.j = 0;
        this.h = i2;
    }
}
