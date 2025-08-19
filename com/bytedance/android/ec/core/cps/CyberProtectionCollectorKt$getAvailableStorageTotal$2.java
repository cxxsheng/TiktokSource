package com.bytedance.android.ec.core.cps;

import com.facebook.common.statfs.StatFsHelper;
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

@DebugMetadata(c = "com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getAvailableStorageTotal$2", f = "CyberProtectionCollector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class CyberProtectionCollectorKt$getAvailableStorageTotal$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {
    public int label;

    public CyberProtectionCollectorKt$getAvailableStorageTotal$2(Continuation<? super CyberProtectionCollectorKt$getAvailableStorageTotal$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CyberProtectionCollectorKt$getAvailableStorageTotal$2(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Long> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            long availableStorageSpace = StatFsHelper.getInstance().getAvailableStorageSpace(StatFsHelper.StorageType.EXTERNAL);
            long availableStorageSpace2 = StatFsHelper.getInstance().getAvailableStorageSpace(StatFsHelper.StorageType.INTERNAL);
            if (availableStorageSpace > 0) {
                j = availableStorageSpace + 0;
            } else {
                j = 0;
            }
            if (availableStorageSpace2 > 0) {
                j += availableStorageSpace2;
            }
            if (j > 0) {
                return Boxing.boxLong(j);
            }
            return null;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
