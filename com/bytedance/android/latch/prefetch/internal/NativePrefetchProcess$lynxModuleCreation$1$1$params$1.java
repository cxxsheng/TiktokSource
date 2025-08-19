package com.bytedance.android.latch.prefetch.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes26.dex */
public /* synthetic */ class NativePrefetchProcess$lynxModuleCreation$1$1$params$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public NativePrefetchProcess$lynxModuleCreation$1$1$params$1(Object obj) {
        super(0, obj, NativePrefetchProcess.class, "onJsbCall", "onJsbCall()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((NativePrefetchProcess) this.receiver).o.set(true);
    }
}
