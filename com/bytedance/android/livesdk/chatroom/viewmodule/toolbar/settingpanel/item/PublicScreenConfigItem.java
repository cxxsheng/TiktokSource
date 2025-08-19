package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.item;

import X.C1621400sBb;
import X.C1793206tT;
import X.C1869107Dq;
import X.InterfaceC1621200sBH;
import X.InterfaceC1621410sBc;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PublicScreenConfigItem {
    public static final C1793206tT LIZ = C1869107Dq.LIZ();

    public static InterfaceC1621410sBc LIZ(InterfaceC1621200sBH panelContext) {
        Intrinsics.checkNotNullParameter(panelContext, "panelContext");
        if (!DataCenterExtensionsKt.isAnchor(panelContext.getDataCenter(), false)) {
            C1793206tT c1793206tT = LIZ;
            if (c1793206tT.LIZ && c1793206tT.LIZIZ == 2) {
                C1621400sBb c1621400sBb = InterfaceC1621410sBc.LIZ;
                ALambdaS863S0100000_32 aLambdaS863S0100000_32 = new ALambdaS863S0100000_32(panelContext, 114);
                AFLambdaS390S0000000_32 aFLambdaS390S0000000_32 = AFLambdaS390S0000000_32.get$arr$(104);
                c1621400sBb.getClass();
                return C1621400sBb.LIZ(aLambdaS863S0100000_32, aFLambdaS390S0000000_32);
            }
            return null;
        }
        return null;
    }
}
