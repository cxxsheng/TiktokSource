package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostVerify;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.eventbus.LiveRealStartEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0mhI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1410410mhI extends BaseStatefulMethod<JSONObject, JSONObject> {
    public final String a;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    public C1410410mhI(String str) {
        this.a = str;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject jSONObject, CallContext callContext) throws JSONException {
        LJIIIIZZ(callContext.getContext(), this.a, jSONObject, new InterfaceC1410430mhK() { // from class: X.0mhH
            @Override // X.InterfaceC1410430mhK
            public final void LIZ(JSONObject jSONObject2, boolean z) {
                if (z) {
                    this.LIZ.finishWithResult(jSONObject2);
                } else {
                    this.LIZ.finishWithFailure();
                }
            }
        });
    }

    public static void LJIIIIZZ(Context context, String str, JSONObject jSONObject, InterfaceC1410430mhK interfaceC1410430mhK) throws JSONException {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("method", str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.j.met1.awe39", "safpu", "java/lang/Exception", ProfileManager.VERSION);
        }
        if ("recharge".equals(jSONObject.optString("enter_from"))) {
            if (jSONObject.has("is_minor")) {
                Activity activityLIZ = C1295704vQ.LIZ(context);
                if (ProfileManager.VERSION.equals(jSONObject.optString("is_minor"))) {
                    Intent intent = new Intent();
                    intent.putExtra("key_verify_result", 2);
                    if (activityLIZ != null) {
                        activityLIZ.setResult(0, intent);
                    }
                } else if ("0".equals(jSONObject.optString("is_minor"))) {
                    Intent intent2 = new Intent();
                    intent2.putExtra("key_verify_result", 3);
                    if (activityLIZ != null) {
                        activityLIZ.setResult(-1, intent2);
                    }
                }
            }
            interfaceC1410430mhK.LIZ(null, true);
            return;
        }
        if (TextUtils.equals(str, "syncCertificationStatus") && jSONObject.optInt("type") == 2) {
            RxBus rxBusLIZJ = RxBus.LIZJ();
            final int iOptInt = jSONObject.optInt("result", -1);
            rxBusLIZJ.LIZ(new Object(iOptInt) { // from class: X.0mhL
            });
            interfaceC1410430mhK.LIZ(null, true);
            return;
        }
        if ("syncCertificationStatus".equals(str)) {
            try {
                int iOptInt2 = jSONObject.optInt("type");
                int iOptInt3 = jSONObject.optInt("result");
                jSONObject.optInt("is_enter_live");
                String strOptString = jSONObject.optString("enter_from");
                if ("live_permission_apply".equals(strOptString)) {
                    return;
                }
                LiveRealStartEvent liveRealStartEvent = new LiveRealStartEvent(iOptInt2, iOptInt3, strOptString);
                RxBus.LIZJ().LIZ(liveRealStartEvent);
                if (new SSettingKey<Boolean>() { // from class: X.0OoV
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                }.getValue().booleanValue()) {
                    ((IHostVerify) ServiceManager.getService(IHostVerify.class)).syncVerifyResult(liveRealStartEvent);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("syncCertificationStatus, type = ");
                sb.append(iOptInt2);
                sb.append(", verifyResult = ");
                sb.append(iOptInt3);
                sb.append(", enterFrom = ");
                sb.append(strOptString);
                ALogger.i("[LiveVerifyFullTracer]", StringBuilderCache.release(sb));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.j.met1.awe39", "h", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("syncCertificationStatus", e2);
            }
        }
        ((IHostAction) ServiceManager.getService(IHostAction.class)).handleSchemaWithCallback(context, "//verify/handlejsmethods", jSONObject, new C1410420mhJ(interfaceC1410430mhK));
    }
}
