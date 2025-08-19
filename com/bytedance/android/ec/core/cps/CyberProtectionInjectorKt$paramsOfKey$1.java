package com.bytedance.android.ec.core.cps;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.ec.core.cps.CyberProtectionInjectorKt", f = "CyberProtectionInjector.kt", i = {}, l = {313, 314, 322, 323, 324, 325, 329, 332, 335, 336, 338}, m = "paramsOfKey", n = {}, s = {})
/* loaded from: classes3.dex */
public final class CyberProtectionInjectorKt$paramsOfKey$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;

    public CyberProtectionInjectorKt$paramsOfKey$1(Continuation<? super CyberProtectionInjectorKt$paramsOfKey$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return CyberProtectionInjectorKt.LIZJ(null, this);
    }
}
