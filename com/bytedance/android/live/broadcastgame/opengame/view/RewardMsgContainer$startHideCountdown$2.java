package com.bytedance.android.live.broadcastgame.opengame.view;

import X.C03ZW;
import X.InterfaceC1476260oPV;
import android.view.KeyEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class RewardMsgContainer$startHideCountdown$2 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ RewardMsgContainer a;

    public RewardMsgContainer$startHideCountdown$2(RewardMsgContainer rewardMsgContainer) {
        this.a = rewardMsgContainer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C03ZW.LIZJ(this.a.f, 250L, 0.0f, AFLambdaS328S0000000_30.get$arr$(235));
        KeyEvent.Callback callback = this.a.d;
        Intrinsics.checkNotNull(callback, "null cannot be cast to non-null type com.bytedance.android.live.broadcastgame.opengame.view.IRewardItemView");
        ((InterfaceC1476260oPV) callback).LJJJIL(new ALambdaS861S0100000_30(this.a, 423));
    }
}
