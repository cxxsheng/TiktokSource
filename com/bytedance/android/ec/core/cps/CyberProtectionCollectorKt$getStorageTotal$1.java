package com.bytedance.android.ec.core.cps;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt", f = "CyberProtectionCollector.kt", i = {}, l = {197}, m = "getStorageTotal", n = {}, s = {})
/* loaded from: classes3.dex */
public final class CyberProtectionCollectorKt$getStorageTotal$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;

    public CyberProtectionCollectorKt$getStorageTotal$1(Continuation<? super CyberProtectionCollectorKt$getStorageTotal$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return CyberProtectionCollectorKt.LJIIL(this);
    }
}
