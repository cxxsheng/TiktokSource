package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.model.DiamondCardContextState;
import com.bytedance.locallife.aweme.groupon.container.api.model.GrouponColumn;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bfs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C986690bfs extends RecyclerView.Adapter<AbstractC986660bfp> {
    public final C986730bfw a;
    public final List<C986590bfi> b;
    public final C986700bft c;
    public final TransmitHandler d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        AbstractC986660bfp holder = (AbstractC986660bfp) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        holder.onViewAttachedToWindow();
        holder.LLJJIJIL(new DiamondCardContextState(DiamondCardContextState.TriggerReason.INIT, null));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        AbstractC986660bfp holder = (AbstractC986660bfp) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        holder.onViewDetachedFromWindow();
        holder.u0(new DiamondCardContextState(DiamondCardContextState.TriggerReason.INIT, null));
    }

    public C986690bfs(C986730bfw vhContext) {
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.a = vhContext;
        this.b = new ArrayList();
        this.c = new C986700bft();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DiamondListAdapter_<init>_mainHandler");
        this.d = transmitHandler;
    }

    public final void LLLLIL(final List<? extends C986590bfi> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        final List<C986590bfi> list2 = this.b;
        DiffUtil.calculateDiff(new DiffUtil.Callback(list2, list) { // from class: X.0bfr
            public final List<C986590bfi> a;
            public final List<C986590bfi> b;

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                List<C986590bfi> list3 = this.b;
                if (list3 != null) {
                    return list3.size();
                }
                return 0;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                List<C986590bfi> list3 = this.a;
                if (list3 != null) {
                    return list3.size();
                }
                return 0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.a = list2;
                this.b = list;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                C986590bfi c986590bfi;
                List<C986590bfi> list3 = this.a;
                C986590bfi c986590bfi2 = null;
                if (list3 != null) {
                    c986590bfi = (C986590bfi) CollectionsKt___CollectionsKt.getOrNull(list3, i);
                } else {
                    c986590bfi = null;
                }
                List<C986590bfi> list4 = this.b;
                if (list4 != null) {
                    c986590bfi2 = (C986590bfi) CollectionsKt___CollectionsKt.getOrNull(list4, i2);
                }
                if (c986590bfi != null && c986590bfi.LIZ(c986590bfi, c986590bfi2)) {
                    return true;
                }
                return false;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                C986590bfi c986590bfi;
                List<C986590bfi> list3 = this.a;
                C986590bfi c986590bfi2 = null;
                if (list3 != null) {
                    c986590bfi = (C986590bfi) CollectionsKt___CollectionsKt.getOrNull(list3, i);
                } else {
                    c986590bfi = null;
                }
                List<C986590bfi> list4 = this.b;
                if (list4 != null) {
                    c986590bfi2 = (C986590bfi) CollectionsKt___CollectionsKt.getOrNull(list4, i2);
                }
                if (c986590bfi != null && c986590bfi.LIZIZ(c986590bfi, c986590bfi2)) {
                    return true;
                }
                return false;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final Object getChangePayload(int i, int i2) {
                C986590bfi c986590bfi;
                C986590bfi c986590bfi2;
                List<C986590bfi> list3 = this.a;
                if (list3 != null) {
                    c986590bfi = (C986590bfi) CollectionsKt___CollectionsKt.getOrNull(list3, i);
                } else {
                    c986590bfi = null;
                }
                List<C986590bfi> list4 = this.b;
                if (list4 != null) {
                    c986590bfi2 = (C986590bfi) CollectionsKt___CollectionsKt.getOrNull(list4, i2);
                } else {
                    c986590bfi2 = null;
                }
                if (c986590bfi == null || c986590bfi2 == null || !C984760bcl.LIZ(c986590bfi.c) || !C984760bcl.LIZ(c986590bfi2.c)) {
                    return null;
                }
                return new Object() { // from class: X.0bg0
                };
            }
        }, true).dispatchUpdatesTo(this);
        ((ArrayList) this.b).clear();
        ((ArrayList) this.b).addAll(list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        C986700bft c986700bft = this.c;
        C986590bfi c986590bfi = (C986590bfi) CollectionsKt___CollectionsKt.getOrNull(this.b, i);
        Iterator it = ((ArrayList) c986700bft.LIZ).iterator();
        while (it.hasNext()) {
            InterfaceC986710bfu interfaceC986710bfu = (InterfaceC986710bfu) it.next();
            if (interfaceC986710bfu.LIZIZ(c986590bfi)) {
                int iLIZJ = interfaceC986710bfu.LIZJ(c986590bfi);
                c986700bft.LIZIZ.put(Integer.valueOf(iLIZJ), interfaceC986710bfu);
                return iLIZJ;
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC986660bfp holder = (AbstractC986660bfp) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.h2((C986590bfi) CollectionsKt___CollectionsKt.getOrNull(this.b, i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        C986700bft c986700bft = this.c;
        C986730bfw vhContext = this.a;
        c986700bft.getClass();
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        InterfaceC986710bfu interfaceC986710bfu = c986700bft.LIZIZ.get(Integer.valueOf(i));
        if (interfaceC986710bfu != null) {
            return interfaceC986710bfu.LIZ(parent, vhContext);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2676, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C986640bfn(vhContext, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, GrouponColumn.FULL.getValue());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindViewHolder(holder, i, payloads);
    }
}
