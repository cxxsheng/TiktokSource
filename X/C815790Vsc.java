package X;

import O.O;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Vsc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C815790Vsc extends AbstractC1506330pC0 {
    public JSONObject a;

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "openAweme";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final IBridgeMethod.Access getAccess() {
        return IBridgeMethod.Access.PROTECT;
    }

    public C815790Vsc(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
    }

    public static Activity LIZIZ(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        return LIZIZ(((ContextWrapper) context).getBaseContext());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.com.ope8", "senetjsbr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        sendEvent("H5_nativeEvent", jSONObject2);
        EventBusWrapper.unregister(this);
        this.a = null;
    }

    public final void LIZLLL(JSONObject jSONObject) {
        Activity activityLIZIZ;
        try {
            Context context = getContext();
            if ((!(context instanceof Activity) || (activityLIZIZ = (Activity) context) == null) && (activityLIZIZ = LIZIZ(context)) == null) {
                return;
            }
            if (!((IExternalService) ServiceManagerExt.getOrDowngrade(IExternalService.class)).bridgeService().checkActivityIsActive(activityLIZIZ)) {
                try {
                    if (!((AbsActivity) activityLIZIZ).isActive()) {
                        return;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.com.ope8", "chacisact2", "java/lang/Exception", ProfileManager.VERSION);
                    return;
                }
            }
            String strOptString = jSONObject.optString("type");
            if (StringUtils.isEmpty(strOptString) || strOptString.indexOf(58) >= 0) {
                return;
            }
            new StringBuilder();
            C1440650nU4 c1440650nU4 = new C1440650nU4(O.C(C811950VmQ.LIZ().getSSLocalScheme(), "://", strOptString));
            LIZJ(jSONObject.optJSONObject("args"), c1440650nU4);
            C811950VmQ.LIZ().startAdsAppActivity(activityLIZIZ, c1440650nU4.LJ());
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bul.br.com.ope8", "op", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LIZJ(JSONObject jSONObject, C1440650nU4 c1440650nU4) throws JSONException {
        if (jSONObject != null && jSONObject.length() > 0) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                if (obj instanceof Integer) {
                    c1440650nU4.LIZIZ(next, ((Integer) obj).intValue());
                } else if (obj instanceof Long) {
                    c1440650nU4.LIZJ(next, ((Long) obj).longValue());
                } else if (obj instanceof Double) {
                    c1440650nU4.LIZ(next, ((Double) obj).doubleValue());
                } else if (obj instanceof String) {
                    c1440650nU4.LIZLLL(next, (String) obj);
                } else if (obj instanceof Boolean) {
                    c1440650nU4.LIZLLL(next, obj.toString());
                } else if (obj instanceof JSONObject) {
                    LIZJ((JSONObject) obj, c1440650nU4);
                }
            }
        }
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject jSONObject, InterfaceC537170KvI interfaceC537170KvI) throws JSONException {
        JSONObject jSONObject2;
        String string = JSONObjectProtectorUtils.getString(jSONObject, "type");
        this.a = new JSONObject();
        if (!jSONObject.has("args") || (jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "args")) == null) {
            jSONObject2 = new JSONObject();
            jSONObject.put("args", jSONObject2);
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
                Worker.postWorker(new RunnableC815840Vsh(this, jSONObject2, jSONObject, interfaceC537170KvI));
                return;
            }
            if ("login".equals(string)) {
                String strOptString = jSONObject2.optString("enter_from");
                if (!AccountProxyService.userService().isLogin() && getContext() != null) {
                    Activity activityLIZIZ = LIZIZ(getContext());
                    EventBusWrapper.register(this);
                    try {
                        AccountProxyService.showLogin(activityLIZIZ, strOptString, "");
                        return;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.br.com.ope8", "hlog", "java/lang/Throwable", ProfileManager.VERSION);
                        EventBusWrapper.unregister(this);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        return;
                    }
                }
                return;
            }
            if ("webview".equals(string)) {
                try {
                    String string2 = JSONObjectProtectorUtils.getString(JSONObjectProtectorUtils.getJSONObject(jSONObject, "args"), "url");
                    if (TextUtils.equals(ProfileManager.VERSION, Uri.parse(string2).getQueryParameter("live_half_charge_dialog"))) {
                        JSONObject jSONObject3 = this.a;
                        EventBusWrapper.post(new C296420Bcr(string2));
                        if (interfaceC537170KvI != null) {
                            interfaceC537170KvI.onRawSuccess(jSONObject3);
                            return;
                        }
                        return;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.com.ope8", "h", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        EventBusWrapper.register(this);
        jSONObject2.put("group", "0");
        LIZLLL(jSONObject);
        this.a.put("code", 1);
    }
}
