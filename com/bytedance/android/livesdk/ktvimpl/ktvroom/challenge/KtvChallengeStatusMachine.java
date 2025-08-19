package com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge;

import X.AbstractC1648580stR;
import X.AbstractC1652650t00;
import X.AbstractC909630Zfa;
import X.C909600ZfX;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvChallengeStatusMachine {
    public static final /* synthetic */ int LIZ = 0;

    public static StateMachine LIZ(Function1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return C909600ZfX.LIZ(new ALambdaS937S0100000_53(listener, (Function1<? super AbstractC909630Zfa<? extends AbstractC1652650t00, ? extends GiftStateMachineConfig.Event, ? extends AbstractC1648580stR>, Unit>) 47));
    }
}
