package com.bytedance.android.live.broadcastgame.opengame.view;

import X.C03ZW;
import X.C1476240oPT;
import X.InterfaceC1476250oPU;
import android.view.KeyEvent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PayFlowView$startHideCountdown$2 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1476240oPT a;

    public PayFlowView$startHideCountdown$2(C1476240oPT c1476240oPT) {
        this.a = c1476240oPT;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C03ZW.LIZJ(this.a.D1(R.id.s6d), 250L, 0.0f, AFLambdaS328S0000000_30.get$arr$(235));
        C03ZW.LIZJ(this.a.D1(R.id.s57), 250L, 0.0f, AFLambdaS328S0000000_30.get$arr$(235));
        KeyEvent.Callback callback = this.a.c;
        Intrinsics.checkNotNull(callback, "null cannot be cast to non-null type com.bytedance.android.live.broadcastgame.opengame.view.IFlowItemView");
        ((InterfaceC1476250oPU) callback).LJJJIL(new ALambdaS861S0100000_30(this.a, 418));
    }
}
