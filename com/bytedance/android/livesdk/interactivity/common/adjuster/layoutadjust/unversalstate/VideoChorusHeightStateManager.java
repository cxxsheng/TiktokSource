package com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.unversalstate;

import X.C061G;
import X.C1593310rSI;
import X.C1593530rSe;
import X.C1598090ra0;
import X.C1621630sBy;
import X.C631900Ojh;
import X.C631910Oji;
import X.InterfaceC1162204Zt;
import X.InterfaceC1593330rSK;
import X.InterfaceC1593430rSU;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.adapter.LiveRoomEnvStateHolder;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class VideoChorusHeightStateManager implements InterfaceC1593330rSK {
    public static final VideoChorusHeightStateManager LIZIZ = new VideoChorusHeightStateManager();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(318));
    public static final int LIZLLL;

    @Override // X.InterfaceC1593410rSS
    public final String LIZLLL() {
        return "VideoChorusHeightAdjust";
    }

    static {
        C1593530rSe.A.getClass();
        LIZLLL = C1593530rSe.D;
    }

    @Override // X.InterfaceC1593330rSK
    public final boolean LIZJ(LiveRoomEnvStateHolder roomStatus) {
        Intrinsics.checkNotNullParameter(roomStatus, "roomStatus");
        return roomStatus.LJJJLIIL();
    }

    @Override // X.InterfaceC1593330rSK
    public final C1593310rSI LIZ(int i, int i2, InterfaceC1593430rSU uiContext, Room room, LiveRoomEnvStateHolder roomStatus) {
        int iMin;
        float f;
        float fFloatValue;
        InterfaceC1162204Zt<C1598090ra0> interfaceC1162204ZtMl1;
        Intrinsics.checkNotNullParameter(uiContext, "uiContext");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(roomStatus, "roomStatus");
        if (uiContext.isPortraitView()) {
            iMin = C1621630sBy.LJIL();
        } else {
            iMin = Math.min(C1621630sBy.LJIL(), C1621630sBy.LJJI());
        }
        if (!FoldScreenUtils.LJ() && !PadConfigUtils.LIZJ()) {
            f = iMin;
            Float value = C631900Ojh.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            fFloatValue = value.floatValue();
        } else {
            f = iMin;
            Float value2 = C631910Oji.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            fFloatValue = value2.floatValue();
        }
        int i3 = (int) (f * fFloatValue);
        C1593530rSe.A.getClass();
        C1593530rSe c1593530rSeLIZ = C061G.LIZ();
        if (c1593530rSeLIZ != null && (interfaceC1162204ZtMl1 = c1593530rSeLIZ.ml1()) != null) {
            interfaceC1162204ZtMl1.setValue(new C1598090ra0((((Number) LIZJ.getValue()).intValue() + i3) - LIZLLL, 2));
        }
        return new C1593310rSI(i3, ((Number) LIZJ.getValue()).intValue(), 12);
    }
}
