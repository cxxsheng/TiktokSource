package com.bytedance.android.live.broadcastgame.xplay;

import X.C1467100oAj;
import X.C1467420oBF;
import X.C1484290ocS;
import X.InterfaceC1467590oBW;
import X.InterfaceC1468250oCa;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS967S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class XplayProgressKt {
    public static final void LIZ(InterfaceC1468250oCa interfaceC1468250oCa, C1467100oAj pm, float f) {
        Intrinsics.checkNotNullParameter(interfaceC1468250oCa, "<this>");
        Intrinsics.checkNotNullParameter(pm, "pm");
        pm.getClass();
        C1467420oBF c1467420oBF = new C1467420oBF(f);
        ((ArrayList) pm.LIZJ).add(c1467420oBF);
        ALambdaS555S0200000_30 aLambdaS555S0200000_30 = new ALambdaS555S0200000_30(c1467420oBF, pm, 72);
        interfaceC1468250oCa.LIZIZ(new ALambdaS967S0100000_30(new ALambdaS967S0100000_30(aLambdaS555S0200000_30, (Function0<Unit>) 71), (Function2<? super InterfaceC1467590oBW, ? super C1484290ocS, Unit>) 74));
        interfaceC1468250oCa.LIZIZ(new ALambdaS967S0100000_30(new ALambdaS967S0100000_30(aLambdaS555S0200000_30, (Function0<Unit>) 72), (Function2<? super InterfaceC1467590oBW, ? super C1484290ocS, Unit>) 75));
    }
}
