package X;

import Y.ACListenerS17S0200000_3;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ffo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1140410ffo extends RecyclerView.Adapter<C1095580eVV> {
    public final List<AbstractC1140420ffp> a;
    public final InterfaceC1657406Uf b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public C1140410ffo(List inviteChannelList, C1839260xqz onChannelClickListener) {
        Intrinsics.checkNotNullParameter(inviteChannelList, "inviteChannelList");
        Intrinsics.checkNotNullParameter(onChannelClickListener, "onChannelClickListener");
        this.a = inviteChannelList;
        this.b = onChannelClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        AbstractC1140420ffp channel = this.a.get(i);
        holder.getClass();
        Intrinsics.checkNotNullParameter(channel, "channel");
        holder.itemView.setTag(channel);
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.x0v)).setImageResource(channel.LIZIZ);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.x0w)).setText(channel.LIZJ);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final View viewInflate = View.inflate(parent.getContext(), R.layout.__res_0x7f0d1b42, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, new ViewGroup.LayoutParams(UExKt.LIZIZ(74), -2));
        Intrinsics.checkNotNull(viewInflate);
        RecyclerView.ViewHolder viewHolder = new RecyclerView.ViewHolder(viewInflate) { // from class: X.0eVV
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewInflate);
                Intrinsics.checkNotNullParameter(viewInflate, "itemView");
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS17S0200000_3(this, viewInflate, 73));
        return viewHolder;
    }
}
