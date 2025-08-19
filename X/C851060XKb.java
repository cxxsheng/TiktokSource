package X;

import Y.ACListenerS21S0300000_20;
import Y.ACListenerS57S0100000_20;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XKb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C851060XKb extends RecyclerView.Adapter<C851070XKc> {
    public final String a;
    public final String b;
    public List<C851080XKd> c;
    public String d;
    public Long e;
    public boolean f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<C851080XKd> list = this.c;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public C851060XKb(String groupType, String secUserId) {
        Intrinsics.checkNotNullParameter(groupType, "groupType");
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
        this.a = groupType;
        this.b = secUserId;
        this.c = CollectionsKt__CollectionsKt.emptyList();
        this.e = 0L;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2b0d, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C851070XKc(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C851080XKd c851080XKd;
        C851070XKc holder = (C851070XKc) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<C851080XKd> list = this.c;
        if (list != null && (c851080XKd = list.get(i)) != null) {
            C851060XKb c851060XKb = holder.d;
            if (c851080XKd.LIZIZ == 1) {
                holder.b.setVisibility(0);
                holder.b.setText(UserNameUtils.LIZIZ(c851080XKd.LIZ, ""));
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(c851080XKd.LIZ.getAvatarMedium()));
                lightenImageRequestBuilderLoad.into(holder.a);
                lightenImageRequestBuilderLoad.display();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS21S0300000_20(c851060XKb, holder, c851080XKd, 20));
                User user = c851080XKd.LIZ;
                holder.itemView.getContext();
                C1830110xcE.LIZ(holder.c, user, true);
                return;
            }
            holder.b.setText("");
            holder.b.setVisibility(8);
            holder.c.setVisibility(8);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(R.drawable.__res_0x7f08501f);
            lightenImageRequestBuilderLoad2.into(holder.a);
            lightenImageRequestBuilderLoad2.display();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS57S0100000_20(holder, 111));
            return;
        }
        holder.getClass();
    }
}
