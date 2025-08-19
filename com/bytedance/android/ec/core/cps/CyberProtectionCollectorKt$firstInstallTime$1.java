package com.bytedance.android.ec.core.cps;

import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt", f = "CyberProtectionCollector.kt", i = {}, l = {BalanceExecutionNormalLow.ID}, m = "firstInstallTime", n = {}, s = {})
/* loaded from: classes3.dex */
public final class CyberProtectionCollectorKt$firstInstallTime$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;

    public CyberProtectionCollectorKt$firstInstallTime$1(Continuation<? super CyberProtectionCollectorKt$firstInstallTime$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return CyberProtectionCollectorKt.LIZIZ(this);
    }
}
