package X;

import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.videotalk.emoji.VideoTalkDynamicEmojiDialog;
import com.bytedance.android.live.liveinteract.videotalk.emoji.VoiceChatDynamicEmojiDialog;
import com.bytedance.android.live.liveinteract.videotalk.utils.panel.MultiLinkLynxEmojiPanelActionHandler;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C2F, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C2F {
    public Context LIZ;
    public DataCenter LIZIZ;
    public Boolean LIZJ;
    public String LIZLLL;
    public boolean LJ;
    public boolean LJFF;

    public final InterfaceC310990C0w LIZ() {
        int linkMode = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode();
        if (C270180Abd.LIZ(linkMode, 32)) {
            return LIZIZ();
        }
        if (C270180Abd.LIZ(linkMode, 8)) {
            return LIZJ();
        }
        return LIZJ();
    }

    public final void LIZLLL() {
        if (this.LIZ != null) {
            if (this.LIZIZ != null) {
                if (this.LIZJ != null) {
                    if (this.LIZLLL != null) {
                        return;
                    } else {
                        throw new IllegalArgumentException("call setRequestPage() before call build()");
                    }
                }
                throw new IllegalArgumentException("call setShowExtraButton() before call build()");
            }
            throw new IllegalArgumentException("call setDataCenter() before call build()");
        }
        throw new IllegalArgumentException("call setContext() before call build()");
    }

    public final InterfaceC310990C0w LIZIZ() {
        boolean zBooleanValue;
        InterfaceC310990C0w interfaceC310990C0w;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        LIZLLL();
        Context context = this.LIZ;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeZ = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        DataCenter dataCenter = this.LIZIZ;
        if (dataCenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter = null;
        }
        Boolean bool = this.LIZJ;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        C0C2H c0c2h = new C0C2H(context, dataCenter, zBooleanValue, this.LJFF);
        String requestPage = this.LIZLLL;
        if (requestPage == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestPage");
            requestPage = null;
        }
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        c0c2h.LJ = requestPage;
        if (C295700Bbh.LIZ()) {
            InterfaceC310990C0w interfaceC310990C0w2 = MultiLinkLynxEmojiPanelActionHandler.a;
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null) {
                iLinkPlayerInfoBridgeZ = linkUserInfoCenter.z(C309430Bxq.LJJJJZI(), C0C58.LJIIL().LJFF);
            }
            String str = c0c2h.LJ;
            boolean z = c0c2h.LIZJ;
            interfaceC310990C0w2.getClass();
            MultiLinkLynxEmojiPanelActionHandler.LJI(iLinkPlayerInfoBridgeZ, str, z);
            interfaceC310990C0w = interfaceC310990C0w2;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("new instance video talk dynamic from ");
            sb.append(c0c2h.LJ);
            ALogger.d("DynamicEmojiDialog Refactor VideoTalk", StringBuilderCache.release(sb));
            VideoTalkDynamicEmojiDialog videoTalkDynamicEmojiDialog = new VideoTalkDynamicEmojiDialog(c0c2h.LIZ, c0c2h.LIZIZ, c0c2h.LIZJ, c0c2h.LIZLLL);
            videoTalkDynamicEmojiDialog.setRequestPage(c0c2h.LJ);
            C293140BUf multiPanelReportHelper = videoTalkDynamicEmojiDialog.getMultiPanelReportHelper();
            interfaceC310990C0w = videoTalkDynamicEmojiDialog;
            if (multiPanelReportHelper != null) {
                multiPanelReportHelper.LIZ();
                multiPanelReportHelper.LIZLLL(c0c2h.LJ);
                return videoTalkDynamicEmojiDialog;
            }
        }
        return interfaceC310990C0w;
    }

    public final InterfaceC310990C0w LIZJ() {
        boolean zBooleanValue;
        InterfaceC310990C0w interfaceC310990C0w;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        LIZLLL();
        Context context = this.LIZ;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeZ = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        DataCenter dataCenter = this.LIZIZ;
        if (dataCenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter = null;
        }
        Boolean bool = this.LIZJ;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        C0C2I c0c2i = new C0C2I(context, dataCenter, zBooleanValue, this.LJ);
        String requestPage = this.LIZLLL;
        if (requestPage == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestPage");
            requestPage = null;
        }
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        c0c2i.LJ = requestPage;
        if (C295700Bbh.LIZ()) {
            InterfaceC310990C0w interfaceC310990C0w2 = MultiLinkLynxEmojiPanelActionHandler.a;
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null) {
                iLinkPlayerInfoBridgeZ = linkUserInfoCenter.z(C309430Bxq.LJJJJZI(), C0C58.LJIIL().LJFF);
            }
            String str = c0c2i.LJ;
            boolean z = c0c2i.LIZJ;
            interfaceC310990C0w2.getClass();
            MultiLinkLynxEmojiPanelActionHandler.LJI(iLinkPlayerInfoBridgeZ, str, z);
            interfaceC310990C0w = interfaceC310990C0w2;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("new instance voice chat dynamic from ");
            sb.append(c0c2i.LJ);
            ALogger.d("VoiceChatDynamicEmojiDialog", StringBuilderCache.release(sb));
            VoiceChatDynamicEmojiDialog voiceChatDynamicEmojiDialog = new VoiceChatDynamicEmojiDialog(c0c2i.LIZ, c0c2i.LIZIZ, c0c2i.LIZJ, c0c2i.LIZLLL);
            voiceChatDynamicEmojiDialog.setRequestPage(c0c2i.LJ);
            C293140BUf multiPanelReportHelper = voiceChatDynamicEmojiDialog.getMultiPanelReportHelper();
            interfaceC310990C0w = voiceChatDynamicEmojiDialog;
            if (multiPanelReportHelper != null) {
                multiPanelReportHelper.LIZ();
                multiPanelReportHelper.LIZLLL(c0c2i.LJ);
                return voiceChatDynamicEmojiDialog;
            }
        }
        return interfaceC310990C0w;
    }

    public final void LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    public final void LJFF(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZIZ = dataCenter;
    }

    public final void LJI(boolean z) {
        this.LIZJ = Boolean.valueOf(z);
    }
}
