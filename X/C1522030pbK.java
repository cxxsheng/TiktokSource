package X;

import android.content.Context;
import android.os.SystemClock;
import com.bytedance.caijing.sdk.biz.ccm.api.code.IJSWorker;
import com.bytedance.caijing.sdk.biz.ccm.api.code.IJavaScriptBridge;
import com.bytedance.caijing.sdk.biz.ccm.api.host.CJCcmHostApiService;
import com.bytedance.caijing.sdk.biz.ccm.api.host.ICJWidgetAdapter;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.jsbridge.JSModuleManager;
import com.bytedance.vmsdk.worker.IWorkerCallback;
import com.bytedance.vmsdk.worker.InitParams;
import com.bytedance.vmsdk.worker.JsWorker;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import com.ss.android.ugc.aweme.cjpay.hostimpl.ccm.CJWidgetAdapter;
import com.ss.android.ugc.aweme.cjpay.hostimpl.ccm.JSWorkerBridge;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pbK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522030pbK implements CJCcmHostApiService {
    @Override // com.bytedance.caijing.sdk.biz.ccm.api.host.CJCcmHostApiService
    public final ICJWidgetAdapter getWidgetAdapter() {
        return CJWidgetAdapter.LIZ;
    }

    @Override // com.bytedance.caijing.sdk.biz.ccm.api.host.CJCcmHostApiService
    public final void initJSWorker(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (JsWorker.isIsInitialised()) {
            CJHelper.LIZJ().i("CcmHostServiceImpl", "JsWorker 已经初始化完成");
            return;
        }
        CJHelper.LIZJ().i("CcmHostServiceImpl", "执行 JsWorker 初始化");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zInitialize = JsWorker.initialize();
        ALogService aLogServiceLIZJ = CJHelper.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("执行 JsWorker 初始化结果：");
        sb.append(zInitialize);
        sb.append(", 耗时：");
        sb.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
        aLogServiceLIZJ.i("CcmHostServiceImpl", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.caijing.sdk.biz.ccm.api.host.CJCcmHostApiService
    public final IJSWorker createJSWorker(Context context, final int i, final IJavaScriptBridge bridge) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        try {
            JSModuleManager jSModuleManager = new JSModuleManager(context);
            jSModuleManager.registerModule("CJCodeBridge", JSWorkerBridge.class, bridge);
            InitParams.Builder builder = new InitParams.Builder();
            builder.withBizName("biz_cjpay_ccm");
            builder.withEngineType(JsWorker.EngineType.QUICKJS);
            builder.withJSModuleManager(jSModuleManager);
            builder.withCodeCachePath(null);
            builder.withEnableInspector(false);
            final JsWorker jsWorker = new JsWorker(builder.build());
            jsWorker.setOnMessageCallback(new IWorkerCallback() { // from class: com.ss.android.ugc.aweme.cjpay.hostimpl.ccm.JSWorkerFactory$createJSWorker$1
                @Override // com.bytedance.vmsdk.worker.IWorkerCallback
                public final void execute(String str) {
                    ALogService aLogServiceLIZJ = CJHelper.LIZJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onMessageCallback: ");
                    sb.append(str);
                    aLogServiceLIZJ.d("CcmJSWorker", StringBuilderCache.release(sb));
                }
            });
            jsWorker.setOnErrorCallback(new IWorkerCallback() { // from class: com.ss.android.ugc.aweme.cjpay.hostimpl.ccm.JSWorkerFactory$createJSWorker$2
                @Override // com.bytedance.vmsdk.worker.IWorkerCallback
                public final void execute(String str) {
                    IJavaScriptBridge iJavaScriptBridge = bridge;
                    int i2 = i;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("jsWorker callback error: ");
                    sb.append(str);
                    iJavaScriptBridge.callbackError(i2, 1001, StringBuilderCache.release(sb));
                    ALogService aLogServiceLIZJ = CJHelper.LIZJ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onErrorCallback: ");
                    sb2.append(str);
                    aLogServiceLIZJ.e("CcmJSWorker", StringBuilderCache.release(sb2));
                }
            });
            return new IJSWorker() { // from class: X.0pbL
                @Override // com.bytedance.caijing.sdk.biz.ccm.api.code.IJSWorker
                public final void evaluateJavaScript(String script) {
                    Intrinsics.checkNotNullParameter(script, "script");
                    jsWorker.evaluateJavaScript(script);
                }
            };
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.hos1.cc.jsw2", "cjswor2", "java/lang/Throwable", ProfileManager.VERSION);
            ALogService aLogServiceLIZJ = CJHelper.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create JSWorker exception: ");
            sb.append(th.getMessage());
            aLogServiceLIZJ.e("CcmJSWorker", StringBuilderCache.release(sb));
            return null;
        }
    }
}
