package com.bytedance.android.live.revenue;

import X.InterfaceC1428520nAV;
import X.InterfaceC1610406Cd;
import X.InterfaceC1935207bH;
import X.InterfaceC1936107bQ;
import X.InterfaceC921420Zyb;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.live.revenue.RevenueServiceImpl")
/* loaded from: classes25.dex */
public interface ILiveRevenueService extends IService {
    InterfaceC1935207bH createLiveRoomInstance();

    InterfaceC1936107bQ createRevenueInstance(InterfaceC1935207bH interfaceC1935207bH);

    InterfaceC1428520nAV getHybridService();

    InterfaceC921420Zyb getRoomRequestService();

    InterfaceC1610406Cd getWidgetService();
}
