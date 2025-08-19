package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity;
import com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketSpringDetailHeaderViewHolder;
import com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketSpringGroupDetailHeaderViewHolder;
import com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketSpringSingleDetailHeaderViewHolder;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketDetailViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AXu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2185311AXu {
    public static RedPacketSpringDetailHeaderViewHolder LIZ(ViewGroup parent) {
        RedPacketReceiveActivity redPacketReceiveActivity;
        RedPacketDetailViewModel redPacketDetailViewModelY3;
        Conversation conversation;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Boolean boolValueOf = null;
        if ((context instanceof RedPacketReceiveActivity) && (redPacketReceiveActivity = (RedPacketReceiveActivity) context) != null && (redPacketDetailViewModelY3 = redPacketReceiveActivity.Y3()) != null && (conversation = (Conversation) redPacketDetailViewModelY3.f10307t.getValue()) != null) {
            boolValueOf = Boolean.valueOf(conversation.isSingleChat());
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1b26, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new RedPacketSpringSingleDetailHeaderViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1b20, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return new RedPacketSpringGroupDetailHeaderViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
    }
}
