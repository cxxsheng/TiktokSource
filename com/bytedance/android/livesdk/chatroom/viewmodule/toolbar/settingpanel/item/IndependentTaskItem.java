package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.item;

import X.C1621400sBb;
import X.InterfaceC1621200sBH;
import X.InterfaceC1621410sBc;
import com.bytedance.android.livesdk.chatroom.multitask.LiveInnerIndependentManager;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class IndependentTaskItem {
    public static final /* synthetic */ int LIZ = 0;

    public static InterfaceC1621410sBc LIZ(InterfaceC1621200sBH panelContext) {
        Intrinsics.checkNotNullParameter(panelContext, "panelContext");
        LiveInnerIndependentManager liveInnerIndependentManager = LiveInnerIndependentManager.LIZ;
        if (LiveInnerIndependentManager.LIZIZ() && !SmallWindowItem.LIZ(panelContext.getDataCenter())) {
            C1621400sBb c1621400sBb = InterfaceC1621410sBc.LIZ;
            ALambdaS863S0100000_32 aLambdaS863S0100000_32 = new ALambdaS863S0100000_32(panelContext, 109);
            AFLambdaS390S0000000_32 aFLambdaS390S0000000_32 = AFLambdaS390S0000000_32.get$arr$(101);
            c1621400sBb.getClass();
            return C1621400sBb.LIZ(aLambdaS863S0100000_32, aFLambdaS390S0000000_32);
        }
        return null;
    }
}
