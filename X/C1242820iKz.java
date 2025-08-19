package X;

import com.bytedance.timon.network.api.v2.INetworkUpgradePanel;
import com.bytedance.timon.network.impl.v2.UpgradeV2Panel;
import com.ss.android.ugc.MonsterSingleTon;

/* renamed from: X.0iKz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1242820iKz {
    public static final INetworkUpgradePanel LIZ;
    public static final boolean LIZIZ;

    static {
        INetworkUpgradePanel iNetworkUpgradePanelLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INetworkUpgradePanel.class, false);
        if (serviceFromMap != null) {
            iNetworkUpgradePanelLIZIZ = (INetworkUpgradePanel) serviceFromMap;
        } else {
            iNetworkUpgradePanelLIZIZ = UpgradeV2Panel.LIZIZ();
        }
        LIZ = iNetworkUpgradePanelLIZIZ;
        LIZIZ = iNetworkUpgradePanelLIZIZ.LIZ();
    }
}
