package com.bytedance.android.livesdk.interactivity.api;

import X.C1455840nsZ;
import X.C1594250rTo;
import X.C1609940rt7;
import X.C1610000rtD;
import X.InterfaceC1602690rhQ;
import com.bytedance.android.live.room.api.experience.utils.PlatformExpUtils;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class InteractivityDegradeService implements IInteractivityDegradeService {
    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityDegradeService
    public InterfaceC1602690rhQ createDegradeManager(RoomContext roomContext) {
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        if (PlatformExpUtils.LIZ() && C1594250rTo.LIZ.getValue().booleanValue() && C1455840nsZ.LIZ() && roomContext.isAnchor().getValue().booleanValue()) {
            return new C1610000rtD();
        }
        if (PlatformExpUtils.LIZ() && C1594250rTo.LIZ.getValue().booleanValue() && !roomContext.isAnchor().getValue().booleanValue()) {
            return new C1610000rtD();
        }
        return new C1609940rt7();
    }
}
