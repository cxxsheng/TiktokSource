package com.bytedance.android.live.room;

import X.C063S;
import X.C1140504Rk;
import X.C1689106cg;
import X.C1689206ch;
import X.InterfaceC1674506aK;
import X.InterfaceC277280An5;
import com.bytedance.android.live.core.arch.mvvm.Property;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.room.api.IAudienceRankService;
import com.bytedance.android.live.room.api.rank.IAudienceRankType;
import com.bytedance.android.live.room.util.AudienceViewInfo;
import com.bytedance.android.live.room.widget.LandscapeRankInfoWidget;
import com.bytedance.android.live.room.widget.LiveRoomAudienceWidget;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class AudienceRankService implements IAudienceRankService {
    @Override // com.bytedance.android.live.room.api.IAudienceRankService
    public List<InterfaceC277280An5> getAudienceRankNitaViewList() {
        return ArraysKt___ArraysKt.toList(AudienceViewInfo.values());
    }

    @Override // com.bytedance.android.live.room.api.IAudienceRankService
    public InterfaceC1674506aK createAudienceRankContext(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return new C1689106cg(dataCenter);
    }

    @Override // com.bytedance.android.live.room.api.IAudienceRankService
    public Class<? extends LiveRecyclableWidget> getAudienceRankWidget(IAudienceRankType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        int i = C063S.LIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return C1140504Rk.class;
            }
            return LandscapeRankInfoWidget.class;
        }
        return LiveRoomAudienceWidget.class;
    }

    @Override // com.bytedance.android.live.room.api.IAudienceRankService
    public Property<Long> getDynamicRoomMemberCount(DataCenter dataCenter, long j) {
        InterfaceC1674506aK interfaceC1674506aKLIZ = C1689206ch.LIZ();
        if (interfaceC1674506aKLIZ != null) {
            return interfaceC1674506aKLIZ.P41();
        }
        return null;
    }

    @Override // com.bytedance.android.live.room.api.IAudienceRankService
    public Property<Long> getRoomPCU(DataCenter dataCenter, long j) {
        InterfaceC1674506aK interfaceC1674506aKLIZ = C1689206ch.LIZ();
        if (interfaceC1674506aKLIZ != null) {
            return interfaceC1674506aKLIZ.ej1();
        }
        return null;
    }

    @Override // com.bytedance.android.live.room.api.IAudienceRankService
    public String getShareCountText(DataCenter dataCenter, long j) {
        InterfaceC1674506aK interfaceC1674506aKLIZ = C1689206ch.LIZ();
        if (interfaceC1674506aKLIZ != null) {
            return interfaceC1674506aKLIZ.EM();
        }
        return null;
    }
}
