package com.bytedance.android.live.core.tetris.task;

import X.AbstractC2336191GQc;
import X.C1GQ0;
import X.C1GQ9;
import X.C1GQS;
import X.C1GQT;
import X.C1GQV;
import X.C1GQW;
import X.C909600ZfX;
import com.bytedance.android.live.core.utils.StateMachine;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class TaskState<T extends C1GQ0> {
    public T LIZ;
    public C1GQW LIZIZ;
    public long LIZJ;
    public final StateMachine<C1GQS, C1GQ9, AbstractC2336191GQc> LIZLLL = C909600ZfX.LIZ(new ALambdaS935S0100000_51((TaskState) this, 8));

    public final boolean LIZ() {
        if (!Intrinsics.areEqual(this.LIZLLL.LIZIZ(), C1GQV.LIZ) && !Intrinsics.areEqual(this.LIZLLL.LIZIZ(), C1GQT.LIZ)) {
            return false;
        }
        return true;
    }
}
