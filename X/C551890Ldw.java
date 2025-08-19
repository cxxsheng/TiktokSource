package X;

import Y.ACListenerS7S0201000_13;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.discovery.model.Channel;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ldw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C551890Ldw extends RecyclerView.Adapter<C551900Ldx> {
    public final ArrayList<Channel> a = new ArrayList<>();
    public int b;
    public InterfaceC549290LZk c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d360e, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C551900Ldx(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        UrlModel channelIcon;
        String channelName;
        C551900Ldx holder = (C551900Ldx) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Channel channel = this.a.get(i);
        Intrinsics.checkNotNullExpressionValue(channel, "get(...)");
        Channel channel2 = channel;
        if (this.b == i) {
            z = true;
        } else {
            z = false;
        }
        UiExtKt.LJJIFFI(holder.b, z);
        String channelName2 = null;
        if (channel2 != null) {
            channelIcon = channel2.getChannelIcon();
        } else {
            channelIcon = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(channelIcon));
        Intrinsics.checkNotNullExpressionValue(lightenImageRequestBuilderLoad, "load(...)");
        int[] iArrLIZ = C10K4.LIZ(201);
        if (iArrLIZ != null) {
            lightenImageRequestBuilderLoad.LIZLLL(iArrLIZ);
        }
        lightenImageRequestBuilderLoad.into(holder.c);
        lightenImageRequestBuilderLoad.callerId("channelIcon");
        lightenImageRequestBuilderLoad.display();
        holder.d.getPaint().setFakeBoldText(z);
        TextView textView = holder.d;
        if (channel2 != null) {
            channelName2 = channel2.getChannelName();
        }
        textView.setText(channelName2);
        if (channel2 != null && (channelName = channel2.getChannelName()) != null && channelName.length() > 6) {
            holder.d.setTextSize(1, 12.0f);
        } else {
            holder.d.setTextSize(1, 14.0f);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.a, new ACListenerS7S0201000_13(this, channel2, i, 5));
    }
}
