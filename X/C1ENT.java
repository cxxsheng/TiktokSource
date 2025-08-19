package X;

import Y.ACListenerS60S0200000_49;
import Y.AObjectS184S0100000_49;
import android.database.Observable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.network.NetworkStat;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.1ENT, reason: invalid class name */
/* loaded from: classes46.dex */
public abstract class C1ENT<T> extends C1AJ2<T, RecyclerView.ViewHolder> {
    public C2284441ENb<T> b;
    public final AObjectS184S0100000_49 c;
    public final AObjectS184S0100000_49 d;
    public final AObjectS184S0100000_49 e;
    public final AObjectS184S0100000_49 f;
    public final AObjectS184S0100000_49 g;
    public final AObjectS184S0100000_49 h;
    public NetworkStat.Status i;
    public NetworkStat.Status j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4795m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final C1ENT<T>.b q;

    public int LLLLLL() {
        return R.layout.__res_0x7f0d38ef;
    }

    public abstract int LLLLLLJ(Object obj);

    public abstract RecyclerView.ViewHolder LLLLLLLZIL(int i, ViewGroup viewGroup);

    public final int LLLLLJLJLL() {
        return super.getItemCount();
    }

    /* renamed from: X.1ENT$b */
    public class b extends Observable<RecyclerView.AdapterDataObserver> {
        public final void LIZ() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                C1ENT.this.getClass();
                ((RecyclerView.AdapterDataObserver) ((Observable) this).mObservers.get(size)).onChanged();
            }
        }

        public b() {
        }

        public final void LIZIZ(int i, int i2) {
            C1ENT.this.getClass();
            C1ENT.this.getClass();
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                C1ENT.this.getClass();
                ((RecyclerView.AdapterDataObserver) ((Observable) this).mObservers.get(size)).onItemRangeMoved(i, i2, 1);
            }
        }

        public final void LIZJ(int i, int i2) {
            C1ENT.this.getClass();
            int size = ((Observable) this).mObservers.size();
            while (true) {
                size--;
                if (size >= 0) {
                    C1ENT.this.getClass();
                    ((RecyclerView.AdapterDataObserver) ((Observable) this).mObservers.get(size)).onItemRangeChanged(i, i2, null);
                } else {
                    return;
                }
            }
        }

        public final void LIZLLL(int i, int i2) {
            C1ENT.this.getClass();
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                C1ENT.this.getClass();
                ((RecyclerView.AdapterDataObserver) ((Observable) this).mObservers.get(size)).onItemRangeInserted(i, i2);
            }
        }

        public final void LJ(int i, int i2) {
            C1ENT.this.getClass();
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                C1ENT.this.getClass();
                ((RecyclerView.AdapterDataObserver) ((Observable) this).mObservers.get(size)).onItemRangeRemoved(i, i2);
            }
        }
    }

    @Override // X.C1AJ2, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i;
        boolean zHasFooter = hasFooter();
        if (this.f4795m && this.n) {
            i = 1;
        } else {
            i = 0;
        }
        return super.getItemCount() + (zHasFooter ? 1 : 0) + (LLLLLLL() ? 1 : 0) + i;
    }

    public final boolean hasFooter() {
        if (!this.f4795m && super.getItemCount() != 0 && this.l && this.p) {
            return true;
        }
        return false;
    }

    public final boolean LLLLLLL() {
        NetworkStat.Status status;
        if (hasFooter() || !this.o || (status = this.j) == null) {
            return false;
        }
        if (status == NetworkStat.Status.SUCCESS) {
            NetworkStat.Status status2 = this.i;
            if (status2 != NetworkStat.Status.RUNNING && status2 != NetworkStat.Status.FAILED) {
                return false;
            }
            return true;
        }
        NetworkStat.Status status3 = NetworkStat.Status.FAILED;
        if (status != status3 || this.i != status3) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void registerAdapterDataObserver(RecyclerView.AdapterDataObserver adapterDataObserver) {
        this.q.registerObserver(adapterDataObserver);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void unregisterAdapterDataObserver(RecyclerView.AdapterDataObserver adapterDataObserver) {
        this.q.unregisterObserver(adapterDataObserver);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewAttachedToWindow(viewHolder);
        if (viewHolder instanceof C0BF6) {
            ((C0BF6) viewHolder).onViewAttachedToWindow();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewDetachedFromWindow(viewHolder);
        if (viewHolder instanceof C0BF6) {
            ((C0BF6) viewHolder).onViewDetachedFromWindow();
        }
    }

    public C289740BHd LLLLLILLIL(ViewGroup viewGroup) {
        return new C289740BHd(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d38f0, viewGroup, false));
    }

    public void LLLLLLZ(RecyclerView.ViewHolder viewHolder) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) viewHolder.itemView.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof C0BF6) {
            ((C0BF6) viewHolder).unbind();
        } else if (viewHolder instanceof C1ENW) {
            ((C1ENW) viewHolder).unbind();
        } else {
            if (!(viewHolder instanceof C1ENV)) {
                return;
            }
            viewHolder.getClass();
        }
    }

    public final void LLLLLLZZ(NetworkStat.Status status) {
        boolean z = this.k;
        this.i = status;
        boolean zLLLLLLL = LLLLLLL();
        int itemCount = super.getItemCount();
        if (!z) {
            if (zLLLLLLL) {
                notifyItemInserted(itemCount);
            }
        } else if (!zLLLLLLL) {
            notifyItemRemoved(getItemCount());
        } else {
            notifyItemRemoved(itemCount);
            notifyItemInserted(itemCount);
        }
        this.k = zLLLLLLL;
    }

    @Override // X.C1AJ2
    public T getItem(int i) {
        int itemCount = super.getItemCount();
        if (LLLLLLL() && i == itemCount) {
            return null;
        }
        if (hasFooter() && i == itemCount) {
            return null;
        }
        if ((this.f4795m && this.n && i == itemCount) || i < 0 || i >= super.getItemCount()) {
            return null;
        }
        return (T) super.getItem(i);
    }

    public C1ENT(DiffUtil.ItemCallback<T> itemCallback) {
        super(itemCallback);
        this.c = new AObjectS184S0100000_49((C1ENT) this, 17);
        this.d = new AObjectS184S0100000_49((C1ENT) this, 18);
        this.e = new AObjectS184S0100000_49((C1ENT) this, 22);
        this.f = new AObjectS184S0100000_49((C1ENT) this, 19);
        this.g = new AObjectS184S0100000_49((C1ENT) this, 20);
        this.h = new AObjectS184S0100000_49((C1ENT) this, 21);
        this.i = null;
        this.j = null;
        this.k = false;
        this.n = true;
        this.o = true;
        this.p = true;
        RecyclerView.AdapterDataObserver adapterDataObserver = new RecyclerView.AdapterDataObserver() { // from class: X.1ENX
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                this.LIZ.getClass();
                this.LIZ.q.LIZ();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i, int i2) {
                this.LIZ.getClass();
                this.LIZ.q.LIZLLL(i, i2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeRemoved(int i, int i2) {
                this.LIZ.getClass();
                this.LIZ.q.LJ(i, i2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2) {
                this.LIZ.getClass();
                C1ENT<T>.b bVar = this.LIZ.q;
                C1ENT.this.getClass();
                bVar.LIZJ(i, i2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeMoved(int i, int i2, int i3) {
                this.LIZ.getClass();
                this.LIZ.q.LIZIZ(i, i2);
            }
        };
        this.q = new b();
        super.registerAdapterDataObserver(adapterDataObserver);
    }

    public final void LLLLLZ(C2284441ENb<T> c2284441ENb) {
        C2284441ENb<T> c2284441ENb2 = this.b;
        if (c2284441ENb2 != null) {
            c2284441ENb2.j.removeObserver(this.c);
            this.b.d.removeObserver(this.d);
            this.b.e.removeObserver(this.e);
            this.b.h.removeObserver(this.f);
            this.b.g.removeObserver(this.g);
            this.b.i.removeObserver(this.h);
        }
        this.b = c2284441ENb;
        if (c2284441ENb == null) {
            return;
        }
        c2284441ENb.j.observeForever(this.c);
        c2284441ENb.d.observeForever(this.d);
        c2284441ENb.e.observeForever(this.e);
        c2284441ENb.h.observeForever(this.f);
        c2284441ENb.g.observeForever(this.g);
        c2284441ENb.i.observeForever(this.h);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        Object item;
        int itemCount = getItemCount() - 1;
        if (this.f4795m && this.n && i == 0) {
            return -1091641683;
        }
        if (LLLLLLL() && i == itemCount) {
            if (this.i == NetworkStat.Status.FAILED) {
                return -1091576149;
            }
            return -1091576148;
        }
        if (hasFooter() && i == itemCount) {
            return -559038737;
        }
        if (i >= super.getItemCount()) {
            return -8888;
        }
        if (i >= 0 && i < super.getItemCount()) {
            item = super.getItem(i);
        } else {
            item = null;
        }
        return LLLLLLJ(item);
    }

    public void LLLLLLLLLL(int i, RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof C0BF6) {
            T item = getItem(i);
            if (item instanceof C2284611ENs) {
                item.getClass();
                C0BF6 c0bf6 = (C0BF6) viewHolder;
                c0bf6.getClass();
                c0bf6.bind(null, i);
            } else {
                ((C0BF6) viewHolder).bind(item, i);
            }
            if (((C0BF6) viewHolder).h2()) {
                LLLLLLZ(viewHolder);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int itemViewType = getItemViewType(i);
        if (itemViewType == -559038738) {
            LLLLLLZ(viewHolder);
            return;
        }
        if (itemViewType == -559038737) {
            LLLLLLZ(viewHolder);
            return;
        }
        if (itemViewType != -1091576148 && itemViewType != -1091576149) {
            if (itemViewType == -1091641683) {
                LLLLLLZ(viewHolder);
                return;
            } else {
                LLLLLLLLLL(i, viewHolder);
                return;
            }
        }
        LLLLLLLLL(i, viewHolder);
    }

    public RecyclerView.ViewHolder LLLLLJIL(int i, ViewGroup viewGroup) {
        if (i == -1091576148) {
            if (LiveFlavorUtils.isDouyin) {
                return new C1ENU(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d3ad5, viewGroup, false));
            }
            return new C1ENW(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d38f3, viewGroup, false));
        }
        if (i == -1091576149) {
            return new C1ENV(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d38f1, viewGroup, false), this.b);
        }
        throw new RuntimeException("unknown footer type");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i != -559038738) {
            if (i == -559038737) {
                return LLLLLILLIL(viewGroup);
            }
            if (i != -1091576148 && i != -1091576149) {
                if (i == -1091641683) {
                    return new C289740BHd(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), LLLLLL(), viewGroup, false));
                }
                return LLLLLLLZIL(i, viewGroup);
            }
            return LLLLLJIL(i, viewGroup);
        }
        throw new RuntimeException("create your header view holder");
    }

    public void LLLLLLLLL(int i, RecyclerView.ViewHolder viewHolder) {
        boolean z;
        LLLLLLZ(viewHolder);
        if (viewHolder instanceof C1ENW) {
            ((C1ENW) viewHolder).h2(this.b.e);
            return;
        }
        if (!(viewHolder instanceof C1ENV)) {
            return;
        }
        C1ENV c1env = (C1ENV) viewHolder;
        if (!this.f4795m && super.getItemCount() != 0) {
            z = false;
        } else {
            z = true;
        }
        MutableLiveData<NetworkStat> mutableLiveData = this.b.d;
        c1env.getClass();
        NetworkStat value = mutableLiveData.getValue();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1env.itemView, R.id.y0w);
        LiveAccessibilityHelper.LIZIZ(c1env.itemView, "网络异常，点击重试", true);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        if (value != null && value.isFailed() && z) {
            layoutParams.height = -1;
            c1env.b.setVisibility(0);
            TextView textView = c1env.c;
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getResources(), R.color.__res_0x7f061e42));
            c1env.c.setText(R.string.__res_0x7f119467);
        } else {
            layoutParams.height = -2;
            c1env.b.setVisibility(8);
            TextView textView2 = c1env.c;
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView2.getResources(), R.color.__res_0x7f061e3f));
            c1env.c.setText(R.string.__res_0x7f119461);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1env.itemView, new ACListenerS60S0200000_49(c1env, 1));
    }
}
