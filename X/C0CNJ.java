package X;

import android.content.Context;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.livepkaudience.emoji.LinkPKGameInteractPanel;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CNJ, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CNJ {
    @JvmStatic
    public static LinkPKGameInteractPanel LIZ(Context context, DataCenter dataCenter, LinkPlayerInfo userInfo, String requestPage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        LinkPKGameInteractPanel linkPKGameInteractPanel = new LinkPKGameInteractPanel(context, dataCenter, userInfo);
        linkPKGameInteractPanel.setRequestPage(requestPage);
        return linkPKGameInteractPanel;
    }
}
