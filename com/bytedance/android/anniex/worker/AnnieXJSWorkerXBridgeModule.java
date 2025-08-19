package com.bytedance.android.anniex.worker;

import X.C1510300pIP;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.BridgeResultCallback;
import com.bytedance.vmsdk.jsbridge.JSMethod;
import com.bytedance.vmsdk.jsbridge.JSModule;
import com.bytedance.vmsdk.jsbridge.utils.Callback;
import com.bytedance.vmsdk.jsbridge.utils.ReadableMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AnnieXJSWorkerXBridgeModule extends JSModule {
    public final JSWorkerBDXBridge jsWorkerBridge;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnieXJSWorkerXBridgeModule(Context context, Object params) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        this.jsWorkerBridge = ((C1510300pIP) params).LIZ;
    }

    @JSMethod
    public final void call(final String functionName, ReadableMap params, final Callback callback) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(functionName, "functionName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            final WorkerBridgeCall workerBridgeCall = new WorkerBridgeCall(functionName, params);
            try {
                this.jsWorkerBridge.handleCall(workerBridgeCall, new BridgeResultCallback<ReadableMap>(workerBridgeCall, callback, functionName) { // from class: X.0pIO
                    public final /* synthetic */ Callback LIZJ;
                    public final /* synthetic */ String LIZLLL;

                    @Override // com.bytedance.sdk.xbridge.cn.protocol.BridgeResultCallback
                    public final void dispatchPlatformInvoke(ReadableMap data) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        try {
                            this.LIZJ.invoke(data);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.ann1.wo.AnnieXJSWorkerXBridgeModule$call$1$1$1", "dispatchPlatformInvoke", "java/lang/Exception", ProfileManager.VERSION);
                            HybridLogger hybridLogger = HybridLogger.INSTANCE;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("dispatchPlatformInvoke  ");
                            sb.append(this.LIZLLL);
                            sb.append(" exception:. ");
                            sb.append(e);
                            hybridLogger.e("JSWorkerBDXBridgeHandler", StringBuilderCache.release(sb), null, null);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(workerBridgeCall);
                        this.LIZJ = callback;
                        this.LIZLLL = functionName;
                        Intrinsics.checkNotNull(workerBridgeCall, "null cannot be cast to non-null type com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall<com.bytedance.vmsdk.jsbridge.utils.ReadableMap>");
                    }
                });
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann1.wo.ann40", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handle ");
                sb.append(functionName);
                sb.append(" exception:. ");
                sb.append(thM1869exceptionOrNullimpl);
                hybridLogger.e("JSWorkerBDXBridgeHandler", StringBuilderCache.release(sb), null, null);
            }
            Result.m1866constructorimpl(Result.m1865boximpl(objCreateFailure));
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.ann1.wo.ann40", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
    }
}
