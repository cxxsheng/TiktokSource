package X;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.IBulletAbility;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.ui.common.bridge.ContainerBridgeMethod;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pC0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1506330pC0 extends ContainerBridgeMethod implements StatefulMethod, ByteXGenericLifecycleObserver {
    public void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final IESJsBridge getJsBridge() {
        return (IESJsBridge) getContextProviderFactory().provideInstance(IESJsBridge.class);
    }

    public final IBulletContainer getKitContainerApi() {
        return (IBulletContainer) getContextProviderFactory().provideInstance(IBulletContainer.class);
    }

    public final IMonitorReportService getMonitorService() {
        return (IMonitorReportService) getContextProviderFactory().provideInstance(IMonitorReportService.class);
    }

    public final KitType getHybridType() {
        IKitViewService kitView;
        KitType kitType;
        IBulletContainer kitContainerApi = getKitContainerApi();
        if (kitContainerApi == null || (kitView = kitContainerApi.getKitView()) == null || (kitType = kitView.getKitType()) == null) {
            return KitType.WEB;
        }
        return kitType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1506330pC0(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    public final Activity getActivityById(String str) {
        BulletContext bulletContext;
        IBulletAbility iBulletAbility;
        IBulletContainer iBulletContainer;
        BulletContext bulletContext2;
        Context context = null;
        if (str == null) {
            return null;
        }
        IBulletContainer iBulletContainer2 = (IBulletContainer) getContextProviderFactory().provideInstance(IBulletContainer.class);
        if (iBulletContainer2 != null && (bulletContext = iBulletContainer2.getBulletContext()) != null && (iBulletAbility = bulletContext.getIBulletAbility()) != null && (iBulletContainer = iBulletAbility.getIBulletContainer(str)) != null && (bulletContext2 = iBulletContainer.getBulletContext()) != null) {
            context = bulletContext2.getContext();
        }
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        return (Activity) context;
    }

    public final JsMsg getWebJsMsg(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        JsMsg jsMsg = new JsMsg();
        jsMsg.params = params;
        JSONObject jSONObjectOptJSONObject = params.optJSONObject("jsMsg");
        if (jSONObjectOptJSONObject != null) {
            jsMsg.type = jSONObjectOptJSONObject.optString("type");
            jsMsg.func = jSONObjectOptJSONObject.optString("func");
            jsMsg.callback_id = jSONObjectOptJSONObject.optString("callback_id");
            jsMsg.version = jSONObjectOptJSONObject.optInt("version");
            jsMsg.needCallback = jSONObjectOptJSONObject.optBoolean("needCallback");
            jsMsg.permissionGroup = jSONObjectOptJSONObject.optString("permissionGroup");
        }
        return jsMsg;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
    public void handle(JSONObject params, final IBridgeMethod.ICallback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        handle(params, new AbstractC537710KwA() { // from class: X.0hfh
            @Override // X.InterfaceC537170KvI
            public final void onRawSuccess(JSONObject jSONObject) {
                if (jSONObject != null) {
                    try {
                        callback.onComplete(jSONObject);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.BaseBridgeMethod$handle$1", "onRawSuccess", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }

            @Override // X.InterfaceC537170KvI
            public final void onSuccess(Object obj) throws JSONException {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", 1);
                    jSONObject.put("data", obj);
                    callback.onComplete(jSONObject);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.BaseBridgeMethod$handle$1", "osu", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }

            @Override // X.InterfaceC537170KvI
            public final void onFailed(int i, String str) {
                IBridgeMethod.ICallback iCallback = callback;
                if (str == null) {
                    str = "";
                }
                iCallback.onError(i, str);
            }

            @Override // X.AbstractC537710KwA, X.InterfaceC537170KvI
            public final void onFailed(int i, String str, Object obj) {
                if (obj != null && (obj instanceof JSONObject)) {
                    IBridgeMethod.ICallback iCallback = callback;
                    if (str == null) {
                        str = "";
                    }
                    iCallback.onError(i, str, (JSONObject) obj);
                    return;
                }
                IBridgeMethod.ICallback iCallback2 = callback;
                if (str == null) {
                    str = "";
                }
                iCallback2.onError(i, str);
            }

            @Override // X.InterfaceC537170KvI
            public final void onSuccess(Object obj, int i, String str) throws JSONException {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", i);
                    jSONObject.put("msg", str);
                    jSONObject.put("data", obj);
                    callback.onComplete(jSONObject);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.BaseBridgeMethod$handle$1", "osu", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
    }

    public final void sendEvent(final String name, final JSONObject params) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        IBulletContainer kitContainerApi = getKitContainerApi();
        if (kitContainerApi != null) {
            kitContainerApi.onEvent(new IEvent(name, params) { // from class: X.0pC1
                public final String LIZ;
                public final JSONObject LIZIZ;

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return this.LIZ;
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() {
                    return this.LIZIZ;
                }

                {
                    this.LIZ = name;
                    this.LIZIZ = params;
                }
            });
        }
    }
}
