package X;

import Y.ARunnableS359S0100000_23;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* renamed from: X.0cTt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC1017700cTt extends AbstractC1328450kZ6 implements C0YJ2 {
    public final String B;
    public final InterfaceC1477705jg C;
    public InterfaceC13396055z D;
    public final AbstractC1017750cTy E;
    public final InterfaceC869940Xxl F;
    public final C883750Yew G;
    public final int H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public Set<Integer> f2804J;
    public Set<Integer> K;

    public abstract List<InterfaceC1007240cD1<List<? extends Aweme>>> LLLZIL();

    public abstract C1018020cUP LLLZL();

    @Override // X.C0YJ2
    public final /* synthetic */ void onStop() {
    }

    @Override // X.C0YJ2
    public final void onDestroy() {
        C883750Yew c883750Yew = this.G;
        if (c883750Yew != null) {
            c883750Yew.LIZIZ.clear();
        }
    }

    @Override // X.C0YJ2
    public final void onPause() {
        this.I = false;
        C883750Yew c883750Yew = this.G;
        if (c883750Yew != null) {
            c883750Yew.LIZJ();
        }
    }

    @Override // X.C0YJ2
    public final void onResume() {
        this.I = true;
        if (this.G != null) {
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "CellFeedAdapter_onResume");
            transmitHandler.post(new ARunnableS359S0100000_23(this, 2));
        }
    }

    @Override // X.AbstractC1328450kZ6
    public final boolean LLLZI(RecyclerView.ViewHolder viewHolder) {
        return viewHolder instanceof InterfaceC926540a6r;
    }

    @Override // X.AbstractC1334170kiK
    public final int LLLLIL(View view) {
        if (view == null) {
            return 0;
        }
        return (int) UIUtils.dip2Px(view.getContext(), 95.0f);
    }

    @Override // X.AbstractC1334170kiK
    public final void LLLLLL(InterfaceC1512505pI interfaceC1512505pI) {
        this.o = interfaceC1512505pI;
        AbstractC1017750cTy abstractC1017750cTy = this.E;
        if (abstractC1017750cTy != null) {
            abstractC1017750cTy.n = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void LLLLZ(List<Aweme> list) {
        super.LLLLZ(list);
        AbstractC1017750cTy abstractC1017750cTy = this.E;
        if (abstractC1017750cTy != null) {
            abstractC1017750cTy.n = false;
        }
    }

    public final Aweme LLLZLL(int i) {
        if (this.mItems == null || i < 0 || i >= getBasicItemCount() || i >= this.mItems.size()) {
            return null;
        }
        return (Aweme) this.mItems.get(i);
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        int i2;
        int basicItemViewType = super.getBasicItemViewType(i);
        if (basicItemViewType != 0) {
            return basicItemViewType;
        }
        if (this.x == null) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        return LLLZL().LIZLLL(i - i2, this.mItems);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1328450kZ6, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewDetachedFromWindow(viewHolder);
        int adapterPosition = viewHolder.getAdapterPosition();
        Set<Integer> set = this.K;
        if (set != null) {
            if (!((HashSet) set).contains(Integer.valueOf(adapterPosition)) && (viewHolder instanceof InterfaceC1017720cTv)) {
                ((InterfaceC1017720cTv) viewHolder).onDetachedFromWindow();
                ((HashSet) this.K).add(Integer.valueOf(adapterPosition));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void setData(List<Aweme> list) {
        super.setData(list);
        if (LLLZIL() != null) {
            for (InterfaceC1007240cD1<List<? extends Aweme>> interfaceC1007240cD1 : LLLZIL()) {
                if (interfaceC1007240cD1 != null) {
                    interfaceC1007240cD1.LIZIZ(list);
                }
            }
        }
        AbstractC1017750cTy abstractC1017750cTy = this.E;
        if (abstractC1017750cTy != null) {
            abstractC1017750cTy.n = false;
        }
        this.f2804J = new HashSet();
        this.K = new HashSet();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1328450kZ6, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        AbstractC1017750cTy abstractC1017750cTy;
        InterfaceC869940Xxl interfaceC869940Xxl;
        super.onViewAttachedToWindow(viewHolder);
        if ((viewHolder instanceof InterfaceC926540a6r) && (abstractC1017750cTy = this.E) != null && abstractC1017750cTy.getUserVisibleHint() && (interfaceC869940Xxl = this.F) != null) {
            interfaceC869940Xxl.LJFF(viewHolder);
        }
        int adapterPosition = viewHolder.getAdapterPosition();
        Set<Integer> set = this.f2804J;
        if (set != null) {
            if (!((HashSet) set).contains(Integer.valueOf(adapterPosition)) && (viewHolder instanceof InterfaceC1017720cTv)) {
                ((InterfaceC1017720cTv) viewHolder).k0();
                ((HashSet) this.f2804J).add(Integer.valueOf(adapterPosition));
            }
        }
    }

    @Override // X.AbstractC1331840keZ
    public final void LLLLZLL(int i, RecyclerView.ViewHolder viewHolder) {
        LLLZL().LJ(i, viewHolder, this.mItems, C1018110cUY.LIZIZ);
    }

    @Override // X.AbstractC1331840keZ
    public final RecyclerView.ViewHolder LLLLZLLIL(int i, ViewGroup viewGroup) {
        return LLLZL().LJFF(viewGroup, i);
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (LLLZL().LIZJ(getBasicItemViewType(i)) != null) {
            if (this.x != null && i != 0) {
                i--;
            }
            LLLLZLL(i, viewHolder);
            return;
        }
        super.onBindBasicViewHolder(viewHolder, i);
    }

    public AbstractC1017700cTt(AbstractC1017750cTy abstractC1017750cTy, String str, InterfaceC1477705jg interfaceC1477705jg, InterfaceC869940Xxl interfaceC869940Xxl, int i) {
        this.B = str;
        this.C = interfaceC1477705jg;
        this.E = abstractC1017750cTy;
        this.F = interfaceC869940Xxl;
        this.H = i;
        this.G = new C883750Yew(abstractC1017750cTy.e);
    }
}
