package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniapp_api.model.AddressInfo;
import com.ss.android.ugc.aweme.miniapp_impl.address.AddressListActivity;
import java.util.List;

/* renamed from: X.16bf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20850016bf extends RecyclerView.Adapter<C20850116bg> {
    public final List<AddressInfo> a;
    public final AddressListActivity b;
    public int c;
    public final C20850316bi d = new C20850316bi(this);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<AddressInfo> list = this.a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public C20850016bf(AddressListActivity addressListActivity, List<AddressInfo> list) {
        this.b = addressListActivity;
        this.a = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C20850116bg(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e35, viewGroup, false), this.a, this.b, this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        C20850116bg c20850116bg = (C20850116bg) viewHolder;
        AddressInfo addressInfo = this.a.get(i);
        if (this.c == i) {
            z = true;
        } else {
            z = false;
        }
        addressInfo.setCheckState(z);
        C20850316bi c20850316bi = this.d;
        c20850116bg.a.setText(addressInfo.getName());
        c20850116bg.b.setText(addressInfo.getTelephone());
        c20850116bg.d.setChecked(addressInfo.isCheckState());
        TextView textView = c20850116bg.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(addressInfo.getProvince());
        sb.append(" ");
        sb.append(addressInfo.getCity());
        sb.append(" ");
        sb.append(addressInfo.getDistrict());
        sb.append(" ");
        sb.append(addressInfo.getAddress());
        textView.setText(StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c20850116bg.itemView, new ACListenerS40S0100000_2(c20850116bg, 4671));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c20850116bg.e, new ACListenerS16S0200000_2(addressInfo, c20850116bg, 1291));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c20850116bg.g, new ACListenerS16S0200000_2(addressInfo, c20850116bg, 1292));
        C20850216bh c20850216bh = new C20850216bh(c20850116bg, addressInfo, c20850316bi);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c20850116bg.f, c20850216bh);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c20850116bg.h, c20850216bh);
    }
}
