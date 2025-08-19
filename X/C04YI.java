package X;

import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.04YI, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04YI implements InterfaceC929650aBs {
    public long LIZ;
    public String LIZIZ = "";

    @Override // X.InterfaceC929650aBs
    public final String H() {
        return "";
    }

    @Override // X.InterfaceC929650aBs
    public final String LIZ() {
        return "false";
    }

    @Override // X.InterfaceC929650aBs
    public final String LIZIZ() {
        return "regular";
    }

    @Override // X.InterfaceC929650aBs
    public final String LIZJ() {
        return "0";
    }

    @Override // X.InterfaceC929650aBs
    public final void getEpisodeId() {
    }

    @Override // X.InterfaceC929650aBs
    public final String getRoomId() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC929650aBs
    public final long getTicketId() {
        return this.LIZ;
    }

    @Override // X.InterfaceC929650aBs
    public final String getUserId() {
        InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ;
        try {
            C04QB hostService = TTLiveSDKContext.getHostService();
            if (hostService != null && (interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) hostService).LJIIIIZZ()) != null) {
                String currentUserIdStr = interfaceC1485280oe3LJIIIIZZ.getCurrentUserIdStr();
                if (currentUserIdStr != null) {
                    return currentUserIdStr;
                }
            }
            return "0";
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.sha.pai16", "gusid", "java/lang/NullPointerException", ProfileManager.VERSION);
            return "0";
        }
    }
}
