package com.bytedance.android.live.room.utils;

import X.C2359291HGy;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbManager;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes2.dex */
public final class UsbDeviceUtils {
    public static final UsbDeviceUtils LIZ = new UsbDeviceUtils();
    public static volatile UsbManager LIZIZ;

    public static boolean LIZ() {
        HashMap<String, UsbDevice> deviceList;
        if (LIZIZ == null) {
            C2359291HGy.LIZLLL().sendLog("livesdk_live_broadcast_business_error", MapsKt__MapsKt.mapOf(TuplesKt.to("event_function", "checkHasUsbDevice"), TuplesKt.to("message", "usbManager is null")), Room.class);
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new UsbDeviceUtils$checkHasUsbDevice$1(null), 3, null);
        }
        UsbManager usbManager = LIZIZ;
        if (usbManager == null || (deviceList = usbManager.getDeviceList()) == null || !(!deviceList.isEmpty())) {
            return false;
        }
        return true;
    }

    public static List LIZIZ() {
        HashMap<String, UsbDevice> map;
        if (LIZIZ == null) {
            C2359291HGy.LIZLLL().sendLog("livesdk_live_broadcast_business_error", MapsKt__MapsKt.mapOf(TuplesKt.to("event_function", "getConnectedUsbDevices"), TuplesKt.to("message", "usbManager is null")), Room.class);
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new UsbDeviceUtils$getConnectedUsbDevices$1(null), 3, null);
        }
        UsbManager usbManager = LIZIZ;
        if (usbManager == null || (map = usbManager.getDeviceList()) == null) {
            map = new HashMap<>();
        }
        ArrayList arrayList = new ArrayList();
        for (UsbDevice usbDevice : map.values()) {
            Intrinsics.checkNotNullExpressionValue(usbDevice, "next(...)");
            arrayList.add(LIZJ(usbDevice));
        }
        return arrayList;
    }

    public static String LIZJ(UsbDevice usbDevice) {
        Intrinsics.checkNotNullParameter(usbDevice, "usbDevice");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("productId");
        sb.append(usbDevice.getProductId());
        sb.append("_vendorId:");
        sb.append(usbDevice.getVendorId());
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(kotlin.coroutines.Continuation<? super android.hardware.usb.UsbManager> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.bytedance.android.live.room.utils.UsbDeviceUtils$initUsbManager$1
            if (r0 == 0) goto L43
            r5 = r7
            com.bytedance.android.live.room.utils.UsbDeviceUtils$initUsbManager$1 r5 = (com.bytedance.android.live.room.utils.UsbDeviceUtils$initUsbManager$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L43
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L29
            if (r0 != r3) goto L49
            kotlin.ResultKt.throwOnFailure(r1)
        L22:
            android.hardware.usb.UsbManager r1 = (android.hardware.usb.UsbManager) r1
            com.bytedance.android.live.room.utils.UsbDeviceUtils.LIZIZ = r1
        L26:
            android.hardware.usb.UsbManager r0 = com.bytedance.android.live.room.utils.UsbDeviceUtils.LIZIZ
            return r0
        L29:
            kotlin.ResultKt.throwOnFailure(r1)
            android.hardware.usb.UsbManager r0 = com.bytedance.android.live.room.utils.UsbDeviceUtils.LIZIZ
            if (r0 != 0) goto L26
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.bytedance.android.live.room.utils.UsbDeviceUtils$initUsbManager$2 r1 = new com.bytedance.android.live.room.utils.UsbDeviceUtils$initUsbManager$2
            r0 = 0
            r1.<init>(r0)
            r5.label = r3
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r5)
            if (r1 != r4) goto L22
            return r4
        L43:
            com.bytedance.android.live.room.utils.UsbDeviceUtils$initUsbManager$1 r5 = new com.bytedance.android.live.room.utils.UsbDeviceUtils$initUsbManager$1
            r5.<init>(r6, r7)
            goto L12
        L49:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.utils.UsbDeviceUtils.LIZLLL(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
