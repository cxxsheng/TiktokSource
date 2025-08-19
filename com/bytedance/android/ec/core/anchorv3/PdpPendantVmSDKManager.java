package com.bytedance.android.ec.core.anchorv3;

import android.app.Activity;
import com.bytedance.android.ec.core.vmsdk.IVmSdkService;
import com.bytedance.android.ec.core.vmsdk.JsWorkerWrapper;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS15S2200000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PdpPendantVmSDKManager {
    public boolean LIZ;
    public final Object LIZIZ = new Object();
    public final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public JsWorkerWrapper LIZLLL;

    public final void LIZ() {
        synchronized (this.LIZIZ) {
            this.LIZ = true;
            JsWorkerWrapper jsWorkerWrapper = this.LIZLLL;
            if (jsWorkerWrapper != null) {
                jsWorkerWrapper.executeJsFunction("app.destroyContainerLayout", new String[0]);
            }
            this.LIZLLL = null;
            ECSdk.INSTANCE.getService(IVmSdkService.class, AFLambdaS359S0000000_7.get$arr$(20));
        }
    }

    public final void LIZIZ(String data, String sessionId) {
        Activity currentActivity;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (this.LIZJ.compareAndSet(false, true) && (currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity()) != null) {
            ECSdk.INSTANCE.getService(IVmSdkService.class, new ALambdaS15S2200000_7(this, currentActivity, data, sessionId, 0));
        }
    }
}
