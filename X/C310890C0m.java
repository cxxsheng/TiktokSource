package X;

import android.content.Context;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.videotalk.utils.panel.MultiLinkLynxEmojiPanelActionHandler;
import com.bytedance.android.live.liveinteract.voicechat.emoji.VideoTalkInteractEmojiPanel;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C0m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C310890C0m {
    public final Context LIZ;
    public final DataCenter LIZIZ;
    public final ILinkPlayerInfoBridge LIZJ;
    public boolean LIZLLL;
    public String LJ;

    public final InterfaceC310990C0w LIZ() {
        if (C295700Bbh.LIZ()) {
            MultiLinkLynxEmojiPanelActionHandler multiLinkLynxEmojiPanelActionHandler = MultiLinkLynxEmojiPanelActionHandler.a;
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.LIZJ;
            String str = this.LJ;
            multiLinkLynxEmojiPanelActionHandler.getClass();
            MultiLinkLynxEmojiPanelActionHandler.LJI(iLinkPlayerInfoBridge, str, false);
            return multiLinkLynxEmojiPanelActionHandler;
        }
        VideoTalkInteractEmojiPanel videoTalkInteractEmojiPanel = new VideoTalkInteractEmojiPanel(this.LIZ, this.LIZIZ, this.LIZJ);
        videoTalkInteractEmojiPanel.setRequestPage(this.LJ);
        videoTalkInteractEmojiPanel.setMIsCrossRoom(this.LIZLLL);
        C293140BUf multiPanelReportHelper = videoTalkInteractEmojiPanel.getMultiPanelReportHelper();
        if (multiPanelReportHelper == null) {
            return videoTalkInteractEmojiPanel;
        }
        multiPanelReportHelper.LIZ();
        multiPanelReportHelper.LIZLLL(this.LJ);
        return videoTalkInteractEmojiPanel;
    }

    public C310890C0m(Context context, DataCenter dataCenter, ILinkPlayerInfoBridge userInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        this.LIZ = context;
        this.LIZIZ = dataCenter;
        this.LIZJ = userInfo;
        this.LJ = "";
    }
}
