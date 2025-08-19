package X;

import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.vscore_impl.paidlive.NewPaidLiveUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.04YJ, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04YJ implements InterfaceC929650aBs {
    public final DataCenter LIZ;

    @Override // X.InterfaceC929650aBs
    public final void getEpisodeId() {
    }

    @Override // X.InterfaceC929650aBs
    public final long getTicketId() {
        return NewPaidLiveUtils.LIZ.LJIJJLI(0L, this.LIZ);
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
            return NewPaidLiveUtils.LIZ.LJIIJ(this.LIZ);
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
    public final String getUserId() {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        try {
            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
                String currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
                if (currentUserIdStr != null) {
                    return currentUserIdStr;
                }
            }
            return "0";
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.pai.tra2.pai22", "gusid", "java/lang/NullPointerException", ProfileManager.VERSION);
            return "0";
        }
    }

    public C04YJ(DataCenter dataCenter) {
        this.LIZ = dataCenter;
    }
}
