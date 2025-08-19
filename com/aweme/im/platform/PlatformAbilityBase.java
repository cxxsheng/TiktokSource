package com.aweme.im.platform;

import X.InterfaceC1296990jkM;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS883S0100000_52;

/* loaded from: classes49.dex */
public abstract class PlatformAbilityBase<T extends InterfaceC1296990jkM> {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS883S0100000_52(this, 0));

    public abstract T get();

    public final T LIZ() {
        return (T) this.LIZ.getValue();
    }
}
