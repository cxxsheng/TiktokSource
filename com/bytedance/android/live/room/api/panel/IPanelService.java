package com.bytedance.android.live.room.api.panel;

import X.C07YI;
import X.C1627510sLS;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.ies.sdk.widgets.DataCenter;

@ServiceLookup("com.bytedance.android.live.panel.PanelService")
/* loaded from: classes25.dex */
public interface IPanelService extends IService {
    C1627510sLS createPanelManager(C1627510sLS c1627510sLS);

    C07YI getPanelManager(C1627510sLS c1627510sLS);

    C07YI getPanelManager(DataCenter dataCenter, long j);
}
