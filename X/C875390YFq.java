package X;

import Y.ACListenerS34S0200000_21;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.livereservation.LiveReservationSlotView;
import com.ss.android.ugc.aweme.discover.model.LiveReservationUser;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YFq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C875390YFq extends RecyclerView.Adapter<C875380YFp> {
    public final List<LiveReservationUser> a = new ArrayList();
    public ItemMobParam b;
    public boolean c;
    public final /* synthetic */ LiveReservationSlotView d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    public C875390YFq(LiveReservationSlotView liveReservationSlotView) {
        this.d = liveReservationSlotView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.d.getContext()), this.d.getItemStrategy().LJ(), parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C875380YFp(this.d.getItemStrategy().getItemWidth(), this.d.getItemStrategy().getItemHeight(), this.d.getItemStrategy().LIZLLL(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C875380YFp holder = (C875380YFp) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i >= 0 && i < ((ArrayList) this.a).size()) {
            LiveReservationUser liveReservationUser = (LiveReservationUser) ((ArrayList) this.a).get(i);
            ItemMobParam itemMobParam = this.b;
            boolean z = this.c;
            holder.getClass();
            Intrinsics.checkNotNullParameter(liveReservationUser, "liveReservationUser");
            holder.a = liveReservationUser;
            holder.b = Integer.valueOf(i);
            holder.c = itemMobParam;
            if (z) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.n_t_res_0x7f0a5f91).setVisibility(8);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.n_t_res_0x7f0a5f91).setVisibility(0);
                ((C0YGL) holder.d.getValue()).LIZ(liveReservationUser);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS34S0200000_21(liveReservationUser, holder, 32));
            String nickname = liveReservationUser.getNickname();
            String str = "";
            if (nickname == null) {
                nickname = "";
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.ob2)).setText(nickname);
            String time = liveReservationUser.getTime();
            if (time != null) {
                str = time;
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.time)).setText(str);
            holder.h2(liveReservationUser);
        }
    }
}
