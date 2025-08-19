package com.bytedance.android.livesdk.dynamicstrategy.impl.live.factor;

import X.AbstractC1620380s9x;
import X.C1674706aM;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1599400rc7;
import X.InterfaceC1702406ep;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS903S0100000_19;

/* loaded from: classes27.dex */
public final class LiveDanmakuCountLevel extends AbstractC1620380s9x<Integer> {
    public final DataCenter b;
    public Disposable c;

    @Override // X.AbstractC1620380s9x
    public final String LIZIZ() {
        return "live_danmaku_count_level";
    }

    @Override // X.AbstractC1620380s9x
    public final Integer LIZ() {
        return 0;
    }

    @Override // X.AbstractC1620380s9x
    public final void LJ() {
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.AbstractC1620380s9x
    public final void LIZLLL() {
        InterfaceC1702406ep<InterfaceC1599400rc7> interfaceC1702406epU00;
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(this.b, null);
        if (interfaceC1583400rCJLIZ != null && (interfaceC1702406epU00 = interfaceC1583400rCJLIZ.U00()) != null) {
            interfaceC1702406epU00.LIZ(new ALambdaS903S0100000_19(this, 39));
        }
    }

    public LiveDanmakuCountLevel(DataCenter dataCenter) {
        this.b = dataCenter;
    }
}
