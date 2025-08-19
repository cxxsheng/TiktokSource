package Y;

import X.C1501310p3u;
import X.C1505450pAa;
import X.C1517610pUC;
import X.C1523430pda;
import X.C1561200qcV;
import X.C1571070qsQ;
import X.InterfaceC537170KvI;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge2.AbstractBridge;
import com.bytedance.ies.web.jsbridge2.Js2JavaCall;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.provider.LynxResCallback;
import com.lynx.tasm.provider.LynxResResponse;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.bullet.module.base.CommonBizWebView;
import com.ss.android.ugc.aweme.crossplatform.SkinHelper;
import com.ss.android.ugc.aweme.interceptor.IPrefetchInterceptorService;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanService;
import com.ss.android.ugc.aweme.scanhandler.LifeOfflineGeckoPreloadHandler;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS82S1000000_31;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ACallableS61S0300000_31 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            default:
                return null;
        }
    }

    public static final Object call$2(ACallableS61S0300000_31 aCallableS61S0300000_31) {
        ((CommonBizWebView) aCallableS61S0300000_31.l0).LJJ((Uri) aCallableS61S0300000_31.l1, (Bundle) aCallableS61S0300000_31.l2);
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS61S0300000_31 aCallableS61S0300000_31) {
        ((LifeOfflineGeckoPreloadHandler) aCallableS61S0300000_31.l0).handleOfflineScanFinish(((ScanResult) aCallableS61S0300000_31.l1).getResult());
        if (!((QrCodeScanService) aCallableS61S0300000_31.l2).LJ() || ((QrCodeScanService) aCallableS61S0300000_31.l2).LJIIJ(AppContextManager.INSTANCE.getApplicationContext())) {
            ((LifeOfflineGeckoPreloadHandler) aCallableS61S0300000_31.l0).preloadOfflineGeckoIfNeed();
        }
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS61S0300000_31 aCallableS61S0300000_31) {
        InputStream inputStreamLIZIZ = ((C1561200qcV) aCallableS61S0300000_31.l1).LIZIZ();
        ((LynxResResponse) aCallableS61S0300000_31.l2).setInputStream(inputStreamLIZIZ);
        if (inputStreamLIZIZ != null) {
            LynxResCallback lynxResCallback = ((C1571070qsQ) aCallableS61S0300000_31.l0).LIZ;
            if (lynxResCallback != null) {
                lynxResCallback.onSuccess((LynxResResponse) aCallableS61S0300000_31.l2);
                return Unit.INSTANCE;
            }
            return null;
        }
        LynxResCallback lynxResCallback2 = ((C1571070qsQ) aCallableS61S0300000_31.l0).LIZ;
        if (lynxResCallback2 != null) {
            lynxResCallback2.onFailed((LynxResResponse) aCallableS61S0300000_31.l2);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$0(ACallableS61S0300000_31 aCallableS61S0300000_31) {
        Object objCreateFailure;
        Context context;
        View hybridView;
        View hybridView2;
        View hybridView3;
        String canonicalName;
        AbstractBridge abstractBridge = (AbstractBridge) aCallableS61S0300000_31.l0;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aCallableS61S0300000_31.l1;
        Js2JavaCall js2JavaCall = (Js2JavaCall) aCallableS61S0300000_31.l2;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("action", "jsb_invoke");
            if (abstractBridge != null && (hybridView3 = abstractBridge.getHybridView()) != null && (canonicalName = hybridView3.getClass().getCanonicalName()) != null) {
                jSONObject.put("container", canonicalName);
                if (StringsKt__StringsKt.contains$default((CharSequence) canonicalName, (CharSequence) "bullet", false, 2, (Object) null)) {
                    jSONObject.put("type", "bullet");
                } else {
                    jSONObject.put("type", "others");
                }
            }
            C1517610pUC c1517610pUC = C1517610pUC.LIZ;
            if (abstractBridge != null && (hybridView2 = abstractBridge.getHybridView()) != null) {
                context = hybridView2.getContext();
            } else {
                context = null;
            }
            c1517610pUC.getClass();
            C1517610pUC.LIZIZ(context, jSONObject);
            if (abstractBridge != null) {
                hybridView = abstractBridge.getHybridView();
            } else {
                hybridView = null;
            }
            jSONObject.put("landing", CollectionsKt___CollectionsKt.joinToString$default(C1517610pUC.LIZJ(c1517610pUC, hybridView), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            JSONObject jSONObject2 = new JSONObject();
            if (!TextUtils.isEmpty((CharSequence) objectRef.element)) {
                jSONObject2.put("url", objectRef.element);
            }
            if (js2JavaCall != null) {
                jSONObject2.put("name", js2JavaCall.methodName);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("namespace", js2JavaCall.namespace);
                jSONObject3.put("JSSDK", js2JavaCall.version);
                jSONObject3.put("params", js2JavaCall.params);
                jSONObject3.put("__msg_type", js2JavaCall.type);
                jSONObject3.put("__callback_id", js2JavaCall.callbackId);
                jSONObject3.put("__iframe_url", js2JavaCall.iFrameUrl);
                jSONObject2.put("params", jSONObject3);
            }
            ApmAgent.monitorEvent("hybrid_security_monitor", jSONObject, null, jSONObject2);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.sec.pro13.DouyinProvider$DouyinMonitorProcessor$handleCall$4", "call-xLWZpok", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        return Result.m1865boximpl(objCreateFailure);
    }

    public static final Object call$1(ACallableS61S0300000_31 aCallableS61S0300000_31) throws JSONException {
        final JSONObject jSONObject = new JSONObject();
        String strOptString = ((JSONObject) aCallableS61S0300000_31.l0).optString("permissionGroup");
        ((C1501310p3u) aCallableS61S0300000_31.l1).getContextProviderFactory().provideInstance(IESJsBridge.class);
        for (Map.Entry entry : ((HashMap) C1505450pAa.LIZ(strOptString)).entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        jSONObject.put("code", 1);
        jSONObject.put("app_skin", SkinHelper.getSkinType());
        jSONObject.put("appTheme", TiktokSkinHelper.currentSkinName());
        jSONObject.put("statusBarHeight", StatusBarUtil.LIZ(0));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AppInfoMethod$handle$1_call");
        final InterfaceC537170KvI interfaceC537170KvI = (InterfaceC537170KvI) aCallableS61S0300000_31.l2;
        return Boolean.valueOf(transmitHandler.post(new Runnable() { // from class: X.0cqb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                interfaceC537170KvI.onRawSuccess(jSONObject);
            }
        }));
    }

    public static final Object call$3(ACallableS61S0300000_31 aCallableS61S0300000_31) {
        Object objCreateFailure;
        List<String> list = (List) aCallableS61S0300000_31.l0;
        IPrefetchInterceptorService iPrefetchInterceptorService = (IPrefetchInterceptorService) aCallableS61S0300000_31.l1;
        Map<String, String> map = (Map) aCallableS61S0300000_31.l2;
        try {
            for (String str : list) {
                if (iPrefetchInterceptorService == null || !iPrefetchInterceptorService.LIZ(str, null, map)) {
                    ResourceLoaderService resourceLoaderService = C1523430pda.LJ;
                    TaskConfig taskConfig = new TaskConfig("");
                    taskConfig.setDynamic(2);
                    taskConfig.setEnableCached(false);
                    taskConfig.setUseCdnLoader(false);
                    taskConfig.setUseAssetsLoader(false);
                    C1523430pda c1523430pda = C1523430pda.LIZ;
                    taskConfig.setChannel(C1523430pda.LIZ(str));
                    resourceLoaderService.loadAsync(str, taskConfig, new ALambdaS82S1000000_31(str, 13), new ALambdaS82S1000000_31(str, 14));
                }
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.LifeServiceGeckoResOptManager$preDownLoadTemplates$2", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            List list2 = (List) aCallableS61S0300000_31.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lynx templates ");
            sb.append(list2);
            sb.append(" preDownLoadTemplates error: ");
            sb.append(thM1869exceptionOrNullimpl);
            ALog.e("LifeServiceGeckoResOptManager", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS61S0300000_31(Object obj, AbstractBridge abstractBridge, Ref.ObjectRef<String> objectRef, Js2JavaCall js2JavaCall) {
        this.$t = js2JavaCall;
        this.l0 = obj;
        this.l1 = abstractBridge;
        this.l2 = objectRef;
    }
}
