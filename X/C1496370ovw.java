package X;

import android.app.Activity;
import android.hardware.SensorManager;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.SensorEntry;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0ovw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1496370ovw extends AbstractC1496110ovW implements StatefulMethod {
    @Override // com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        C1268080izj.a.LIZIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0KJk, java.lang.Runnable] */
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        boolean z;
        int i;
        InterfaceC1495990ovK params = (InterfaceC1495990ovK) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Number interval = params.getInterval();
        Activity ownerActivity = bridgeContext.getOwnerActivity();
        if (ownerActivity == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "context is null!!", null, 4, null);
            return;
        }
        C1268080izj c1268080izj = C1268080izj.a;
        final int iIntValue = interval.intValue();
        String bridgeName = this.a;
        Intrinsics.checkNotNullParameter(bridgeName, "bridgeName");
        c1268080izj.LIZIZ();
        if (iIntValue >= 1 && iIntValue <= 1000) {
            Object systemService = ownerActivity.getSystemService("sensor");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
            C1268080izj.b = (SensorManager) systemService;
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "PoiGyroscopeManager_init_handler");
            TransmitHandler transmitHandler2 = transmitHandler;
            C1268080izj.c = transmitHandler2;
            ?? r0 = new Runnable() { // from class: X.0KJk
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!C1268080izj.e.isEmpty()) {
                        Event event = new Event("onPoiGyroscopeChange", 0L, null);
                        event.setMapParams(C1268080izj.e);
                        EventCenter.enqueueEvent(event);
                    }
                    TransmitHandler transmitHandler3 = C1268080izj.c;
                    if (transmitHandler3 != null) {
                        transmitHandler3.postDelayed(this, iIntValue);
                    }
                }
            };
            C1268080izj.d = r0;
            if (transmitHandler2 != 0) {
                transmitHandler2.post(r0);
            }
            int i2 = 1000 / iIntValue;
            if (i2 >= 0 && i2 < 10) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                i = 3;
            } else if (10 <= i2 && i2 >= 30 && i2 < 61) {
                i = 1;
            } else {
                i = 2;
            }
            SensorManager sensorManager = C1268080izj.b;
            if (sensorManager != null) {
                SensorEntry.Companion companion = SensorEntry.Companion;
                TokenCert.Companion companion2 = TokenCert.Companion;
                C1268080izj.f = companion.getDefaultSensorUnsafe(sensorManager, 2, companion2.with("bpea-poi_get_gyroscope_direction_angle"));
                C1268080izj.LIZ(sensorManager, companion.getDefaultSensorUnsafe(sensorManager, 1, companion2.with("bpea-poi_get_gyroscope_direction_angle")), i);
                C1268080izj.LIZ(sensorManager, C1268080izj.f, i);
            }
        }
        callback.onSuccess((XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1496130ovY.class)), "start gyroscope execute success.");
    }
}
