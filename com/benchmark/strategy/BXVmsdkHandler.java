package com.benchmark.strategy;

import com.benchmark.port.nativePort.BSModuleInvoker;
import com.bytedance.vmsdk.worker.IWorkerCallback;
import com.bytedance.vmsdk.worker.InitParams;
import com.bytedance.vmsdk.worker.JsWorker;

/* loaded from: classes32.dex */
public final class BXVmsdkHandler {
    public static JsWorker LIZ;

    public static synchronized void LIZ() {
        if (LIZ != null) {
            return;
        }
        if (JsWorker.initialize()) {
            InitParams.Builder builder = new InitParams.Builder();
            builder.withJSModuleManager(null);
            builder.withEngineType(JsWorker.EngineType.QUICKJS);
            builder.withCodeCachePath(null);
            builder.withEnableMultiThread(false);
            builder.withEnableInspector(true);
            builder.withBizName("ByteBench");
            JsWorker jsWorker = new JsWorker(builder.build());
            LIZ = jsWorker;
            jsWorker.setOnMessageCallback(new IWorkerCallback() { // from class: com.benchmark.strategy.BXVmsdkHandler.1
                @Override // com.bytedance.vmsdk.worker.IWorkerCallback
                public final void execute(String str) {
                }
            });
            BSModuleInvoker.LIZ(LIZ.getNativePtr());
        }
    }
}
