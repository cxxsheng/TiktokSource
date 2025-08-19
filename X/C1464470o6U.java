package X;

import Y.ACListenerS16S0200000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.opengame.view.OPPluginMoreDialog;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o6U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1464470o6U extends RecyclerView.Adapter<C783830UiA> {
    public final OPPluginMoreDialog a;
    public final List<C1464500o6X> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    public final void LLLLJI(List<C1464500o6X> newList) {
        Intrinsics.checkNotNullParameter(newList, "newList");
        this.b.clear();
        this.b.addAll(newList);
        notifyDataSetChanged();
    }

    public C1464470o6U(OPPluginMoreDialog dialog, List<C1464500o6X> items) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(items, "items");
        this.a = dialog;
        this.b = items;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d4004, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C783830UiA(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLIL, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(C783830UiA holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1464500o6X c1464500o6X = this.b.get(i);
        int i2 = c1464500o6X.LIZ;
        if (i2 != 8 && i2 != 12) {
            holder.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#000000"));
        } else {
            holder.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
        }
        holder.a.setText(c1464500o6X.LIZIZ);
        holder.b.setImageResource(c1464500o6X.LIZJ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS16S0200000_2(c1464500o6X, this, 70));
    }
}
