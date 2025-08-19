package com.bytedance.android.live.initialize.model;

import com.bytedance.android.live.initialize.IWTOTask;
import com.bytedance.android.live.initialize.state.WTOTaskStatus;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class WTOTaskProxy {
    public final IWTOTask LIZ;
    public volatile WTOTaskStatus LIZIZ;
    public final ReentrantLock LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public long LJIIIIZZ;
    public final Lazy LJIIIZ;
    public long LJIIJ;

    public WTOTaskProxy(IWTOTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.LIZ = task;
        this.LIZIZ = WTOTaskStatus.IDLE;
        this.LIZJ = new ReentrantLock();
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 6));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 9));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 8));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 7));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 5));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(25));
    }
}
