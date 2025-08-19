package com.bytedance.android.livesdk.interactivity.quickcomment;

import X.AbstractC1583330rCC;
import X.AbstractC2399101Ip7;
import X.AbstractC2399111Ip8;
import X.C909600ZfX;
import X.InterfaceC2399091Ip6;
import com.bytedance.android.live.core.utils.StateMachine;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class AnimStateMachine {
    public final StateMachine<AbstractC2399111Ip8, AbstractC1583330rCC, AbstractC2399101Ip7> LIZ;

    public final void LIZ(AbstractC1583330rCC event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ.transition(event, null);
    }

    public AnimStateMachine(InterfaceC2399091Ip6 controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.LIZ = C909600ZfX.LIZ(new ALambdaS937S0100000_53(controller, 44));
    }
}
