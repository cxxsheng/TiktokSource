package com.bytedance.android.ec.core.cps;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.WifiInfoEntry;
import com.bytedance.bpea.entry.api.device.info.WifiManagerEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getMac$macAddress$1", f = "CyberProtectionCollector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class CyberProtectionCollectorKt$getMac$macAddress$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public int label;

    public CyberProtectionCollectorKt$getMac$macAddress$1(Continuation<? super CyberProtectionCollectorKt$getMac$macAddress$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CyberProtectionCollectorKt$getMac$macAddress$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object systemService;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String macAddress = null;
            try {
                Context contextLIZJ = CyberProtectionCollectorKt.LIZJ();
                if (contextLIZJ != null) {
                    systemService = contextLIZJ.getSystemService("wifi");
                } else {
                    systemService = null;
                }
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.wifi.WifiManager");
                WifiManagerEntry.Companion companion = WifiManagerEntry.Companion;
                TokenCert.Companion companion2 = TokenCert.Companion;
                WifiInfo connectionInfo = companion.getConnectionInfo((WifiManager) systemService, companion2.with("bpea-track_sdk_get_wifi_info"));
                if (connectionInfo != null) {
                    macAddress = WifiInfoEntry.Companion.getMacAddress(connectionInfo, companion2.with("bpea-track_sdk_get_device_info"));
                    return macAddress;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.cps.cy", "gwifmac", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return macAddress;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
