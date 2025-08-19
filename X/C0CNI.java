package X;

import android.content.Context;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.livepkaudience.emoji.LinkPKAudienceInteractEmojiPanel;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CNI, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CNI {
    @JvmStatic
    public static LinkPKAudienceInteractEmojiPanel LIZ(Context context, DataCenter dataCenter, LinkPlayerInfo userInfo, String requestPage, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        LinkPKAudienceInteractEmojiPanel linkPKAudienceInteractEmojiPanel = new LinkPKAudienceInteractEmojiPanel(context, dataCenter, userInfo, z);
        linkPKAudienceInteractEmojiPanel.setRequestPage(requestPage);
        return linkPKAudienceInteractEmojiPanel;
    }
}
