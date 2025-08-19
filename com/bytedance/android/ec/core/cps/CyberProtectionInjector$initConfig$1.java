package com.bytedance.android.ec.core.cps;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.ec.core.cps.CyberProtectionInjector", f = "CyberProtectionInjector.kt", i = {0, 1, 1}, l = {158, 161}, m = "initConfig", n = {"this", "this", "info"}, s = {"L$0", "L$0", "L$1"})
/* loaded from: classes41.dex */
public final class CyberProtectionInjector$initConfig$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CyberProtectionInjector this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CyberProtectionInjector$initConfig$1(CyberProtectionInjector cyberProtectionInjector, Continuation<? super CyberProtectionInjector$initConfig$1> continuation) {
        super(continuation);
        this.this$0 = cyberProtectionInjector;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(this);
    }
}
