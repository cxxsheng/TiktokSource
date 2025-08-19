package com.bytedance.android.live.liveinteract.revenue.battle;

import X.AbstractC308940Bx3;
import X.AbstractC308950Bx4;
import X.AbstractC309220BxV;
import X.AbstractC909630Zfa;
import X.C909600ZfX;
import com.bytedance.android.live.core.utils.StateMachine;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class GuestBattleStateMachine {
    public final Function1<AbstractC909630Zfa<? extends AbstractC308950Bx4, ? extends AbstractC309220BxV, ? extends AbstractC308940Bx3>, Unit> LIZ;
    public final StateMachine<AbstractC308950Bx4, AbstractC309220BxV, AbstractC308940Bx3> LIZIZ;

    public final AbstractC308950Bx4 LIZ() {
        return this.LIZIZ.LIZIZ();
    }

    public final void LIZIZ(AbstractC309220BxV action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZIZ.transition(action, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GuestBattleStateMachine(Function1<? super AbstractC909630Zfa<? extends AbstractC308950Bx4, ? extends AbstractC309220BxV, ? extends AbstractC308940Bx3>, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = listener;
        this.LIZIZ = C909600ZfX.LIZ(new ALambdaS937S0100000_53(this, 6));
    }
}
