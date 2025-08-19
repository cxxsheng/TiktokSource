package X;

import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.xtab.newtab.view.LiveMultiTabScene;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aFf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C932000aFf extends RecyclerView.Adapter<AbstractC932020aFh> {
    public final InterfaceC931920aFX a;
    public final String b = "MainLiveMultiTabAdapter";
    public final List<C0APH> c = new ArrayList();
    public LiveMultiTabScene d;
    public InterfaceC930530aDI e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        AbstractC932020aFh holder = (AbstractC932020aFh) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        holder.onCellShow();
    }

    public C932000aFf(InterfaceC931920aFX interfaceC931920aFX) {
        this.a = interfaceC931920aFX;
    }

    public final void LLLLIL(List<? extends C0APH> newData, boolean z) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        ((ArrayList) this.c).clear();
        ((ArrayList) this.c).addAll(newData);
        if (z) {
            notifyDataSetChanged();
            String str = this.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notify all multitab change! cur Data size: ");
            sb.append(((ArrayList) this.c).size());
            C932530aGW.LJ(str, StringBuilderCache.release(sb));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        RecyclerView.ViewHolder viewHolderBK0;
        Intrinsics.checkNotNullParameter(parent, "parent");
        InterfaceC930530aDI interfaceC930530aDI = this.e;
        if (interfaceC930530aDI != null) {
            viewHolderBK0 = interfaceC930530aDI.bK0(i, "multi_tab");
        } else {
            viewHolderBK0 = null;
        }
        if (!(viewHolderBK0 instanceof AbstractC932020aFh)) {
            int i2 = C932030aFi.h;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d23a2, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C932030aFi(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        return viewHolderBK0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        AbstractC932020aFh holder = (AbstractC932020aFh) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C0APH c0aph = (C0APH) ((ArrayList) this.c).get(i);
        InterfaceC931920aFX interfaceC931920aFX = this.a;
        holder.a = c0aph;
        holder.b = interfaceC931920aFX;
        if (c0aph != null && !c0aph.LJIIL) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C933550aIA.LIZ.getClass();
            if (C933550aIA.LJI <= 0) {
                C933550aIA.LJI = SystemClock.elapsedRealtime() - C933550aIA.LIZJ;
                C933550aIA.LJII();
            }
        }
        C933550aIA.LIZ.getClass();
        if (C933550aIA.LJJJJJL > 0 && !C933550aIA.LJJJJLI) {
            RunnableC931700aFB runnableC931700aFB = RunnableC931700aFB.a;
            C933550aIA.LJJJJLI = true;
            AsyncStackHandler.postAtFrontOfQueue(ThreadUtils.getMainThreadHandler(), runnableC931700aFB);
        }
        holder.c = this.d;
        holder.bind();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        AbstractC932020aFh holder = (AbstractC932020aFh) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            super.onBindViewHolder(holder, i, payloads);
            return;
        }
        boolean z = false;
        if (!Intrinsics.areEqual("main_live_tab_partial_update", payloads.get(0))) {
            return;
        }
        C0APH c0aph = (C0APH) ((ArrayList) this.c).get(i);
        InterfaceC931920aFX interfaceC931920aFX = this.a;
        holder.a = c0aph;
        holder.b = interfaceC931920aFX;
        if (c0aph != null && !c0aph.LJIIL) {
            z = true;
        }
        if (z) {
            C933550aIA.LIZ.getClass();
            if (C933550aIA.LJI <= 0) {
                C933550aIA.LJI = SystemClock.elapsedRealtime() - C933550aIA.LIZJ;
                C933550aIA.LJII();
            }
        }
        C933550aIA.LIZ.getClass();
        if (C933550aIA.LJJJJJL > 0 && !C933550aIA.LJJJJLI) {
            RunnableC931700aFB runnableC931700aFB = RunnableC931700aFB.a;
            C933550aIA.LJJJJLI = true;
            AsyncStackHandler.postAtFrontOfQueue(ThreadUtils.getMainThreadHandler(), runnableC931700aFB);
        }
        holder.i2();
    }
}
