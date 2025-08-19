package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k07, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1306760k07<T> extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public int b;
    public boolean d;
    public Function0<Unit> f;
    public Function0<Unit> g;
    public RecyclerView h;
    public List<T> a = new ArrayList();
    public int c = 1;
    public boolean e = true;

    public abstract void LLLLLIL(int i, RecyclerView.ViewHolder viewHolder);

    public abstract RecyclerView.ViewHolder LLLLLILLIL(int i, ViewGroup viewGroup);

    public final int getBasicItemCount() {
        return this.a.size();
    }

    public final boolean LLLLIL() {
        RecyclerView recyclerView = this.h;
        if (recyclerView != null) {
            return recyclerView.isComputingLayout();
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return getBasicItemCount() + this.b + this.c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.h = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.h = null;
    }

    public final void LLLLLJIL(boolean z) {
        this.d = z;
        if (LLLLIL()) {
            return;
        }
        int i = this.b;
        if (z) {
            this.b = 1;
            if (i != 1) {
                notifyItemInserted(0);
                return;
            }
            return;
        }
        this.b = 0;
        if (i == 0) {
            return;
        }
        notifyItemRemoved(0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.b == 1 && i == 0) {
            return 10001;
        }
        if (this.c == 1 && i >= getBasicItemCount() + this.b) {
            return BuildConfig.VERSION_CODE;
        }
        return 0;
    }

    public int LLLLJI(List<T> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (LLLLIL()) {
            return 0;
        }
        LLLLLJIL(false);
        int size = data.size() - this.a.size();
        this.a = data;
        notifyItemRangeInserted(this.b, size);
        return size;
    }

    public final void LLLLL(List<T> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (LLLLIL()) {
            return;
        }
        int size = data.size() - this.a.size();
        this.a = data;
        notifyItemRangeInserted(getBasicItemCount() + this.b, size);
    }

    public final void LLLLLJLJLL(boolean z) {
        this.e = z;
        int i = this.c;
        if (z) {
            this.c = 1;
            if (i != 1) {
                if (LLLLIL()) {
                    return;
                } else {
                    notifyItemInserted(getBasicItemCount() + this.c);
                }
            }
        }
        if (this.c <= 0 || LLLLIL()) {
            return;
        }
        notifyItemChanged(getBasicItemCount() + this.c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View rootView;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        RecyclerView recyclerView = this.h;
        if (recyclerView != null && (rootView = recyclerView.getRootView()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.hd__res_0x7f0a33ed);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (holder.getItemViewType() == 10002 && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        C2263908nC c2263908nC;
        Function0<Unit> function0;
        C2263908nC c2263908nC2;
        Function0<Unit> function02;
        View rootView;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        RecyclerView recyclerView = this.h;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (recyclerView != null && (rootView = recyclerView.getRootView()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.hd__res_0x7f0a33ed);
        }
        int itemViewType = holder.getItemViewType();
        if (itemViewType != 10001) {
            if (itemViewType == 10002) {
                if ((holder instanceof C2263908nC) && (c2263908nC2 = (C2263908nC) holder) != null && (function02 = c2263908nC2.a) != null) {
                    function02.invoke();
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                    return;
                }
                return;
            }
            return;
        }
        if (!(holder instanceof C2263908nC) || (c2263908nC = (C2263908nC) holder) == null || (function0 = c2263908nC.a) == null) {
            return;
        }
        function0.invoke();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        C2263908nC c2263908nC;
        C2263908nC c2263908nC2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        int itemViewType = getItemViewType(i);
        if (itemViewType != 10001) {
            if (itemViewType != 10002) {
                LLLLLIL(i - this.b, holder);
                return;
            } else {
                if (!(holder instanceof C2263908nC) || (c2263908nC2 = (C2263908nC) holder) == null) {
                    return;
                }
                c2263908nC2.h2(this.e);
                return;
            }
        }
        if (!(holder instanceof C2263908nC) || (c2263908nC = (C2263908nC) holder) == null) {
            return;
        }
        c2263908nC.h2(this.d);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 10001) {
            if (i != 10002) {
                return LLLLLILLIL(i, parent);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3660, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C2263908nC(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.f);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3660, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return new C2263908nC(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.g);
    }
}
