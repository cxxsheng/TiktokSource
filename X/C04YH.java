package X;

import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.04YH, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04YH implements InterfaceC929650aBs {
    public final DataCenter LIZ;

    @Override // X.InterfaceC929650aBs
    public final void getEpisodeId() {
    }

    @Override // X.InterfaceC929650aBs
    public final String H() {
        if (C07NN.LIZLLL(this.LIZ).ch()) {
            return "paid_room";
        }
        return "";
    }

    @Override // X.InterfaceC929650aBs
    public final String LIZ() {
        Room room;
        DataCenter dataCenter = this.LIZ;
        if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null && room.isMergeVSRoom()) {
            return "true";
        }
        return "false";
    }

    @Override // X.InterfaceC929650aBs
    public final String LIZIZ() {
        if (C07NN.LIZLLL(this.LIZ).ch()) {
            return C07NN.LIZLLL(this.LIZ).LIZJ().LJIIJ(this.LIZ);
        }
        return "regular";
    }

    @Override // X.InterfaceC929650aBs
    public final String LIZJ() {
        if (C07NN.LIZLLL(this.LIZ).ch()) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    @Override // X.InterfaceC929650aBs
    public final String getRoomId() {
        Room room;
        String string;
        DataCenter dataCenter = this.LIZ;
        if (dataCenter == null || (room = DataCenterExtensionsKt.room(dataCenter)) == null || (string = Long.valueOf(room.getId()).toString()) == null) {
            return "";
        }
        return string;
    }

    @Override // X.InterfaceC929650aBs
    public final long getTicketId() {
        return C07NN.LIZLLL(this.LIZ).LIZJ().LJIJJLI(0L, this.LIZ);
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.pai.pai21", "gusid", "java/lang/NullPointerException", ProfileManager.VERSION);
            return "0";
        }
    }

    public C04YH(DataCenter dataCenter) {
        this.LIZ = dataCenter;
    }
}
