package X;

import Y.ACListenerS16S0200000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04qC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1263304qC extends RecyclerView.Adapter<C1249904o2> {
    public final List<C1263504qE> a;
    public final Function1<Integer, Unit> b;
    public final Function1<Integer, Unit> c;
    public int d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public final void LLLLIL(int i) {
        if (i >= 0 && i < this.a.size()) {
            int i2 = this.d;
            if (i2 != -1 && i2 < this.a.size()) {
                this.a.get(i2).LIZJ = false;
                notifyItemChanged(i2);
            }
            this.a.get(i).LIZJ = true;
            notifyItemChanged(i);
            this.d = i;
            this.c.invoke(Integer.valueOf(i));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3847, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1249904o2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1249904o2 holder = (C1249904o2) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1263504qE c1263504qE = this.a.get(i);
        holder.a.setText(c1263504qE.LIZ);
        if (c1263504qE.LIZJ) {
            holder.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(holder.itemView.getContext(), android.R.color.white));
            holder.a.setTypeface(null, 1);
        } else {
            holder.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(holder.itemView.getContext(), android.R.color.darker_gray));
            holder.a.setTypeface(null, 0);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS16S0200000_2(holder, this, 1293));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1263304qC(List<C1263504qE> items, Function1<? super Integer, Unit> onItemClick, Function1<? super Integer, Unit> onTabSelected) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        Intrinsics.checkNotNullParameter(onTabSelected, "onTabSelected");
        this.a = items;
        this.b = onItemClick;
        this.c = onTabSelected;
        int i = -1;
        this.d = -1;
        Iterator<C1263504qE> it = items.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (it.next().LIZJ) {
                i = i2;
                break;
            }
            i2++;
        }
        this.d = i;
    }
}
