package com.bytedance.android.dynamic;

import X.InterfaceC948340ag1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;

/* loaded from: classes35.dex */
public final class LiveDynamicActivity$initRelax$LiveDynamicGlobalServiceClass implements InterfaceC948340ag1 {
    public Function1<? super Boolean, Unit> LIZ = AFLambdaS397S0000000_39.get$arr$(4);
    public final /* synthetic */ LiveDynamicActivity LIZIZ;

    @Override // X.InterfaceC948340ag1
    public final void close() {
        this.LIZIZ.finish();
    }

    @Override // X.InterfaceC948340ag1
    public final void LIZ(Function1<? super Boolean, Unit> function1) {
        this.LIZ = function1;
    }

    public LiveDynamicActivity$initRelax$LiveDynamicGlobalServiceClass(LiveDynamicActivity liveDynamicActivity) {
        this.LIZIZ = liveDynamicActivity;
    }
}
