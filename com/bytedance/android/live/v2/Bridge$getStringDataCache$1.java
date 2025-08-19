package com.bytedance.android.live.v2;

import X.InterfaceC950150aiw;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes16.dex */
public final class Bridge$getStringDataCache$1 extends Lambda implements Function2<Function1<? super String, ? extends Unit>, Function1<? super Object, ? extends Unit>, Unit> {
    public final /* synthetic */ String $key;
    public final /* synthetic */ Bridge this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Bridge$getStringDataCache$1(Bridge bridge, String str) {
        super(2);
        this.this$0 = bridge;
        this.$key = str;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Function1<? super String, ? extends Unit> function1, Function1<? super Object, ? extends Unit> function12) {
        Function1<? super String, ? extends Unit> resolve = function1;
        Function1<? super Object, ? extends Unit> reject = function12;
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        Intrinsics.checkNotNullParameter(reject, "reject");
        InterfaceC950150aiw interfaceC950150aiw = this.this$0.LIZ;
        Intrinsics.checkNotNull(interfaceC950150aiw);
        interfaceC950150aiw.LIZJ(this.$key, new ALambdaS888S0100000_4((Function1) resolve, 37));
        return Unit.INSTANCE;
    }
}
