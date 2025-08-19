package com.bytedance.android.live.initialize.scheduler;

import X.C14Y1;
import X.C14Y6;
import X.C14Y7;
import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class WTOSchedulerNotify {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(18));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(17));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 10));

    public final C14Y1 LIZ(C14Y7 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((CopyOnWriteArrayList) this.LIZIZ.getValue()).add(listener);
        return new C14Y1(this, new ALambdaS925S0100000_41(listener, 3));
    }

    public final C14Y1 LIZIZ(C14Y6 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((CopyOnWriteArrayList) this.LIZ.getValue()).add(listener);
        return new C14Y1(this, new ALambdaS925S0100000_41(listener, 4));
    }

    public final void LIZJ(int i, Object obj) {
        ((Handler) this.LIZJ.getValue()).sendMessage(((Handler) this.LIZJ.getValue()).obtainMessage(i, obj));
    }
}
