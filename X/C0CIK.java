package X;

import android.content.Context;
import android.os.BaseBundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridgeKt;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CIK, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CIK extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Context a;
    public List<? extends ILinkPlayerInfoBridge> b;
    public boolean c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (this.b.size() > 4) {
            return 4;
        }
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.b.size() != 4 || !this.c || i != 2) {
            return 0;
        }
        return 1;
    }

    public C0CIK(Context context, List<? extends ILinkPlayerInfoBridge> onlineUserList) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onlineUserList, "onlineUserList");
        this.a = context;
        this.b = onlineUserList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 1) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d3cdf, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0CIb
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                }
            };
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d3cde, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return new C0CIN(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        ILinkPlayerInfoBridge playerInfo = this.b.get(i);
        if (viewHolder instanceof C0CIN) {
            C0CIN c0cin = (C0CIN) viewHolder;
            c0cin.getClass();
            Intrinsics.checkNotNullParameter(playerInfo, "playerInfo");
            c0cin.d = playerInfo;
            HSImageView hSImageView = c0cin.a;
            IBaseUser user = playerInfo.getUser();
            Intrinsics.checkNotNull(user);
            ImageUtil.LJIIL(hSImageView, user.getAvatarThumb());
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge = c0cin.d;
            boolean z2 = false;
            if (iLinkPlayerInfoBridge != null && ILinkPlayerInfoBridgeKt.isTalking(iLinkPlayerInfoBridge)) {
                z = true;
            } else {
                z = false;
            }
            c0cin.i2(z);
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = c0cin.d;
            if (iLinkPlayerInfoBridge2 != null && iLinkPlayerInfoBridge2.getSilenceStatus() == 0) {
                z2 = true;
            }
            c0cin.h2(!z2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.size() == 0) {
            onBindViewHolder(holder, i);
            return;
        }
        if (holder instanceof C0CIN) {
            Object obj = payloads.get(payloads.size() - 1);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.os.Bundle");
            BaseBundle baseBundle = (BaseBundle) obj;
            for (String str : baseBundle.keySet()) {
                boolean z = false;
                if (Intrinsics.areEqual(str, "payload_key_talk_state_change")) {
                    C0CIN c0cin = (C0CIN) holder;
                    if (baseBundle.getInt("payload_key_talk_state_change") > 0) {
                        z = true;
                    }
                    c0cin.i2(z);
                } else if (Intrinsics.areEqual(str, "payload_key_mute_state_change")) {
                    C0CIN c0cin2 = (C0CIN) holder;
                    if (baseBundle.getInt("payload_key_mute_state_change") > 0) {
                        z = true;
                    }
                    c0cin2.h2(z);
                }
            }
        }
    }
}
