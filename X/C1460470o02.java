package X;

import com.bytedance.android.live.room.api.panel.IPanelService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.0o02, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1460470o02 {
    public static final /* synthetic */ int LIZ = 0;

    public static C07YI LIZ(DataCenter dataCenter, long j) {
        IPanelService iPanelService = (IPanelService) ServiceManager.getService(IPanelService.class);
        if (iPanelService != null) {
            return iPanelService.getPanelManager(dataCenter, j);
        }
        return null;
    }
}
