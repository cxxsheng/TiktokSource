package com.bytedance.android.live.room.utils;

import X.C442650HHg;
import android.hardware.usb.UsbManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.live.room.utils.UsbDeviceUtils$initUsbManager$2", f = "UsbDeviceUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class UsbDeviceUtils$initUsbManager$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super UsbManager>, Object> {
    public int label;

    public UsbDeviceUtils$initUsbManager$2(Continuation<? super UsbDeviceUtils$initUsbManager$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UsbDeviceUtils$initUsbManager$2(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super UsbManager> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Object systemService = C442650HHg.LIZ().getSystemService("usb");
            if (!(systemService instanceof UsbManager)) {
                return null;
            }
            return systemService;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
