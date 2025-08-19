package com.bytedance.android.ec.core.cps;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.ec.core.cps.CyberProtectionCollector", f = "CyberProtectionCollector.kt", i = {}, l = {55}, m = "signHash", n = {}, s = {})
/* loaded from: classes3.dex */
public final class CyberProtectionCollector$signHash$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CyberProtectionCollector this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CyberProtectionCollector$signHash$1(CyberProtectionCollector cyberProtectionCollector, Continuation<? super CyberProtectionCollector$signHash$1> continuation) {
        super(continuation);
        this.this$0 = cyberProtectionCollector;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(this);
    }
}
