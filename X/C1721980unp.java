package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0unp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1721980unp extends C1722220uoD {
    @Override // X.C1722220uoD, X.AbstractC1722200uoB
    public final int LIZLLL() {
        return 44;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1721980unp(InputPanelParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.C1722220uoD, com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel.StateableShareChannel, X.AbstractC1722200uoB
    public final boolean LJII(Context context, Fragment fragment) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1719980ukb.LIZIZ(44, this.LIZ.LIZ.getConversationId());
        return super.LJII(context, null);
    }

    @Override // X.C1722220uoD, com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel.StateableShareChannel
    public final void LJIILLIIL(Context context, String groupId, String groupType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(groupType, "groupType");
        IMLog.i("the WindowShareChannel click jump to share window page");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://webview?url=https%3A%2F%2Falliance.jinritemai.com%2Fpages%2Fshare-fan-group-share-publish%3Fshould_full_screen%3D1%26hide_nav_bar%3D1%26from_type%3Dim-fan-group%26enter_from%3Dim-fan-group%26fan_group_id%3D");
        sb.append(groupId);
        sb.append("&status_bar_color=fff&status_font_dark=1&hide_close_btn=1&loading_bgcolor=fff&swipe_mode=2&should_full_screen=1&hide_nav_bar=1");
        String strRelease = StringBuilderCache.release(sb);
        IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
        if (proxy != null) {
            proxy.jumpToDeepLink(context, strRelease);
        }
    }

    @Override // X.C1722220uoD, com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel.StateableShareChannel
    public final void LJIIZILJ(Context context, int i, String groupId, String groupType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(groupType, "groupType");
        IMLog.LIZJ("the WindowShareChannel not allow reason");
        super.LJIIZILJ(context, i, groupId, groupType);
    }
}
