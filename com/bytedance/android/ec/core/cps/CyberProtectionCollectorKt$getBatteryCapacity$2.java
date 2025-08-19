package com.bytedance.android.ec.core.cps;

import android.content.Context;
import android.os.BatteryManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getBatteryCapacity$2", f = "CyberProtectionCollector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class CyberProtectionCollectorKt$getBatteryCapacity$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
    public int label;

    public CyberProtectionCollectorKt$getBatteryCapacity$2(Continuation<? super CyberProtectionCollectorKt$getBatteryCapacity$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CyberProtectionCollectorKt$getBatteryCapacity$2(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object systemService;
        BatteryManager batteryManager;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Context contextLIZJ = CyberProtectionCollectorKt.LIZJ();
            if (contextLIZJ != null) {
                systemService = contextLIZJ.getSystemService("batterymanager");
            } else {
                systemService = null;
            }
            if (!(systemService instanceof BatteryManager) || (batteryManager = (BatteryManager) systemService) == null) {
                return null;
            }
            float intProperty = batteryManager.getIntProperty(4) / 100.0f;
            int intProperty2 = batteryManager.getIntProperty(1);
            if (intProperty <= 0.0f || intProperty2 <= 0) {
                return null;
            }
            return Boxing.boxInt((int) (intProperty2 / intProperty));
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
