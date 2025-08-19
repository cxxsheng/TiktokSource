package com.bytedance.android.livesdk.interactivity.api.entity;

import X.AbstractC1591260rOz;
import X.AbstractC1606380rnN;
import X.AbstractC1616070s30;
import X.C1577320r2V;
import X.C909600ZfX;
import X.InterfaceC1577550r2s;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.core.utils.MaxSizeList;
import com.bytedance.android.live.core.utils.StateMachine;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class DisplayTimeRecorder {
    public final IBaseLiveMessage LIZ;
    public final InterfaceC1577550r2s LIZIZ;
    public int LIZJ;
    public long LIZLLL;
    public final MaxSizeList<C1577320r2V> LJ;
    public final StateMachine<AbstractC1616070s30, AbstractC1591260rOz, AbstractC1606380rnN> LJFF;

    public final void LIZ(AbstractC1591260rOz event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LJFF.transition(event, null);
    }

    public DisplayTimeRecorder(IBaseLiveMessage message, InterfaceC1577550r2s interfaceC1577550r2s) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = message;
        this.LIZIZ = interfaceC1577550r2s;
        this.LJ = new MaxSizeList<>(10);
        this.LJFF = C909600ZfX.LIZ(new ALambdaS916S0100000_32(this, 488));
    }
}
