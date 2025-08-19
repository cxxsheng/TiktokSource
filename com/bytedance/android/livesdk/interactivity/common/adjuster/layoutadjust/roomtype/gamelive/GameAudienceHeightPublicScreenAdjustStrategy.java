package com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.roomtype.gamelive;

import X.C1480730oWi;
import X.C1592740rRN;
import X.C1593320rSJ;
import X.C1593460rSX;
import X.C1593880rTD;
import X.InterfaceC1593360rSN;
import X.InterfaceC1593430rSU;
import com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.adapter.LiveRoomEnvStateHolder;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

/* loaded from: classes27.dex */
public final class GameAudienceHeightPublicScreenAdjustStrategy implements InterfaceC1593360rSN {
    public static final GameAudienceHeightPublicScreenAdjustStrategy LIZIZ = new GameAudienceHeightPublicScreenAdjustStrategy();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(499));
    public static final C1592740rRN LIZLLL = C1592740rRN.LJ;

    @Override // X.InterfaceC1593410rSS
    public final String LIZLLL() {
        return "GameAudienceHeightPublicScreenAdjustStrategy";
    }

    public static C1593320rSJ LJ(int i, InterfaceC1593430rSU interfaceC1593430rSU, LiveRoomEnvStateHolder liveRoomEnvStateHolder) {
        String str;
        int iLIZ;
        if (C1593460rSX.LIZ(liveRoomEnvStateHolder, interfaceC1593430rSU)) {
            iLIZ = C1593460rSX.LIZJ(i, interfaceC1593430rSU, liveRoomEnvStateHolder, LIZLLL);
            str = "default";
        } else {
            str = liveRoomEnvStateHolder.A;
            iLIZ = C1480730oWi.LIZ() + liveRoomEnvStateHolder.z;
        }
        return new C1593320rSJ(iLIZ + C1593880rTD.LIZ, iLIZ, 0, C1593460rSX.LIZLLL(), str, 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x01a6  */
    @Override // X.InterfaceC1593360rSN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1593310rSI LIZ(int r19, int r20, X.InterfaceC1593430rSU r21, com.bytedance.android.livesdkapi.depend.model.live.Room r22, com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.adapter.LiveRoomEnvStateHolder r23) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.roomtype.gamelive.GameAudienceHeightPublicScreenAdjustStrategy.LIZ(int, int, X.0rSU, com.bytedance.android.livesdkapi.depend.model.live.Room, com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.adapter.LiveRoomEnvStateHolder):X.0rSI");
    }
}
