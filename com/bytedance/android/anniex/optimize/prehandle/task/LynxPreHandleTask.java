package com.bytedance.android.anniex.optimize.prehandle.task;

import X.C1508130pEu;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LynxPreHandleTask {
    public final String LIZ;
    public final Lazy LIZIZ;
    public final C1508130pEu LIZJ;

    public LynxPreHandleTask(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        this.LIZ = bid;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 44));
        C1508130pEu c1508130pEu = new C1508130pEu();
        c1508130pEu.LIZJ = bid;
        this.LIZJ = c1508130pEu;
    }
}
