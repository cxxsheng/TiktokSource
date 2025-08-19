package com.bytedance.android.ec.core.cps;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt", f = "CyberProtectionCollector.kt", i = {0, 0, 0, 1, 1, 1, 2, 2}, l = {344, 346, 348}, m = "getStatData", n = {"targetDirs", "result", "dirPath", "targetDirs", "result", "dirPath", "targetDirs", "result"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1"})
/* loaded from: classes3.dex */
public final class CyberProtectionCollectorKt$getStatData$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public int I$2;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public /* synthetic */ Object result;

    public CyberProtectionCollectorKt$getStatData$1(Continuation<? super CyberProtectionCollectorKt$getStatData$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return CyberProtectionCollectorKt.LJIIJJI(this);
    }
}
