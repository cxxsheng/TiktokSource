package X;

import Y.ACListenerS9S0101000_4;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08RK, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08RK extends RecyclerView.Adapter<C08RL> {
    public final Function1<C1201910hH0, Unit> a;
    public final List<C1201910hH0> b = new ArrayList();
    public Integer c = -1;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C08RK(Function1<? super C1201910hH0, Unit> function1) {
        this.a = function1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2f08, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C08RL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C08RL holder = (C08RL) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.b.setText(((C1201910hH0) ((ArrayList) this.b).get(i)).LIZJ());
        holder.c.setText(((C1201910hH0) ((ArrayList) this.b).get(i)).LIZIZ());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS9S0101000_4(i, this, 6));
        if (Intrinsics.areEqual(this.c, ((C1201910hH0) ((ArrayList) this.b).get(i)).LIZLLL())) {
            holder.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(holder.itemView.getContext(), R.color.__res_0x7f0617eb));
            holder.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(holder.itemView.getContext(), R.color.__res_0x7f0617eb));
            holder.a.setImageResource(R.drawable.__res_0x7f082b96);
            holder.a.setImageTintList(ContextCompat.getColorStateList(holder.itemView.getContext(), R.color.__res_0x7f0617eb));
            return;
        }
        holder.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(holder.itemView.getContext(), R.color.__res_0x7f0617f4));
        holder.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(holder.itemView.getContext(), R.color.__res_0x7f0617f4));
        holder.a.setImageResource(R.drawable.__res_0x7f085345);
        holder.a.setImageTintList(ContextCompat.getColorStateList(holder.itemView.getContext(), R.color.__res_0x7f0617f3));
    }
}
