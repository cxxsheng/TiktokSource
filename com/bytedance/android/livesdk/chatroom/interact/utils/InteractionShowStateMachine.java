package com.bytedance.android.livesdk.chatroom.interact.utils;

import X.AbstractC1122204Kj;
import X.AbstractC2398291Ino;
import X.AbstractC2398301Inp;
import X.C284470Ayg;
import X.C909600ZfX;
import X.InterfaceC2398311Inq;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class InteractionShowStateMachine {
    public final InterfaceC2398311Inq LIZ;
    public final StateMachine<AbstractC2398301Inp, AbstractC1122204Kj, AbstractC2398291Ino> LIZIZ;

    public InteractionShowStateMachine(InterfaceC2398311Inq showController) {
        Intrinsics.checkNotNullParameter(showController, "showController");
        this.LIZ = showController;
        this.LIZIZ = C909600ZfX.LIZ(new ALambdaS937S0100000_53(this, 38));
    }

    public final void LIZ(AbstractC1122204Kj event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InteractionShowStateMachine Event: ");
        sb.append(event.LIZ);
        C284470Ayg.LJI(StringBuilderCache.release(sb));
        this.LIZIZ.transition(event, null);
    }
}
