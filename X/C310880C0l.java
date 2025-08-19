package X;

import android.content.Context;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.liveinteract.videotalk.utils.panel.MultiLinkLynxEmojiPanelActionHandler;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.emoji.KtvRoomInteractEmojiPanel;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C0l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C310880C0l {
    public final Context LIZ;
    public final DataCenter LIZIZ;
    public final LinkPlayerInfo LIZJ;
    public String LIZLLL;

    public final C0CDK LIZ() {
        if (C295700Bbh.LIZ()) {
            MultiLinkLynxEmojiPanelActionHandler multiLinkLynxEmojiPanelActionHandler = MultiLinkLynxEmojiPanelActionHandler.a;
            LinkPlayerInfo linkPlayerInfo = this.LIZJ;
            String str = this.LIZLLL;
            multiLinkLynxEmojiPanelActionHandler.getClass();
            MultiLinkLynxEmojiPanelActionHandler.LJI(linkPlayerInfo, str, false);
            return multiLinkLynxEmojiPanelActionHandler;
        }
        KtvRoomInteractEmojiPanel ktvRoomInteractEmojiPanel = new KtvRoomInteractEmojiPanel(this.LIZ, this.LIZIZ, this.LIZJ);
        ktvRoomInteractEmojiPanel.setRequestPage(this.LIZLLL);
        ktvRoomInteractEmojiPanel.setMIsCrossRoom(false);
        C293140BUf multiPanelReportHelper = ktvRoomInteractEmojiPanel.getMultiPanelReportHelper();
        if (multiPanelReportHelper != null) {
            multiPanelReportHelper.LIZ();
            multiPanelReportHelper.LIZLLL(this.LIZLLL);
        }
        return ktvRoomInteractEmojiPanel;
    }

    public C310880C0l(Context context, DataCenter dataCenter, LinkPlayerInfo userInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        this.LIZ = context;
        this.LIZIZ = dataCenter;
        this.LIZJ = userInfo;
        this.LIZLLL = "";
    }
}
