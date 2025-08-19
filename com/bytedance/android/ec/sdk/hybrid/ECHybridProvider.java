package com.bytedance.android.ec.sdk.hybrid;

import X.InterfaceC618370O7c;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.base.log.ECBaseExceptionMonitor;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.model.hybrid.IECBridgeMethod;
import com.bytedance.android.ec.sdk.plugin.PluginHybridConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECHybridProvider {
    public static final ECHybridProvider INSTANCE = new ECHybridProvider();

    public final Map<String, Object> provideHostMethods(Context context, Object obj) {
        boolean zEnableNewHostJsbRegister;
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC618370O7c interfaceC618370O7c = (InterfaceC618370O7c) ECServiceManager.INSTANCE.getPluginService(InterfaceC618370O7c.class);
        if (interfaceC618370O7c != null) {
            zEnableNewHostJsbRegister = interfaceC618370O7c.enableNewHostJsbRegister();
        } else {
            zEnableNewHostJsbRegister = false;
        }
        if (zEnableNewHostJsbRegister) {
            if (!(obj instanceof IESJsBridge)) {
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (IECBridgeMethod iECBridgeMethod : PluginHybridConfig.INSTANCE.createHostBridges()) {
                linkedHashMap.put(iECBridgeMethod.getName(), hostBridgeMethodAdapter(context, iECBridgeMethod, (IESJsBridge) obj));
            }
            return linkedHashMap;
        }
        try {
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ec.core.hybrid.utils.ECHostHybridUtil").getDeclaredMethod("provideHostMethods", Context.class, Object.class), null, new Object[]{context, obj});
            if (!(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof Map)) {
                return null;
            }
            return (Map) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.sd.hy.ech18", "pro12hosmet5", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ec-sdk: provide host methods error: ");
            sb.append(e.getMessage());
            System.out.println((Object) StringBuilderCache.release(sb));
            if (!(obj instanceof IESJsBridge)) {
                return null;
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (IECBridgeMethod iECBridgeMethod2 : PluginHybridConfig.INSTANCE.createHostBridges()) {
                linkedHashMap2.put(iECBridgeMethod2.getName(), hostBridgeMethodAdapter(context, iECBridgeMethod2, (IESJsBridge) obj));
            }
            return linkedHashMap2;
        }
    }

    @JvmStatic
    public static final IJavaMethod hostBridgeMethodAdapter(final Context context, final IECBridgeMethod bridgeMethod, final IESJsBridge iesJsBridge) {
        Intrinsics.checkNotNullParameter(bridgeMethod, "bridgeMethod");
        Intrinsics.checkNotNullParameter(iesJsBridge, "iesJsBridge");
        return new IJavaMethod() { // from class: X.0qHX
            @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
            public final void call(JsMsg jsMsg, JSONObject jSONObject) throws JSONException {
                try {
                    JSONObject jSONObject2 = jsMsg.params;
                    if (jSONObject2 == null) {
                        return;
                    }
                    jSONObject2.put("func", jsMsg.func);
                    jSONObject2.put("permissionGroup", jsMsg.permissionGroup);
                    final String callback_id = jsMsg.callback_id;
                    Intrinsics.checkNotNullExpressionValue(callback_id, "callback_id");
                    jsMsg.needCallback = false;
                    final String iFrameUrl = jsMsg.iFrameUrl;
                    Intrinsics.checkNotNullExpressionValue(iFrameUrl, "iFrameUrl");
                    IECBridgeMethod iECBridgeMethod = bridgeMethod;
                    Context context2 = context;
                    final IESJsBridge iESJsBridge = iesJsBridge;
                    IECBridgeMethod.DefaultImpls.handle$default(iECBridgeMethod, context2, jSONObject2, new IECBridgeMethod.ICallback() { // from class: X.0Kw8
                        @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod.ICallback
                        public final void onError(int i, String message, JSONObject data) {
                            Intrinsics.checkNotNullParameter(message, "message");
                            Intrinsics.checkNotNullParameter(data, "data");
                        }

                        @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod.ICallback
                        public final void onComplete(JSONObject data) throws JSONException {
                            Intrinsics.checkNotNullParameter(data, "data");
                            if (!TextUtils.isEmpty(iFrameUrl)) {
                                iESJsBridge.invokeJsCallbackToIFrame(iFrameUrl, callback_id, data);
                            } else {
                                iESJsBridge.invokeJsCallback(callback_id, data);
                            }
                        }

                        @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod.ICallback
                        public final void onError(int i, String message) throws JSONException {
                            Intrinsics.checkNotNullParameter(message, "message");
                            JSONObject jSONObject3 = new JSONObject();
                            try {
                                jSONObject3.put("code", i);
                                jSONObject3.put("msg", message);
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.e.sd.hy.ECHybridProvider$hostBridgeMethodAdapter$1$1", "oer", "org/json/JSONException", ProfileManager.VERSION);
                                ECBaseExceptionMonitor.INSTANCE.ensureNotReachHere(e);
                            }
                            if (!TextUtils.isEmpty(iFrameUrl)) {
                                iESJsBridge.invokeJsCallbackToIFrame(iFrameUrl, callback_id, jSONObject3);
                            } else {
                                iESJsBridge.invokeJsCallback(callback_id, jSONObject3);
                            }
                        }
                    }, new IECBridgeMethod.IEventSender() { // from class: X.0qHe
                        @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod.IEventSender
                        public final void sendEvent(String name, JSONObject params) throws JSONException {
                            Intrinsics.checkNotNullParameter(name, "name");
                            Intrinsics.checkNotNullParameter(params, "params");
                            iESJsBridge.sendJsEvent(name, params);
                        }
                    }, null, 16, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.sd.hy.ECHybridProvider$hostBridgeMethodAdapter$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    ECBaseExceptionMonitor.INSTANCE.ensureNotReachHere(e);
                }
            }
        };
    }
}
