package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.item;

import X.C1621400sBb;
import X.C940140aSn;
import X.InterfaceC1621200sBH;
import X.InterfaceC1621410sBc;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class SmallWindowItem {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(DataCenter dataCenter) {
        if (dataCenter != null && !DataCenterExtensionsKt.isAnchor(dataCenter, false) && DataCenterExtensionsKt.isPortrait(dataCenter, true) && C940140aSn.LIZIZ()) {
            return true;
        }
        return false;
    }

    public static InterfaceC1621410sBc LIZIZ(InterfaceC1621200sBH panelContext) {
        Intrinsics.checkNotNullParameter(panelContext, "panelContext");
        if (!LIZ(panelContext.getDataCenter())) {
            return null;
        }
        C1621400sBb c1621400sBb = InterfaceC1621410sBc.LIZ;
        ALambdaS863S0100000_32 aLambdaS863S0100000_32 = new ALambdaS863S0100000_32(panelContext, 119);
        AFLambdaS390S0000000_32 aFLambdaS390S0000000_32 = AFLambdaS390S0000000_32.get$arr$(110);
        c1621400sBb.getClass();
        return C1621400sBb.LIZ(aLambdaS863S0100000_32, aFLambdaS390S0000000_32);
    }
}
