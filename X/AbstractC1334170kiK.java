package X;

import android.content.Context;
import android.text.TextUtils;
import android.text.method.MovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter;

/* renamed from: X.0kiK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1334170kiK extends RecyclerViewWithFooterAdapter {
    public int b;
    public int c;
    public int d;
    public CharSequence e;
    public MovementMethod f;
    public TextView g;
    public InterfaceC1334190kiM h;
    public String j;
    public RecyclerView k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public C1334180kiL f3223m;
    public C1334180kiL n;
    public InterfaceC1512505pI o;
    public GridLayoutManager.SpanSizeLookup p;
    public boolean q;
    public boolean r;

    /* renamed from: t, reason: collision with root package name */
    public boolean f3224t;
    public boolean u;
    public int a = -1;
    public long i = -1;
    public int s = -1;

    public void LLLLLLLLL(DmtStatusView dmtStatusView) {
    }

    public final void LLLLJI() {
        C1334180kiL c1334180kiL = this.f3223m;
        if (c1334180kiL != null) {
            c1334180kiL.itemView.setVisibility(8);
        }
    }

    public void LLLLLLLLLL() {
        C1334180kiL c1334180kiL = this.f3223m;
        if (c1334180kiL != null) {
            ((DmtStatusView) c1334180kiL.itemView).showEmpty();
        }
        this.a = 1;
    }

    public final void LLLLLLZZ() {
        RecyclerView recyclerView = this.k;
        if (recyclerView != null) {
            LLLLLLLZIL(recyclerView, true);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (getBasicItemCount() == 0) {
            return 0;
        }
        return super.getItemCount();
    }

    public void showLoadMoreError() {
        C1334180kiL c1334180kiL = this.f3223m;
        if (c1334180kiL != null) {
            ((DmtStatusView) c1334180kiL.itemView).showError();
        }
        this.a = 2;
    }

    public void resetLoadMoreState() {
        C1334180kiL c1334180kiL = this.f3223m;
        if (c1334180kiL != null) {
            DmtStatusView dmtStatusView = (DmtStatusView) c1334180kiL.itemView;
            dmtStatusView.reset();
            dmtStatusView.setWeakInfoShow(false, "", 0);
        }
        this.a = -1;
        this.i = -1L;
    }

    public void showLoadMoreLoading() {
        C1334180kiL c1334180kiL = this.f3223m;
        if (c1334180kiL != null) {
            ((DmtStatusView) c1334180kiL.itemView).showLoading();
        }
        this.a = 0;
        if (this.i == -1) {
            this.i = System.currentTimeMillis();
        }
    }

    public final void LLLLL() {
        C1334180kiL c1334180kiL = this.f3223m;
        if (c1334180kiL != null) {
            DmtStatusView dmtStatusView = (DmtStatusView) c1334180kiL.itemView;
            dmtStatusView.reset();
            dmtStatusView.setWeakInfoShow(false, "", 0);
            dmtStatusView.setVisibility(8);
        }
        this.a = -1;
        this.i = -1L;
        notifyItemRangeRemoved(getItemCount() - 1, 1);
    }

    public void LLLLLL(InterfaceC1512505pI interfaceC1512505pI) {
        this.o = interfaceC1512505pI;
    }

    public void LLLLLLJ(InterfaceC1334190kiM interfaceC1334190kiM) {
        this.h = interfaceC1334190kiM;
    }

    public void LLLLLLL(int i) {
        this.c = i;
    }

    public int LLLLIL(View view) {
        return view.getResources().getDimensionPixelSize(R.dimen.default_list_loadmore_height);
    }

    public final void LLLLLIL(String str) {
        TextView textView = this.g;
        if (textView != null) {
            textView.setText(str);
        }
        this.e = str;
    }

    public final void LLLLLILLIL(CharSequence charSequence) {
        TextView textView = this.g;
        if (textView != null) {
            textView.setText(charSequence);
        }
        this.e = charSequence;
    }

    public final void LLLLLJIL(int i) {
        TextView textView = this.g;
        if (textView != null) {
            textView.setText(i);
        }
        this.d = i;
    }

    public final void LLLLLJLJLL(MovementMethod movementMethod) {
        TextView textView = this.g;
        if (textView != null) {
            textView.setMovementMethod(movementMethod);
        }
        this.f = movementMethod;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.k = recyclerView;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            final GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0ken
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    if (this.LIZIZ.getItemViewType(i) == Integer.MIN_VALUE) {
                        return gridLayoutManager.getSpanCount();
                    }
                    GridLayoutManager.SpanSizeLookup spanSizeLookup = this.LIZIZ.p;
                    if (spanSizeLookup != null) {
                        return spanSizeLookup.getSpanSize(i);
                    }
                    return 1;
                }

                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanGroupIndex(int i, int i2) {
                    GridLayoutManager.SpanSizeLookup spanSizeLookup;
                    AbstractC1334170kiK abstractC1334170kiK = this.LIZIZ;
                    if (abstractC1334170kiK.r && (spanSizeLookup = abstractC1334170kiK.p) != null) {
                        return spanSizeLookup.getSpanGroupIndex(i, i2);
                    }
                    return super.getSpanGroupIndex(i, i2);
                }

                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanIndex(int i, int i2) {
                    GridLayoutManager.SpanSizeLookup spanSizeLookup;
                    AbstractC1334170kiK abstractC1334170kiK = this.LIZIZ;
                    if (abstractC1334170kiK.q && (spanSizeLookup = abstractC1334170kiK.p) != null) {
                        return spanSizeLookup.getSpanIndex(i, i2);
                    }
                    return super.getSpanIndex(i, i2);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public void onBindFooterViewHolder(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof C1334180kiL) {
            C1334180kiL c1334180kiL = (C1334180kiL) viewHolder;
            this.n = c1334180kiL;
            c1334180kiL.bind();
            if (this.l) {
                this.f3223m.itemView.setVisibility(8);
                this.l = false;
            }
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

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewDetachedFromWindow(viewHolder);
        if (this.i != -1 && !TextUtils.isEmpty(this.j)) {
            TerminalMonitor.monitorOnTimer("aweme_feed_load_more_duration", this.j, System.currentTimeMillis() - this.i);
            this.i = -1L;
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
        View viewInflate;
        TextView textView;
        DmtStatusView dmtStatusView = new DmtStatusView(viewGroup.getContext());
        InterfaceC1334190kiM interfaceC1334190kiM = this.h;
        if (interfaceC1334190kiM != null) {
            Integer numLIZJ = interfaceC1334190kiM.LIZJ();
            if (numLIZJ == null) {
                numLIZJ = Integer.valueOf(LLLLIL(viewGroup));
            }
            LLLLLLLLL(dmtStatusView);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtStatusView, new RecyclerView.LayoutParams(this.s, numLIZJ.intValue()));
            viewInflate = this.h.LIZ(viewGroup);
            this.g = this.h.LIZIZ(viewInflate);
        } else {
            int iLLLLIL = LLLLIL(viewGroup);
            LLLLLLLLL(dmtStatusView);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtStatusView, new RecyclerView.LayoutParams(this.s, iLLLLIL));
            viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.view_default_empty_list, (ViewGroup) null);
            if (this.u) {
                ((TextView) viewInflate).setTextSize(2, 13.0f);
            }
            this.g = (TextView) viewInflate;
        }
        TextView textView2 = this.g;
        if (textView2 != null) {
            int i = this.b;
            if (i != 0) {
                textView2.setTextColor(i);
            }
            int i2 = this.d;
            if (i2 != 0) {
                this.g.setText(i2);
            }
            CharSequence charSequence = this.e;
            if (charSequence != null) {
                this.g.setText(charSequence);
            }
            MovementMethod movementMethod = this.f;
            if (movementMethod != null) {
                this.g.setMovementMethod(movementMethod);
            }
            this.g.setGravity(17);
        }
        if (this.f3224t && (textView = this.g) != null) {
            textView.setTextSize(0, C1111104Gc.LIZLLL(Float.valueOf(textView.getTextSize())));
        }
        TextView textView3 = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.__res_0x7f0d4472, (ViewGroup) null);
        textView3.setText(R.string.load_status_click_retry);
        textView3.setGravity(17);
        if (this.u) {
            textView3.setTextSize(2, 14.0f);
        }
        int i3 = this.c;
        if (i3 != 0) {
            textView3.setTextColor(i3);
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(viewGroup.getContext());
        builderCreateDefaultBuilder.setEmptyView(viewInflate);
        builderCreateDefaultBuilder.setErrorView(textView3);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        C1334180kiL c1334180kiL = new C1334180kiL(this, dmtStatusView, textView3);
        this.f3223m = c1334180kiL;
        return c1334180kiL;
    }

    public void LLLLLLLZIL(RecyclerView recyclerView, boolean z) {
        String string;
        TextView textView;
        C1334180kiL c1334180kiL = this.f3223m;
        if (c1334180kiL != null && (textView = c1334180kiL.b) != null && textView.getResources() != null) {
            string = this.f3223m.b.getResources().getString(R.string.__res_0x7f117258);
        } else {
            string = null;
        }
        LLLLLLZ(recyclerView, z, string);
    }

    public void LLLLLLZ(RecyclerView recyclerView, boolean z, String str) {
        Context context;
        C1334180kiL c1334180kiL = this.f3223m;
        if (c1334180kiL != null) {
            DmtStatusView dmtStatusView = (DmtStatusView) c1334180kiL.itemView;
            if (!TextUtils.isEmpty(str) && !TextUtils.equals(c1334180kiL.b.getText(), str)) {
                c1334180kiL.b.setText(str);
            }
            dmtStatusView.showError();
            if (c1334180kiL.a == null) {
                c1334180kiL.a = new C858650XfY(recyclerView, c1334180kiL.c.o);
            }
            c1334180kiL.a.c = true;
        }
        this.a = 2;
        if (z && (context = recyclerView.getContext()) != null) {
            DuxToast.showFailToast(context, context.getString(R.string.__res_0x7f11540f));
        }
    }
}
