package X;

import android.content.Context;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.container.IHostJSWorker;
import com.bytedance.caijing.sdk.infra.base.api.container.IJSBMethod;
import com.bytedance.caijing.sdk.infra.base.api.container.jsworker.CJJSWorkerModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.jsbridge.JSModuleManager;
import com.bytedance.vmsdk.jsbridge.utils.JavaOnlyMap;
import com.bytedance.vmsdk.worker.IWorkerCallback;
import com.bytedance.vmsdk.worker.InitParams;
import com.bytedance.vmsdk.worker.JsWorker;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import com.ss.android.ugc.aweme.cjpay.hostimpl.container.jsworker.CJJSWorkerBridge;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0pbI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522010pbI {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0pbJ] */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, com.bytedance.vmsdk.jsbridge.JSModuleManager] */
    public static C1522020pbJ LIZ(final CJJSWorkerModel model) {
        Map<String, IJSBMethod> jsbMap;
        boolean z;
        Intrinsics.checkNotNullParameter(model, "model");
        try {
            if (!JsWorker.isIsInitialised()) {
                CJHelper.LIZJ().i("CJJSWorkerFactory", "init JSWorker");
                JsWorker.initialize();
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Context context = model.getContext();
            if (context != null && (jsbMap = model.getJsbMap()) != null) {
                if (!jsbMap.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                Boolean boolValueOf = Boolean.valueOf(z);
                if (boolValueOf != null && boolValueOf.booleanValue()) {
                    ?? jSModuleManager = new JSModuleManager(context);
                    jSModuleManager.registerModule("CJPayAnnieJSWorkerModule", CJJSWorkerBridge.class, new InterfaceC1509860pHh() { // from class: X.0pHg
                        @Override // X.InterfaceC1509860pHh
                        public final IJSBMethod LIZ(String name) {
                            Intrinsics.checkNotNullParameter(name, "name");
                            ALogService aLogServiceLIZJ = CJHelper.LIZJ();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("findJSBMethod: ");
                            sb.append(name);
                            aLogServiceLIZJ.i("CJJSWorkerFactory", StringBuilderCache.release(sb));
                            Map<String, IJSBMethod> jsbMap2 = model.getJsbMap();
                            if (jsbMap2 != null) {
                                return jsbMap2.get(name);
                            }
                            return null;
                        }
                    });
                    objectRef.element = jSModuleManager;
                }
            }
            InitParams.Builder builder = new InitParams.Builder();
            builder.withBizName("cjpay");
            builder.withEngineType(JsWorker.EngineType.QUICKJS);
            builder.withJSModuleManager((JSModuleManager) objectRef.element);
            builder.withCodeCachePath(null);
            builder.withEnableInspector(false);
            final JsWorker jsWorker = new JsWorker(builder.build());
            Map<String, Object> globalProps = model.getGlobalProps();
            if (globalProps != null) {
                jsWorker.setGlobalProperties(JavaOnlyMap.from(globalProps));
            }
            jsWorker.setOnMessageCallback(new IWorkerCallback() { // from class: com.ss.android.ugc.aweme.cjpay.hostimpl.container.jsworker.CJJSWorkerFactory$createJSWorker$4
                @Override // com.bytedance.vmsdk.worker.IWorkerCallback
                public final void execute(String str) {
                    ALogService aLogServiceLIZJ = CJHelper.LIZJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onMessageCallback: ");
                    sb.append(str);
                    aLogServiceLIZJ.i("CJJSWorkerFactory", StringBuilderCache.release(sb));
                }
            });
            jsWorker.setOnErrorCallback(new IWorkerCallback() { // from class: com.ss.android.ugc.aweme.cjpay.hostimpl.container.jsworker.CJJSWorkerFactory$createJSWorker$5
                @Override // com.bytedance.vmsdk.worker.IWorkerCallback
                public final void execute(String str) {
                    ALogService aLogServiceLIZJ = CJHelper.LIZJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onErrorCallback: ");
                    sb.append(str);
                    aLogServiceLIZJ.e("CJJSWorkerFactory", StringBuilderCache.release(sb));
                    CJJSWorkerModel.IJSWorkerLifecycle lifecycle = model.getLifecycle();
                    if (lifecycle != null) {
                        if (str == null) {
                            str = "";
                        }
                        lifecycle.onJSError(str);
                    }
                }
            });
            return new IHostJSWorker() { // from class: X.0pbJ
                @Override // com.bytedance.caijing.sdk.infra.base.api.container.IHostJSWorker
                public final void destroy() {
                    CJHelper.LIZJ().i("IHostJSWorker", "destroy: jsWorker.terminate()");
                    jsWorker.terminate();
                }

                @Override // com.bytedance.caijing.sdk.infra.base.api.container.IHostJSWorker
                public final void evaluateJavaScript(String str) {
                    ALogService aLogServiceLIZJ = CJHelper.LIZJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("evaluateJavaScript: ");
                    sb.append(str);
                    aLogServiceLIZJ.i("IHostJSWorker", StringBuilderCache.release(sb));
                    jsWorker.evaluateJavaScript(str);
                }
            };
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.hos1.con.jsw.CJJSWorkerFactory", "cjswor2", "java/lang/Throwable", ProfileManager.VERSION);
            ALogService aLogServiceLIZJ = CJHelper.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create JSWorker exception: ");
            sb.append(th.getMessage());
            aLogServiceLIZJ.e("CJJSWorkerFactory", StringBuilderCache.release(sb));
            return null;
        }
    }
}
