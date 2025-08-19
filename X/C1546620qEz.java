package X;

import android.app.Activity;
import android.content.Context;
import android.webkit.WebView;
import com.android.ttcjpaysdk.ttcjpayapi.ICJPayJSBMethod;
import com.bytedance.caijing.sdk.infra.base.api.container.CJHostJSBMethodsService;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.ss.android.ugc.aweme.crossplatform.monitor.MonitorSessionManager;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.services.CrossPlatformLegacyServiceImpl;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qEz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1546620qEz implements CJHostJSBMethodsService {
    @Override // com.bytedance.caijing.sdk.infra.base.api.container.CJHostJSBMethodsService
    public final HashMap<String, ICJPayJSBMethod> getJSBMethods(final Context context, final WebView webView, final String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        HashMap<String, ICJPayJSBMethod> map = new HashMap<>();
        IESJsBridge iESJsBridgeCreate = IESJsBridge.create(webView);
        iESJsBridgeCreate.setJsBridge("javascript:Native2JSBridge");
        iESJsBridgeCreate.setHandleMessageMethod("_handleMessageFromApp");
        for (final Map.Entry<String, Object> entry : PoiServiceImpl.LLJJJJLIIL().LLILL(iESJsBridgeCreate).entrySet()) {
            map.put(entry.getKey(), new ICJPayJSBMethod() { // from class: X.0qEu
                @Override // com.android.ttcjpaysdk.ttcjpayapi.ICJPayJSBMethod
                public final void invoke(String callbackId, JSONObject jsonParams) throws JSONException {
                    Intrinsics.checkNotNullParameter(callbackId, "callbackId");
                    Intrinsics.checkNotNullParameter(jsonParams, "jsonParams");
                    JsMsg jsMsg = new JsMsg();
                    jsMsg.callback_id = callbackId;
                    jsMsg.params = jsonParams;
                    if (entry.getValue() instanceof BaseCommonJavaMethod) {
                        Object value = entry.getValue();
                        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod");
                        BaseCommonJavaMethod baseCommonJavaMethod = (BaseCommonJavaMethod) value;
                        baseCommonJavaMethod.attach(new WeakReference<>(context));
                        baseCommonJavaMethod.call(jsMsg, new JSONObject());
                    }
                }
            });
        }
        IOpenplatformService iOpenplatformServiceLJJIII = OpenPlatformServiceImpl.LJJIII();
        Intrinsics.checkNotNull(iESJsBridgeCreate);
        Map<String, BaseCommonJavaMethod> mapLJIJJ = iOpenplatformServiceLJJIII.LJIJJ(iESJsBridgeCreate);
        Intrinsics.checkNotNull(mapLJIJJ, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod>");
        for (final Map.Entry<String, BaseCommonJavaMethod> entry2 : mapLJIJJ.entrySet()) {
            map.put(entry2.getKey(), new ICJPayJSBMethod() { // from class: X.0qEs
                @Override // com.android.ttcjpaysdk.ttcjpayapi.ICJPayJSBMethod
                public final void invoke(String callbackId, JSONObject jsonParams) throws JSONException {
                    boolean zLIZLLL;
                    Intrinsics.checkNotNullParameter(callbackId, "callbackId");
                    Intrinsics.checkNotNullParameter(jsonParams, "jsonParams");
                    JsMsg jsMsg = new JsMsg();
                    jsMsg.callback_id = callbackId;
                    jsMsg.params = jsonParams;
                    BaseCommonJavaMethod value = entry2.getValue();
                    C1546420qEf c1546420qEf = new C1546420qEf();
                    WebView webView2 = webView;
                    String str = url;
                    Lazy<MonitorSessionManager> lazy = MonitorSessionManager.LJII;
                    MonitorSessionManager monitorSessionManagerLIZ = C1512960pMh.LIZ();
                    if (webView2.getParent() == null) {
                        zLIZLLL = false;
                    } else {
                        zLIZLLL = monitorSessionManagerLIZ.LIZLLL(str);
                    }
                    final C1555040qSZ c1555040qSZLIZ = monitorSessionManagerLIZ.LIZ(zLIZLLL);
                    c1546420qEf.LIZIZ(C1555040qSZ.class, new InterfaceC1546430qEg<C1555040qSZ>() { // from class: X.0qEl
                        @Override // X.InterfaceC1546430qEg
                        public final void release() {
                        }

                        @Override // X.InterfaceC1546430qEg
                        public final C1555040qSZ provideInstance() {
                            return c1555040qSZLIZ;
                        }
                    });
                    value.attach(c1546420qEf);
                    value.attach(new WeakReference<>(context));
                    value.call(jsMsg, new JSONObject());
                }
            });
        }
        HashMap<String, BaseCommonJavaMethod> cJPayHostJsbMethod = CrossPlatformLegacyServiceImpl.createICrossPlatformLegacyServicebyMonsterPlugin(false).getCJPayHostJsbMethod((Activity) context, webView, iESJsBridgeCreate);
        if (cJPayHostJsbMethod != null) {
            for (final Map.Entry<String, BaseCommonJavaMethod> entry3 : cJPayHostJsbMethod.entrySet()) {
                map.put(entry3.getKey(), new ICJPayJSBMethod() { // from class: X.0qEv
                    @Override // com.android.ttcjpaysdk.ttcjpayapi.ICJPayJSBMethod
                    public final void invoke(String callbackId, JSONObject jsonParams) throws JSONException {
                        Intrinsics.checkNotNullParameter(callbackId, "callbackId");
                        Intrinsics.checkNotNullParameter(jsonParams, "jsonParams");
                        JsMsg jsMsg = new JsMsg();
                        jsMsg.callback_id = callbackId;
                        jsMsg.params = jsonParams;
                        if (entry3.getValue() != null) {
                            BaseCommonJavaMethod value = entry3.getValue();
                            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod");
                            BaseCommonJavaMethod baseCommonJavaMethod = value;
                            baseCommonJavaMethod.attach(new WeakReference<>(context));
                            baseCommonJavaMethod.call(jsMsg, new JSONObject());
                        }
                    }
                });
            }
        }
        return map;
    }
}
