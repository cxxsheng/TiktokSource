package com.bytedance.android.live.room.api;

import X.InterfaceC1674506aK;
import X.InterfaceC277280An5;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.arch.mvvm.Property;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.room.api.rank.IAudienceRankType;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.List;

@ServiceLookup("com.bytedance.android.live.room.AudienceRankService")
/* loaded from: classes34.dex */
public interface IAudienceRankService extends IService {
    InterfaceC1674506aK createAudienceRankContext(DataCenter dataCenter);

    List<InterfaceC277280An5> getAudienceRankNitaViewList();

    Class<? extends LiveRecyclableWidget> getAudienceRankWidget(IAudienceRankType iAudienceRankType);

    Property<Long> getDynamicRoomMemberCount(DataCenter dataCenter, long j);

    Property<Long> getRoomPCU(DataCenter dataCenter, long j);

    String getShareCountText(DataCenter dataCenter, long j);
}
