package com.bytedance.android.ec.core.cps;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.ec.core.cps.CyberProtectionInjector", f = "CyberProtectionInjector.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {281, 283}, m = "parseInitConfig", n = {"this", "hashEncoder", "paramsSort", "destination$iv$iv", "this", "hashEncoder", "paramsSort", "deviceParams"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes41.dex */
public final class CyberProtectionInjector$parseInitConfig$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CyberProtectionInjector this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CyberProtectionInjector$parseInitConfig$1(CyberProtectionInjector cyberProtectionInjector, Continuation<? super CyberProtectionInjector$parseInitConfig$1> continuation) {
        super(continuation);
        this.this$0 = cyberProtectionInjector;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJ(null, null, null, this);
    }
}
