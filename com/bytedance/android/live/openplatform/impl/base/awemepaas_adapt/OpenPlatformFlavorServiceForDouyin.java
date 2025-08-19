package com.bytedance.android.live.openplatform.impl.base.awemepaas_adapt;

import X.C04YG;
import X.InterfaceC1618680s7D;
import X.InterfaceC1702406ep;
import com.bytedance.android.livesdk.chatroom.RoomContext;

/* loaded from: classes25.dex */
public final class OpenPlatformFlavorServiceForDouyin implements IOpenPlatformFlavorService {
    public static volatile OpenPlatformFlavorServiceForDouyin LIZ;

    public static OpenPlatformFlavorServiceForDouyin LIZIZ() {
        if (LIZ == null) {
            synchronized (OpenPlatformFlavorServiceForDouyin.class) {
                if (LIZ == null) {
                    LIZ = new OpenPlatformFlavorServiceForDouyin();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.live.openplatform.impl.base.awemepaas_adapt.IOpenPlatformFlavorService
    public final int LIZ() {
        InterfaceC1702406ep<InterfaceC1618680s7D> interfaceC1702406epNl1;
        InterfaceC1618680s7D value = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702406epNl1 = roomContextLIZLLL.nl1()) != null) {
            value = interfaceC1702406epNl1.getValue();
        }
        if ((value instanceof InterfaceC1618680s7D) && value != null) {
            return value.E7();
        }
        return -1;
    }
}
