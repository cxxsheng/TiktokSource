package Y;

import O.O;
import X.AbstractC517701tE;
import X.C0H3L;
import X.C1152650fzY;
import X.C1502910p6U;
import X.C1539480q3T;
import X.C1549160qJ5;
import X.C1561200qcV;
import X.C1561210qcW;
import X.C1GXQ;
import X.C215245195k;
import X.InterfaceC1497230oxK;
import android.content.ContentResolver;
import android.content.Context;
import android.provider.CalendarContract;
import android.util.Pair;
import androidx.core.view.MotionEventCompat;
import bolts.Task;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.web.model.AnnieXWebModel;
import com.bytedance.android.monitor.HybridMonitor;
import com.bytedance.android.monitor.webview.TTLiveWebViewMonitorDefault;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.utils.Identifier;
import com.bytedance.ies.im.core.api.exp.IMDBReconstructSetting;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.platform.web.WebBDXBridge;
import com.bytedance.sdk.xbridge.cn.platform.web.WebBridgeCall;
import com.bytedance.sdk.xbridge.cn.protocol.BridgeResultCallback;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.im.platform.PlatformAbility;
import com.lynx.tasm.component.DynamicComponentFetcher;
import com.lynx.tasm.provider.AbsTemplateProvider;
import com.lynx.tasm.resourceprovider.LynxResourceCallback;
import com.lynx.tasm.resourceprovider.LynxResourceResponse;
import com.lynx.tasm.resourceprovider.template.TemplateProviderResult;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.bullet.business.PassBackWebInfoBusiness;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.workbench.bridge.xbrige.idl_bridges.ImToolRecoveryChatStartCheckMethod;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLDecoder;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ACallableS125S0200000_31 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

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
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            case 12:
                return call$12(this);
            case 13:
                return call$13(this);
            case 14:
                return call$14(this);
            case 15:
                return call$15(this);
            case 16:
                return call$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return call$17(this);
            case 18:
                return call$18(this);
            case 19:
                return call$19(this);
            case 20:
                return call$20(this);
            case 21:
                return call$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return call$22(this);
            default:
                return null;
        }
    }

    public static final Object call$10(ACallableS125S0200000_31 aCallableS125S0200000_31) {
        LynxResourceCallback lynxResourceCallback = (LynxResourceCallback) aCallableS125S0200000_31.l0;
        if (lynxResourceCallback != null) {
            lynxResourceCallback.onResponse(LynxResourceResponse.onSuccess((byte[]) aCallableS125S0200000_31.l1));
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$12(ACallableS125S0200000_31 aCallableS125S0200000_31) {
        LynxResourceCallback lynxResourceCallback = (LynxResourceCallback) aCallableS125S0200000_31.l0;
        if (lynxResourceCallback != null) {
            lynxResourceCallback.onResponse(LynxResourceResponse.onSuccess(TemplateProviderResult.fromBinary((byte[]) aCallableS125S0200000_31.l1)));
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$14(ACallableS125S0200000_31 aCallableS125S0200000_31) {
        AbsTemplateProvider.Callback callback = (AbsTemplateProvider.Callback) aCallableS125S0200000_31.l0;
        if (callback != null) {
            callback.onSuccess((byte[]) aCallableS125S0200000_31.l1);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$17(ACallableS125S0200000_31 aCallableS125S0200000_31) {
        FeedRawAdLogServiceImpl.LJLLI().LIZLLL((Context) aCallableS125S0200000_31.l0, (C215245195k) aCallableS125S0200000_31.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$8(ACallableS125S0200000_31 aCallableS125S0200000_31) {
        AbsTemplateProvider.Callback callback = (AbsTemplateProvider.Callback) aCallableS125S0200000_31.l0;
        if (callback != null) {
            callback.onSuccess((byte[]) aCallableS125S0200000_31.l1);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$0(ACallableS125S0200000_31 aCallableS125S0200000_31) {
        JSONObject jSONObject = new JSONObject();
        String string = ((AnnieXWebModel) aCallableS125S0200000_31.l0).c.toString();
        Intrinsics.checkNotNullExpressionValue(string, "annieXWebModel.originalUri.toString()");
        final WebBridgeCall webBridgeCall = new WebBridgeCall("anniex.preInit", jSONObject, string);
        AnnieXWebModel annieXWebModel = (AnnieXWebModel) aCallableS125S0200000_31.l0;
        webBridgeCall.LJJIJIIJIL = true;
        String str = annieXWebModel.a;
        String str2 = "webcast";
        if (!Intrinsics.areEqual(str, "webcast")) {
            str2 = "";
        }
        webBridgeCall.LIZJ = str2;
        ((WebBDXBridge) aCallableS125S0200000_31.l1).handleCallV2(webBridgeCall, new BridgeResultCallback<JSONObject>(webBridgeCall) { // from class: X.0pFA
            @Override // com.bytedance.sdk.xbridge.cn.protocol.BridgeResultCallback
            public final void dispatchPlatformInvoke(JSONObject data) {
                Intrinsics.checkNotNullParameter(data, "data");
            }
        });
        return Unit.INSTANCE;
    }

    public static final Object call$11(ACallableS125S0200000_31 aCallableS125S0200000_31) {
        LynxResourceCallback lynxResourceCallback = (LynxResourceCallback) aCallableS125S0200000_31.l0;
        if (lynxResourceCallback != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stream write error, ");
            sb.append(((Throwable) aCallableS125S0200000_31.l1).getMessage());
            lynxResourceCallback.onResponse(LynxResourceResponse.onFailed(new Error(StringBuilderCache.release(sb))));
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$13(ACallableS125S0200000_31 aCallableS125S0200000_31) {
        LynxResourceCallback lynxResourceCallback = (LynxResourceCallback) aCallableS125S0200000_31.l0;
        if (lynxResourceCallback != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stream write error, ");
            sb.append(((Throwable) aCallableS125S0200000_31.l1).getMessage());
            lynxResourceCallback.onResponse(LynxResourceResponse.onFailed(new Error(StringBuilderCache.release(sb))));
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$15(ACallableS125S0200000_31 aCallableS125S0200000_31) {
        AbsTemplateProvider.Callback callback = (AbsTemplateProvider.Callback) aCallableS125S0200000_31.l0;
        if (callback != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stream write error, ");
            sb.append(((Throwable) aCallableS125S0200000_31.l1).getMessage());
            callback.onFailed(StringBuilderCache.release(sb));
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$2(ACallableS125S0200000_31 aCallableS125S0200000_31) {
        try {
            byte[] bArrProvideByteArray = ((ResourceInfo) aCallableS125S0200000_31.l0).provideByteArray();
            if (bArrProvideByteArray != null && bArrProvideByteArray.length != 0) {
                ((DynamicComponentFetcher.LoadedHandler) aCallableS125S0200000_31.l1).onComponentLoaded(bArrProvideByteArray, null);
            } else {
                ((DynamicComponentFetcher.LoadedHandler) aCallableS125S0200000_31.l1).onComponentLoaded(null, new Throwable("ResourceLoader stream empty"));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ly.res2.DefaultDynamicComponentFetcher$loadDynamicComponent$1$resolveCb$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            ((DynamicComponentFetcher.LoadedHandler) aCallableS125S0200000_31.l1).onComponentLoaded(null, th);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$9(ACallableS125S0200000_31 aCallableS125S0200000_31) {
        AbsTemplateProvider.Callback callback = (AbsTemplateProvider.Callback) aCallableS125S0200000_31.l0;
        if (callback != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stream write error, ");
            sb.append(((Throwable) aCallableS125S0200000_31.l1).getMessage());
            callback.onFailed(StringBuilderCache.release(sb));
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$1(ACallableS125S0200000_31 aCallableS125S0200000_31) {
        AnnieXLynxView annieXLynxView;
        InputStream inputStreamProvideInputStream = ((ResourceInfo) aCallableS125S0200000_31.l0).provideInputStream();
        if (inputStreamProvideInputStream != null) {
            try {
                inputStreamProvideInputStream.reset();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann1.ui.AnnieXDefaultLynxViewClient$deleteResourceWhen100Error$1$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                BulletLogger bulletLogger = BulletLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lynx error, read file failed ");
                sb.append(th.getMessage());
                bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XLynxKit");
            }
        }
        BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("lynx error, 100 error,delete local resource url=");
        sb2.append(((ResourceInfo) aCallableS125S0200000_31.l0).getSrcUri());
        String strRelease = StringBuilderCache.release(sb2);
        String bid = null;
        bulletLogger2.printLog(strRelease, LogLevel.I, "XLynxKit");
        ResourceLoader resourceLoader = ResourceLoader.INSTANCE;
        WeakReference<AnnieXLynxView> weakReference = ((C1539480q3T) aCallableS125S0200000_31.l1).c;
        if (weakReference != null && (annieXLynxView = weakReference.get()) != null) {
            bid = annieXLynxView.getBid();
        }
        resourceLoader.with(bid, "default_bid").deleteResource((ResourceInfo) aCallableS125S0200000_31.l0);
        return Unit.INSTANCE;
    }

    public static final Object call$16(ACallableS125S0200000_31 aCallableS125S0200000_31) throws JSONException, UnsupportedEncodingException {
        long jLongValue;
        String value;
        Long longOrNull;
        JSONObject jSONObject = new JSONObject();
        try {
            try {
                value = ((C1549160qJ5) aCallableS125S0200000_31.l0).LJJLIL.getValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.bu.PassBackWebInfoBusiness$monitorUrlEmpty$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (value != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(value)) != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            jSONObject.put("cid", jLongValue);
            JSONArray jSONArray = new JSONArray();
            Set<String> setKeySet = ((PassBackWebInfoBusiness) aCallableS125S0200000_31.l1).LJIIJ().keySet();
            if (setKeySet != null) {
                PassBackWebInfoBusiness passBackWebInfoBusiness = (PassBackWebInfoBusiness) aCallableS125S0200000_31.l1;
                for (String str : setKeySet) {
                    passBackWebInfoBusiness.getClass();
                    String strDecode = URLDecoder.decode(str, "UTF-8");
                    Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
                    jSONArray.put(strDecode);
                }
            }
            jSONObject.put("url_array", jSONArray);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bul.bu.PassBackWebInfoBusiness$monitorUrlEmpty$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
        }
        TerminalMonitor.monitorCommonLog("aweme_ad_pass_back_web_info_url_empty", jSONObject);
        return Unit.INSTANCE;
    }

    public static final Object call$19(ACallableS125S0200000_31 aCallableS125S0200000_31) {
        Object objCreateFailure;
        String strLIZIZ;
        XContextProviderFactory xContextProviderFactory = (XContextProviderFactory) aCallableS125S0200000_31.l0;
        Map map = (Map) aCallableS125S0200000_31.l1;
        try {
            Identifier identifier = (Identifier) C1152650fzY.LIZ(xContextProviderFactory, Identifier.class);
            C1GXQ c1gxq = new C1GXQ("bdx_monitor_xbridge_error");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", map.get("code"));
            jSONObject.put(PushMessageHelper.ERROR_MESSAGE, map.get(PushMessageHelper.ERROR_MESSAGE));
            jSONObject.put("method_name", map.get("method_name"));
            c1gxq.LIZLLL = jSONObject;
            c1gxq.LJIIIZ = true;
            if (identifier == null) {
                strLIZIZ = null;
            } else {
                strLIZIZ = identifier.LIZIZ();
            }
            c1gxq.LIZ = strLIZIZ;
            c1gxq.LJIIJ = new TTLiveWebViewMonitorDefault();
            HybridMonitor.getInstance().customReport(c1gxq.LIZ());
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.xb.dep.ru.XHostLogDependImpl$reportJSBError$1", "call-xLWZpok", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        return Result.m1865boximpl(objCreateFailure);
    }

    public static final Object call$20(ACallableS125S0200000_31 aCallableS125S0200000_31) {
        Object objCreateFailure;
        String strLIZIZ;
        IBDXBridgeContext iBDXBridgeContext = (IBDXBridgeContext) aCallableS125S0200000_31.l0;
        Map map = (Map) aCallableS125S0200000_31.l1;
        try {
            Identifier identifier = (Identifier) C1152650fzY.LIZIZ(iBDXBridgeContext, Identifier.class);
            C1GXQ c1gxq = new C1GXQ("bdx_monitor_xbridge_error");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", map.get("code"));
            jSONObject.put(PushMessageHelper.ERROR_MESSAGE, map.get(PushMessageHelper.ERROR_MESSAGE));
            jSONObject.put("method_name", map.get("method_name"));
            c1gxq.LIZLLL = jSONObject;
            c1gxq.LJIIIZ = true;
            if (identifier == null) {
                strLIZIZ = null;
            } else {
                strLIZIZ = identifier.LIZIZ();
            }
            c1gxq.LIZ = strLIZIZ;
            c1gxq.LJIIJ = new TTLiveWebViewMonitorDefault();
            HybridMonitor.getInstance().customReport(c1gxq.LIZ());
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.xb.dep.ru.BDXHostLogDependImpl$reportJSBError$1", "call-xLWZpok", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        return Result.m1865boximpl(objCreateFailure);
    }

    public static final Object call$21(ACallableS125S0200000_31 aCallableS125S0200000_31) {
        C1502910p6U params = (C1502910p6U) aCallableS125S0200000_31.l0;
        ContentResolver contentResolver = (ContentResolver) aCallableS125S0200000_31.l1;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
        boolean z = false;
        try {
            String[] strArr = new String[1];
            String str = params.LIZ;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eventID");
                str = null;
            }
            strArr[0] = str;
            if (C0H3L.LIZ(contentResolver, CalendarContract.Events.CONTENT_URI, strArr) > 0) {
                z = true;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.xb.sys3.br.cal.reducer.CalendarRemoveReducer$Companion", "deleteCalendar", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.d("CalendarRemoveReducer", O.C("deleteCalendar: error occurs here! msg = ", th.getMessage()));
        }
        return Boolean.valueOf(z);
    }

    public static final Object call$22(ACallableS125S0200000_31 aCallableS125S0200000_31) {
        InputStream inputStreamLIZIZ = ((C1561200qcV) aCallableS125S0200000_31.l1).LIZIZ();
        if (inputStreamLIZIZ != null) {
            Throwable th = null;
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    ByteStreamsKt.copyTo$default(inputStreamLIZIZ, byteArrayOutputStream, 0, 2, null);
                    ((C1561210qcW) aCallableS125S0200000_31.l0).LIZ.onResponse(com.lynx.tasm.provider.LynxResourceResponse.success(byteArrayOutputStream.toByteArray()));
                    CloseableKt.closeFinally(byteArrayOutputStream, null);
                    CloseableKt.closeFinally(inputStreamLIZIZ, null);
                } finally {
                    th = th;
                }
            } finally {
            }
        } else {
            com.lynx.tasm.provider.LynxResourceCallback lynxResourceCallback = ((C1561210qcW) aCallableS125S0200000_31.l0).LIZ;
            com.lynx.tasm.provider.LynxResourceResponse lynxResourceResponseFailed = com.lynx.tasm.provider.LynxResourceResponse.failed(-1, new Error("InputStream is null"));
            if (lynxResourceResponseFailed != null) {
                lynxResourceCallback.onResponse(lynxResourceResponseFailed);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.lynx.tasm.provider.LynxResourceResponse<kotlin.ByteArray>");
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS125S0200000_31 aCallableS125S0200000_31) {
        try {
            InputStream inputStreamProvideInputStream = ((ResourceInfo) aCallableS125S0200000_31.l0).provideInputStream();
            if (inputStreamProvideInputStream != null) {
                AbsTemplateProvider.Callback callback = (AbsTemplateProvider.Callback) aCallableS125S0200000_31.l1;
                Throwable th = null;
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        ByteStreamsKt.copyTo$default(inputStreamProvideInputStream, byteArrayOutputStream, 0, 2, null);
                        Task taskCall = Task.call(new ACallableS125S0200000_31(callback, byteArrayOutputStream.toByteArray(), 8), Task.UI_THREAD_EXECUTOR);
                        CloseableKt.closeFinally(byteArrayOutputStream, null);
                        CloseableKt.closeFinally(inputStreamProvideInputStream, null);
                        return taskCall;
                    } finally {
                        th = th;
                    }
                } catch (Throwable th2) {
                    try {
                        CatcherTrace.reportThrowable(th2, "c.b.ie.bul.ly.res2.DefaultTemplateProvider$loadTemplate$2$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            th = th3;
                            th = th2;
                            CloseableKt.closeFinally(inputStreamProvideInputStream, th);
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
            } else {
                return Task.call(new ACallableS418S0100000_31((AbsTemplateProvider.Callback) aCallableS125S0200000_31.l1, 4), Task.UI_THREAD_EXECUTOR);
            }
        } catch (Throwable th5) {
            CatcherTrace.reportThrowable(th5, "c.b.ie.bul.ly.res2.DefaultTemplateProvider$loadTemplate$2$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            return Task.call(new ACallableS125S0200000_31((AbsTemplateProvider.Callback) aCallableS125S0200000_31.l1, th5, 9), Task.UI_THREAD_EXECUTOR);
        }
    }

    public static final Object call$4(ACallableS125S0200000_31 aCallableS125S0200000_31) {
        try {
            InputStream inputStreamProvideInputStream = ((ResourceInfo) aCallableS125S0200000_31.l0).provideInputStream();
            if (inputStreamProvideInputStream != null) {
                LynxResourceCallback lynxResourceCallback = (LynxResourceCallback) aCallableS125S0200000_31.l1;
                Throwable th = null;
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        ByteStreamsKt.copyTo$default(inputStreamProvideInputStream, byteArrayOutputStream, 0, 2, null);
                        Task taskCall = Task.call(new ACallableS125S0200000_31(lynxResourceCallback, byteArrayOutputStream.toByteArray(), 10), Task.UI_THREAD_EXECUTOR);
                        CloseableKt.closeFinally(byteArrayOutputStream, null);
                        CloseableKt.closeFinally(inputStreamProvideInputStream, null);
                        return taskCall;
                    } finally {
                        th = th;
                    }
                } catch (Throwable th2) {
                    try {
                        CatcherTrace.reportThrowable(th2, "c.b.ie.bul.ly.res2.DefaultTemplateResourceProvider$fetchSSRData$2$2$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            th = th3;
                            th = th2;
                            CloseableKt.closeFinally(inputStreamProvideInputStream, th);
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
            } else {
                return Task.call(new ACallableS418S0100000_31((LynxResourceCallback) aCallableS125S0200000_31.l1, 5), Task.UI_THREAD_EXECUTOR);
            }
        } catch (Throwable th5) {
            CatcherTrace.reportThrowable(th5, "c.b.ie.bul.ly.res2.DefaultTemplateResourceProvider$fetchSSRData$2$2$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            return Task.call(new ACallableS125S0200000_31((LynxResourceCallback) aCallableS125S0200000_31.l1, th5, 11), Task.UI_THREAD_EXECUTOR);
        }
    }

    public static final Object call$5(ACallableS125S0200000_31 aCallableS125S0200000_31) {
        try {
            InputStream inputStreamProvideInputStream = ((ResourceInfo) aCallableS125S0200000_31.l0).provideInputStream();
            if (inputStreamProvideInputStream != null) {
                LynxResourceCallback lynxResourceCallback = (LynxResourceCallback) aCallableS125S0200000_31.l1;
                Throwable th = null;
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        ByteStreamsKt.copyTo$default(inputStreamProvideInputStream, byteArrayOutputStream, 0, 2, null);
                        Task taskCall = Task.call(new ACallableS125S0200000_31(lynxResourceCallback, byteArrayOutputStream.toByteArray(), 12), Task.UI_THREAD_EXECUTOR);
                        CloseableKt.closeFinally(byteArrayOutputStream, null);
                        CloseableKt.closeFinally(inputStreamProvideInputStream, null);
                        return taskCall;
                    } finally {
                        th = th;
                    }
                } catch (Throwable th2) {
                    try {
                        CatcherTrace.reportThrowable(th2, "c.b.ie.bul.ly.res2.DefaultTemplateResourceProvider$fetchTemplate$2$2$resolveCb$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            th = th3;
                            th = th2;
                            CloseableKt.closeFinally(inputStreamProvideInputStream, th);
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
            } else {
                return Task.call(new ACallableS418S0100000_31((LynxResourceCallback) aCallableS125S0200000_31.l1, 6), Task.UI_THREAD_EXECUTOR);
            }
        } catch (Throwable th5) {
            CatcherTrace.reportThrowable(th5, "c.b.ie.bul.ly.res2.DefaultTemplateResourceProvider$fetchTemplate$2$2$resolveCb$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            return Task.call(new ACallableS125S0200000_31((LynxResourceCallback) aCallableS125S0200000_31.l1, th5, 13), Task.UI_THREAD_EXECUTOR);
        }
    }

    public static final Object call$6(ACallableS125S0200000_31 aCallableS125S0200000_31) {
        byte[] bArrProvideByteArray = ((ResourceInfo) aCallableS125S0200000_31.l0).provideByteArray();
        boolean z = false;
        if (bArrProvideByteArray != null && bArrProvideByteArray.length != 0) {
            z = true;
        }
        if (z) {
            ((com.lynx.tasm.provider.LynxResourceCallback) aCallableS125S0200000_31.l1).onResponse(com.lynx.tasm.provider.LynxResourceResponse.success(bArrProvideByteArray));
            BulletLogger.INSTANCE.printLog("get external js resource success", LogLevel.I, "XLynxKit ExternalJSProvider");
        } else {
            com.lynx.tasm.provider.LynxResourceCallback lynxResourceCallback = (com.lynx.tasm.provider.LynxResourceCallback) aCallableS125S0200000_31.l1;
            com.lynx.tasm.provider.LynxResourceResponse lynxResourceResponseFailed = com.lynx.tasm.provider.LynxResourceResponse.failed(-1, new Error("InputStream is null"));
            Intrinsics.checkNotNull(lynxResourceResponseFailed, "null cannot be cast to non-null type com.lynx.tasm.provider.LynxResourceResponse<kotlin.ByteArray>");
            lynxResourceCallback.onResponse(lynxResourceResponseFailed);
            BulletLogger.INSTANCE.printLog("get external js resource failed: InputStream is null", LogLevel.E, "XLynxKit ExternalJSProvider");
        }
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS125S0200000_31 aCallableS125S0200000_31) {
        try {
            InputStream inputStreamProvideInputStream = ((ResourceInfo) aCallableS125S0200000_31.l0).provideInputStream();
            if (inputStreamProvideInputStream != null) {
                AbsTemplateProvider.Callback callback = (AbsTemplateProvider.Callback) aCallableS125S0200000_31.l1;
                Throwable th = null;
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        ByteStreamsKt.copyTo$default(inputStreamProvideInputStream, byteArrayOutputStream, 0, 2, null);
                        Task taskCall = Task.call(new ACallableS125S0200000_31(callback, byteArrayOutputStream.toByteArray(), 14), Task.UI_THREAD_EXECUTOR);
                        CloseableKt.closeFinally(byteArrayOutputStream, null);
                        CloseableKt.closeFinally(inputStreamProvideInputStream, null);
                        return taskCall;
                    } finally {
                        th = th;
                    }
                } catch (Throwable th2) {
                    try {
                        CatcherTrace.reportThrowable(th2, "c.b.ie.bul.ly.res2.GlobalTemplateProvider$loadTemplate$2$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            th = th3;
                            th = th2;
                            CloseableKt.closeFinally(inputStreamProvideInputStream, th);
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
            } else {
                return Task.call(new ACallableS418S0100000_31((AbsTemplateProvider.Callback) aCallableS125S0200000_31.l1, 7), Task.UI_THREAD_EXECUTOR);
            }
        } catch (Throwable th5) {
            CatcherTrace.reportThrowable(th5, "c.b.ie.bul.ly.res2.GlobalTemplateProvider$loadTemplate$2$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            return Task.call(new ACallableS125S0200000_31((AbsTemplateProvider.Callback) aCallableS125S0200000_31.l1, th5, 15), Task.UI_THREAD_EXECUTOR);
        }
    }

    public static final Object call$18(ACallableS125S0200000_31 aCallableS125S0200000_31) {
        String str;
        Pair pair;
        boolean z;
        Pair<Integer, Boolean> pairLIZ = ((AbstractC517701tE) ((ImToolRecoveryChatStartCheckMethod) aCallableS125S0200000_31.l0).d.getValue()).LIZ();
        final Boolean bool = (Boolean) pairLIZ.second;
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("isDBCorrupted", bool);
        if (bool.booleanValue()) {
            long jLJI = 0;
            try {
                Pair<Long, Long> pairLIZIZ = ((AbstractC517701tE) ((ImToolRecoveryChatStartCheckMethod) aCallableS125S0200000_31.l0).d.getValue()).LIZIZ(IMDBReconstructSetting.getReconstructMinFreeSpace());
                if (((Number) pairLIZIZ.first).longValue() >= ((Number) pairLIZIZ.second).longValue()) {
                    z = true;
                } else {
                    z = false;
                }
                Boolean boolValueOf = Boolean.valueOf(z);
                long jLongValue = ((Number) pairLIZIZ.second).longValue();
                Object first = pairLIZIZ.first;
                Intrinsics.checkNotNullExpressionValue(first, "first");
                pair = new Pair(boolValueOf, Long.valueOf(RangesKt___RangesKt.coerceAtLeast(jLongValue - ((Number) first).longValue(), 0L)));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.wor2.br.xbrige.id.ImToolRecoveryChatStartCheckMethod$handle$2", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                pair = new Pair(Boolean.FALSE, 0L);
            }
            try {
                jLJI = (long) (1024 * PlatformAbility.LIZIZ.getUg().LJI());
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.sd.wor2.br.xbrige.id.ImToolRecoveryChatStartCheckMethod$handle$2", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("need_repair", Boolean.TRUE);
            linkedHashMap2.put("is_space_enough", pair.first);
            linkedHashMap2.put("app_cache_kb", Long.valueOf(jLJI));
            linkedHashMap2.put("need_clean_app_space_kb", pair.second);
            linkedHashMap.put("extraParams", linkedHashMap2);
            str = null;
            IMLog2.LJIIJ(IMModuleTag.DBRepair, "RepairFromService,reason=" + pairLIZ.first + ",isSpaceEnough=" + pair.first + ",appCache=" + jLJI + ",needCleanKb=" + pair.second, null);
        } else {
            str = null;
            IMLog2.LJIIJ(IMModuleTag.DBRepair, "RepairFromService, no need to repair", null);
        }
        CompletionBlock.DefaultImpls.onSuccess$default((CompletionBlock) aCallableS125S0200000_31.l1, new InterfaceC1497230oxK(bool, linkedHashMap) { // from class: X.08Cn
            public Boolean LIZ;
            public final /* synthetic */ Map<String, Object> LIZIZ;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
            public final Map<String, Object> convert() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC1497230oxK
            public final Boolean isDBCorrupted() {
                return this.LIZ;
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
            public final JSONObject toJSON() {
                return new JSONObject(this.LIZIZ);
            }

            @Override // X.InterfaceC1497230oxK
            public final void setDBCorrupted(Boolean bool2) {
                this.LIZ = bool2;
            }

            {
                this.LIZIZ = linkedHashMap;
                this.LIZ = bool;
            }
        }, str, 2, str);
        return Unit.INSTANCE;
    }

    public ACallableS125S0200000_31(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
