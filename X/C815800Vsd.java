package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.ref.WeakReference;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Vsd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C815800Vsd extends C815770Vsa {
    public final IESJsBridge a;
    public String b;

    @Override // X.C815770Vsa
    public final boolean checkActivityIsActive(Activity activity) {
        if (((IExternalService) ServiceManagerExt.LIZIZ(IExternalService.class)).bridgeService().checkActivityIsActive(activity)) {
            return true;
        }
        return super.checkActivityIsActive(activity);
    }

    @Subscribe
    public void onEvent(C815850Vsi c815850Vsi) throws JSONException {
        String str = c815850Vsi.LIZ;
        JSONObject jSONObject = c815850Vsi.LIZIZ;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("type", str);
            jSONObject2.put("args", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.awe34", "senetjsbr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        IESJsBridge iESJsBridge = this.a;
        if (iESJsBridge != null) {
            iESJsBridge.sendJsEvent("H5_nativeEvent", jSONObject2);
        }
        EventBusWrapper.unregister(this);
    }

    public C815800Vsd(WeakReference<Context> weakReference, IESJsBridge iESJsBridge) {
        super(weakReference);
        this.a = iESJsBridge;
    }

    @Override // X.C815770Vsa, com.bytedance.ies.web.jsbridge.IJavaMethod
    public final void call(JsMsg jsMsg, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2;
        WeakReference<Context> weakReference;
        String string = JSONObjectProtectorUtils.getString(jsMsg.params, "type");
        jsMsg.func = "open";
        jsMsg.params.put("type", string);
        this.b = jsMsg.callback_id;
        if (!jsMsg.params.has("args") || (jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jsMsg.params, "args")) == null) {
            jSONObject2 = new JSONObject();
            jsMsg.params.put("args", jSONObject2);
        }
        if ("item".equals(string)) {
            jSONObject2.put("id", jSONObject2.get("item_id"));
        } else if ("profile".equals(string)) {
            jSONObject2.put("id", jSONObject2.get("user_id"));
        } else if ("challenge".equals(string)) {
            jSONObject2.put("id", jSONObject2.get("challenge_id"));
        } else if ("music".equals(string)) {
            jSONObject2.put("id", jSONObject2.get("music_id"));
        } else if ("collection".equals(string)) {
            jSONObject2.put("id", jSONObject2.get("collection_id"));
        } else {
            if ("live".equals(string)) {
                jsMsg.needCallback = false;
                Worker.postWorker(new RunnableC815820Vsf(this, jSONObject2, jsMsg, jSONObject));
                return;
            }
            if ("login".equals(string)) {
                String strOptString = jSONObject2.optString("enter_from");
                if (!AccountProxyService.userService().isLogin() && (weakReference = this.mContextRef) != null) {
                    Activity activityContextToActivity = C815770Vsa.contextToActivity(weakReference.get());
                    EventBusWrapper.register(this);
                    try {
                        AccountProxyService.showLogin(activityContextToActivity, strOptString, "");
                        return;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.web.j.awe34", "hlog", "java/lang/Throwable", ProfileManager.VERSION);
                        EventBusWrapper.unregister(this);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        return;
                    }
                }
                return;
            }
            if ("webview".equals(string)) {
                try {
                    String string2 = JSONObjectProtectorUtils.getString(JSONObjectProtectorUtils.getJSONObject(jsMsg.params, "args"), "url");
                    if (TextUtils.equals(ProfileManager.VERSION, Uri.parse(string2).getQueryParameter("live_half_charge_dialog"))) {
                        EventBusWrapper.post(new C296420Bcr(string2));
                        IESJsBridge iESJsBridge = this.a;
                        if (iESJsBridge != null) {
                            iESJsBridge.invokeJsCallback(this.b, jSONObject);
                            return;
                        }
                        return;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.awe34", "cal", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        EventBusWrapper.register(this);
        jSONObject2.put("group", "0");
        open(jsMsg.params);
        jSONObject.put("code", 1);
    }
}
