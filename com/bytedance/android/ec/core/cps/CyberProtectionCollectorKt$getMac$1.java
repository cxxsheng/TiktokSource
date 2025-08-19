package com.bytedance.android.ec.core.cps;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt", f = "CyberProtectionCollector.kt", i = {0, 1}, l = {432, 436}, m = "getMac", n = {"macAddress", "macAddress"}, s = {"L$0", "L$0"})
/* loaded from: classes3.dex */
public final class CyberProtectionCollectorKt$getMac$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;

    public CyberProtectionCollectorKt$getMac$1(Continuation<? super CyberProtectionCollectorKt$getMac$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return CyberProtectionCollectorKt.LJIIIIZZ(this);
    }
}
