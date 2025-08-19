package X;

import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.videotalk.utils.panel.MultiLinkLynxEmojiPanelActionHandler;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.emoji.KtvRoomDynamicEmojiDialog;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C2G, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C2G {
    public Context LIZ;
    public DataCenter LIZIZ;
    public Boolean LIZJ;
    public String LIZLLL;

    public final InterfaceC310990C0w LIZ() {
        boolean zBooleanValue;
        InterfaceC310990C0w interfaceC310990C0w;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        Context context = this.LIZ;
        if (context != null) {
            DataCenter dataCenter = this.LIZIZ;
            if (dataCenter != null) {
                if (this.LIZJ != null) {
                    if (this.LIZLLL != null) {
                        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeZ = null;
                        Boolean bool = this.LIZJ;
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        C0C2J c0c2j = new C0C2J(context, dataCenter, zBooleanValue);
                        String requestPage = this.LIZLLL;
                        if (requestPage == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("requestPage");
                            requestPage = null;
                        }
                        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
                        c0c2j.LIZLLL = requestPage;
                        if (C295700Bbh.LIZ()) {
                            InterfaceC310990C0w interfaceC310990C0w2 = MultiLinkLynxEmojiPanelActionHandler.a;
                            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                            if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null) {
                                iLinkPlayerInfoBridgeZ = linkUserInfoCenter.z(C309430Bxq.LJJJJZI(), C0C58.LJIIL().LJFF);
                            }
                            String str = c0c2j.LIZLLL;
                            boolean z = c0c2j.LIZJ;
                            interfaceC310990C0w2.getClass();
                            MultiLinkLynxEmojiPanelActionHandler.LJI(iLinkPlayerInfoBridgeZ, str, z);
                            interfaceC310990C0w = interfaceC310990C0w2;
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("new instance voice chat dynamic from ");
                            sb.append(c0c2j.LIZLLL);
                            ALogger.d("KtvRoomDynamicEmojiDialog", StringBuilderCache.release(sb));
                            KtvRoomDynamicEmojiDialog ktvRoomDynamicEmojiDialog = new KtvRoomDynamicEmojiDialog(c0c2j.LIZ, c0c2j.LIZIZ, c0c2j.LIZJ);
                            ktvRoomDynamicEmojiDialog.setRequestPage(c0c2j.LIZLLL);
                            C293140BUf multiPanelReportHelper = ktvRoomDynamicEmojiDialog.getMultiPanelReportHelper();
                            interfaceC310990C0w = ktvRoomDynamicEmojiDialog;
                            if (multiPanelReportHelper != null) {
                                multiPanelReportHelper.LIZ();
                                multiPanelReportHelper.LIZLLL(c0c2j.LIZLLL);
                                return ktvRoomDynamicEmojiDialog;
                            }
                        }
                        return interfaceC310990C0w;
                    }
                    throw new IllegalArgumentException("call setRequestPage() before call build()");
                }
                throw new IllegalArgumentException("call setShowExtraButton() before call build()");
            }
            throw new IllegalArgumentException("call setDataCenter() before call build()");
        }
        throw new IllegalArgumentException("call setContext() before call build()");
    }

    public final void LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    public final void LIZJ(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZIZ = dataCenter;
    }
}
