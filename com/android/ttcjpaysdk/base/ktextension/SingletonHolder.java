package com.android.ttcjpaysdk.base.ktextension;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class SingletonHolder<T> {
    public final Function0<T> LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;

    public final T getInstance() {
        return (T) this.LIZIZ.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SingletonHolder(Function0<? extends T> creator) {
        Intrinsics.checkNotNullParameter(creator, "creator");
        this.LIZ = creator;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS881S0100000_50((SingletonHolder) this, 1));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS881S0100000_50((SingletonHolder) this, 0));
    }
}
