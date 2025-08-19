package com.bytedance.android.ec.core.cps;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.ec.core.cps.CyberProtectionInjectorKt", f = "CyberProtectionInjector.kt", i = {}, l = {366}, m = "encodeByBDSword", n = {}, s = {})
/* loaded from: classes3.dex */
public final class CyberProtectionInjectorKt$encodeByBDSword$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;

    public CyberProtectionInjectorKt$encodeByBDSword$1(Continuation<? super CyberProtectionInjectorKt$encodeByBDSword$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return CyberProtectionInjectorKt.LIZIZ(null, this);
    }
}
