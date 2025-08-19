package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.room.discovery.NetSpeedMonitorWidget;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.0QIU, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QIU {
    public String LIZ;
    public final /* synthetic */ NetSpeedMonitorWidget LIZIZ;

    public final String LIZ() {
        Integer num;
        int iIntValue;
        if (((C307070Bu2) ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getInteractAudienceService()).LJJIJL()) {
            return ProfileManager.VERSION;
        }
        DataCenter dataCenter = this.LIZIZ.dataCenter;
        if (dataCenter != null && (num = (Integer) dataCenter.get("data_link_state", (String) 0)) != null && (iIntValue = num.intValue()) != 0 && iIntValue != 2) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public C0QIU(NetSpeedMonitorWidget netSpeedMonitorWidget) {
        this.LIZIZ = netSpeedMonitorWidget;
    }
}
