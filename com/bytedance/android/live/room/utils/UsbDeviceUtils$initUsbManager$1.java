package com.bytedance.android.live.room.utils;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.live.room.utils.UsbDeviceUtils", f = "UsbDeviceUtils.kt", i = {}, l = {21}, m = "initUsbManager", n = {}, s = {})
/* loaded from: classes2.dex */
public final class UsbDeviceUtils$initUsbManager$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ UsbDeviceUtils this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UsbDeviceUtils$initUsbManager$1(UsbDeviceUtils usbDeviceUtils, Continuation<? super UsbDeviceUtils$initUsbManager$1> continuation) {
        super(continuation);
        this.this$0 = usbDeviceUtils;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(this);
    }
}
