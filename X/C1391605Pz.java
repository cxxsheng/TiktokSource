package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Pz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1391605Pz extends RecyclerView.Adapter<ViewOnClickListenerC1391505Py> {
    public final List<C1434605cj> a;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public C1391605Pz(List<C1434605cj> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.a = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1996, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new ViewOnClickListenerC1391505Py(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2;
        ViewOnClickListenerC1391505Py holder = (ViewOnClickListenerC1391505Py) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1434605cj c1434605cj = this.a.get(i);
        if (c1434605cj != null) {
            boolean z = true;
            if (i != this.a.size() - 1) {
                z = false;
            }
            holder.getClass();
            holder.e = c1434605cj;
            DmtTextView dmtTextView = holder.b;
            String str = c1434605cj.LIZ;
            if (Intrinsics.areEqual(str, "mentioned_by_user")) {
                i2 = R.string.__res_0x7f114444;
            } else {
                Intrinsics.areEqual(str, "send_by_group_owner");
                i2 = R.string.__res_0x7f1141b8;
            }
            dmtTextView.setText(i2);
            if (z) {
                holder.c.setVisibility(8);
            } else {
                holder.c.setVisibility(0);
            }
            holder.d.setSelected(Intrinsics.areEqual(c1434605cj.LIZIZ, ProfileManager.VERSION));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, holder);
        }
    }
}
