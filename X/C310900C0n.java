package X;

import android.content.Context;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.videotalk.utils.panel.MultiLinkLynxEmojiPanelActionHandler;
import com.bytedance.android.live.liveinteract.voicechat.emoji.VoiceChatInteractEmojiPanel;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C0n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C310900C0n {
    public final Context LIZ;
    public final DataCenter LIZIZ;
    public final ILinkPlayerInfoBridge LIZJ;
    public boolean LIZLLL;
    public String LJ;

    public final C0CDK LIZ() {
        if (C295700Bbh.LIZ()) {
            MultiLinkLynxEmojiPanelActionHandler multiLinkLynxEmojiPanelActionHandler = MultiLinkLynxEmojiPanelActionHandler.a;
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.LIZJ;
            String str = this.LJ;
            multiLinkLynxEmojiPanelActionHandler.getClass();
            MultiLinkLynxEmojiPanelActionHandler.LJI(iLinkPlayerInfoBridge, str, false);
            return multiLinkLynxEmojiPanelActionHandler;
        }
        VoiceChatInteractEmojiPanel voiceChatInteractEmojiPanel = new VoiceChatInteractEmojiPanel(this.LIZ, this.LIZIZ, this.LIZJ);
        voiceChatInteractEmojiPanel.setRequestPage(this.LJ);
        voiceChatInteractEmojiPanel.setMIsCrossRoom(this.LIZLLL);
        C293140BUf multiPanelReportHelper = voiceChatInteractEmojiPanel.getMultiPanelReportHelper();
        if (multiPanelReportHelper == null) {
            return voiceChatInteractEmojiPanel;
        }
        multiPanelReportHelper.LIZ();
        multiPanelReportHelper.LIZLLL(this.LJ);
        return voiceChatInteractEmojiPanel;
    }

    public C310900C0n(Context context, DataCenter dataCenter, ILinkPlayerInfoBridge userInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        this.LIZ = context;
        this.LIZIZ = dataCenter;
        this.LIZJ = userInfo;
        this.LJ = "";
    }
}
