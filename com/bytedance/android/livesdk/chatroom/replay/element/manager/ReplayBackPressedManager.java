package com.bytedance.android.livesdk.chatroom.replay.element.manager;

import X.AbstractC1711206gF;
import X.C1704406f9;
import X.C1727506is;
import X.C1759506o2;
import X.InterfaceC1162204Zt;
import X.InterfaceC1759606o3;
import android.content.Context;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.ui.uistate.ReplayOrientationControlUIState;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayBackPressedManager {
    public static final Map<DataCenter, ReplayBackPressedManager> LIZJ = new LinkedHashMap();
    public final DataCenter LIZ;
    public InterfaceC1759606o3 LIZIZ;

    public ReplayBackPressedManager(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = dataCenter;
    }

    public final void LIZ(Context context) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtTl1;
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = this.LIZ;
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null) {
            if (replayDataContextLIZIZ.vl1().getValue().booleanValue()) {
                InterfaceC1759606o3 interfaceC1759606o3 = this.LIZIZ;
                if (interfaceC1759606o3 != null) {
                    interfaceC1759606o3.exit();
                    return;
                }
                return;
            }
            ReplayDataContext replayDataContextLIZIZ2 = C1704406f9.LIZIZ(this.LIZ);
            if (replayDataContextLIZIZ2 != null && (interfaceC1162204ZtTl1 = replayDataContextLIZIZ2.tl1()) != null && interfaceC1162204ZtTl1.getValue().booleanValue()) {
                InterfaceC1759606o3 interfaceC1759606o32 = this.LIZIZ;
                if (interfaceC1759606o32 == null) {
                    return;
                }
                interfaceC1759606o32.exit();
                return;
            }
            ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
            AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(C1759506o2.class);
            DataCenter dataCenter2 = this.LIZ;
            ALambdaS834S0100000_3 aLambdaS834S0100000_3 = new ALambdaS834S0100000_3(this, 131);
            abstractC1711206gFLIZ.getClass();
            Intrinsics.checkNotNullParameter(dataCenter2, "dataCenter");
            if (abstractC1711206gFLIZ.LJIIIIZZ() && abstractC1711206gFLIZ.LJIILIIL(4)) {
                if (context == null) {
                    return;
                }
                abstractC1711206gFLIZ.LIZ().LJFF(ReplayOrientationControlUIState.class).getClass();
                C1727506is.LIZ(1, 1);
                return;
            }
            aLambdaS834S0100000_3.invoke();
        }
    }
}
