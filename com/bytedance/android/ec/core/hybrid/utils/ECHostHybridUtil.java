package com.bytedance.android.ec.core.hybrid.utils;

import X.C0D7T;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.ec.base.log.ECBaseExceptionMonitor;
import com.bytedance.android.ec.core.hybrid.ECBridgeProvider;
import com.bytedance.android.ec.model.hybrid.IECBridgeMethod;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class ECHostHybridUtil {
    public static final ECHostHybridUtil INSTANCE = new ECHostHybridUtil();

    @JvmStatic
    public static final Map<String, IJavaMethod> provideHostMethods(Context context, Object obj) {
        if (context == null || !(obj instanceof IESJsBridge)) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ECBridgeProvider.LIZIZ.getClass();
        Iterator it = ((ArrayList) C0D7T.LIZ().createHostBridges()).iterator();
        while (it.hasNext()) {
            IECBridgeMethod iECBridgeMethod = (IECBridgeMethod) it.next();
            linkedHashMap.put(iECBridgeMethod.getName(), hostBridgeMethodAdapter(context, iECBridgeMethod, (IESJsBridge) obj));
        }
        return linkedHashMap;
    }

    @JvmStatic
    public static final IJavaMethod hostBridgeMethodAdapter(final Context context, final IECBridgeMethod bridgeMethod, final IESJsBridge iesJsBridge) {
        Intrinsics.checkNotNullParameter(bridgeMethod, "bridgeMethod");
        Intrinsics.checkNotNullParameter(iesJsBridge, "iesJsBridge");
        return new IJavaMethod() { // from class: X.0qHW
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
                    IECBridgeMethod.DefaultImpls.handle$default(iECBridgeMethod, context2, jSONObject2, new IECBridgeMethod.ICallback() { // from class: X.0Kw7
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
                                CatcherTrace.reportThrowable(e, "c.b.a.e.co.hy.ut.ECHostHybridUtil$hostBridgeMethodAdapter$1$1", "oer", "org/json/JSONException", ProfileManager.VERSION);
                                ECBaseExceptionMonitor.INSTANCE.ensureNotReachHere(e);
                            }
                            if (!TextUtils.isEmpty(iFrameUrl)) {
                                iESJsBridge.invokeJsCallbackToIFrame(iFrameUrl, callback_id, jSONObject3);
                            } else {
                                iESJsBridge.invokeJsCallback(callback_id, jSONObject3);
                            }
                        }
                    }, new IECBridgeMethod.IEventSender() { // from class: X.0qHd
                        @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod.IEventSender
                        public final void sendEvent(String name, JSONObject params) throws JSONException {
                            Intrinsics.checkNotNullParameter(name, "name");
                            Intrinsics.checkNotNullParameter(params, "params");
                            iESJsBridge.sendJsEvent(name, params);
                        }
                    }, null, 16, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.co.hy.ut.ECHostHybridUtil$hostBridgeMethodAdapter$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    ECBaseExceptionMonitor.INSTANCE.ensureNotReachHere(e);
                }
            }
        };
    }
}
