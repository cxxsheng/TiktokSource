package com.bytedance.android.anniex.optimize.prehandle.task;

import X.C1508120pEt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class WebPreHandleTask {
    public final String LIZ;
    public final Lazy LIZIZ;
    public final C1508120pEt LIZJ;

    public WebPreHandleTask(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        this.LIZ = bid;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 45));
        this.LIZJ = new C1508120pEt();
    }
}
