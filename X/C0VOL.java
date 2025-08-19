package X;

import Y.ACListenerS252S0200000_19;
import android.app.Activity;
import androidx.collection.RenamedArrayMap;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.scene.Scene;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.model.InterceptResult;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.cert_api.CertService;
import com.ss.android.ugc.aweme.cert_api.IAwemeCert;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0VOL, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VOL implements C0VOG {
    public String a = "";
    public int b;

    @Override // X.C0VOG
    public final InterceptResult LIZIZ(String str, String str2, int i, Map map) throws JSONException {
        Map<String, String> mapLIZ = LIZ(str, null, str2, i, map);
        if (!mapLIZ.isEmpty()) {
            InterceptResult interceptResult = new InterceptResult();
            interceptResult.LIZIZ = InterceptResult.ParamsTypeEnum.AUTO;
            interceptResult.LIZ = mapLIZ;
            return interceptResult;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0VOG
    public final Map<String, String> LIZ(String str, Request request, String str2, int i, Map<String, String> map) throws JSONException {
        boolean z;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        boolean z2;
        int iIntValue;
        String str3 = str2;
        this.b = i;
        String strOptString6 = "";
        if (str3 == null) {
            str3 = "";
        }
        JSONObject jSONObject = new JSONObject(str3);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("auth_ticket")) {
            z = true;
        } else {
            z = false;
        }
        if (!z ? jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("identity_ticket")) == null : (strOptString = jSONObjectOptJSONObject.optString("auth_ticket")) == null) {
            strOptString = "";
        }
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has(Scene.SCENE_SERVICE)) {
            strOptString2 = jSONObjectOptJSONObject.optString(Scene.SCENE_SERVICE);
        } else if (i == 2080) {
            strOptString2 = "douyin_security_face_auth_passport_register";
        } else {
            strOptString2 = "douyin_security_face_auth_passport";
        }
        if (jSONObjectOptJSONObject != null) {
            strOptString3 = jSONObjectOptJSONObject.optString("profile_key");
        } else {
            strOptString3 = null;
        }
        if (jSONObjectOptJSONObject != null) {
            strOptString4 = jSONObjectOptJSONObject.optString("sms_code_key");
        } else {
            strOptString4 = null;
        }
        if (jSONObjectOptJSONObject != null) {
            strOptString5 = jSONObjectOptJSONObject.optString("email_code_key");
        } else {
            strOptString5 = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryToIntercept, extra: ");
        sb.append(jSONObject);
        AccountLog.LIZJ("ForceVerifyInterceptor", StringBuilderCache.release(sb));
        RenamedArrayMap renamedArrayMap = new RenamedArrayMap();
        JSONObject jSONObject2 = new JSONObject();
        Activity activityLIZIZ = C800090VKa.LIZIZ();
        if (activityLIZIZ == 0) {
            AccountLog.LIZJ("ForceVerifyInterceptor", "activity is null, return emptyMap");
            C0VOO.LIZ("", i, false, false, "activity is null", -101);
            return renamedArrayMap;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("activity current: ");
        sb2.append(activityLIZIZ);
        AccountLog.LIZJ("ForceVerifyInterceptor", StringBuilderCache.release(sb2));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        DmtDialog.Builder builder = new DmtDialog.Builder(activityLIZIZ);
        builder.setMessage("为更好地保障你的账号安全，请先完成身份校验");
        builder.setPositiveButton("去核对", new ACListenerS252S0200000_19(this, taskCompletionSource, 7));
        builder.setNegativeButton("取消", new ACListenerS252S0200000_19(this, taskCompletionSource, 8));
        builder.setCancelable(false);
        final DmtDialog dmtDialogCreate = builder.create();
        TimonTransmit.android_app_Activity_runOnUiThread(activityLIZIZ, new Runnable() { // from class: X.0VON
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                dmtDialogCreate.showDmtDialog();
                int i2 = this.b;
                C793650Uy0 c793650Uy0 = new C793650Uy0();
                c793650Uy0.LIZ(i2, "source");
                c793650Uy0.LJFF("params_for_special", "uc_login");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("login_certification_window_popup", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.utils.AccountCertificationMobHelper", "com.ss.android.ugc.aweme.account.utils.AccountCertificationMobHelper", "mobCertificationDialogShow", "(I)V", "0");
            }
        });
        Task task = taskCompletionSource.getTask();
        Intrinsics.checkNotNullExpressionValue(task, "getTask(...)");
        task.waitForCompletion();
        String clickType = this.a;
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LIZ(i, "source");
        c793650Uy0.LJFF("click_type", clickType);
        c793650Uy0.LJFF("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_certification_window_click", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.utils.AccountCertificationMobHelper", "com.ss.android.ugc.aweme.account.utils.AccountCertificationMobHelper", "mobCertificationDialogClick", "(ILjava/lang/String;)V", "0");
        if (!((Boolean) task.getResult()).booleanValue()) {
            if (activityLIZIZ instanceof InterfaceC799330VHc) {
                AccountLog.LIZJ("ForceVerifyInterceptor", "context is MiddlewareCallback, notify it that user cancel to verify");
                C0VO5 c0vo5 = new C0VO5();
                c0vo5.LIZ = false;
                ((InterfaceC799330VHc) activityLIZIZ).LLJILJIL(c0vo5);
            }
            TerminalMonitor.monitorStatusRate("monitor_realname_authentication", 2, jSONObject2);
            return renamedArrayMap;
        }
        Intrinsics.checkNotNull(strOptString2);
        final TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("flow")) {
            strOptString6 = jSONObjectOptJSONObject.optString("flow");
        }
        CertService.Companion.get().LJFF(activityLIZIZ, MapsKt__MapsKt.hashMapOf(TuplesKt.to(Scene.SCENE_SERVICE, strOptString2), TuplesKt.to("ticket", strOptString), TuplesKt.to("mode", "0"), TuplesKt.to("flow", strOptString6), TuplesKt.to("cert_app_id", String.valueOf(AppContextManager.INSTANCE.getAppId()))), new IAwemeCert.H5CallbackProxy() { // from class: X.0VOB
            @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.H5CallbackProxy
            public final void onH5Close(JSONObject data) {
                JSONObject jSONObjectOptJSONObject2;
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(data, "data");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onH5Close: ");
                sb3.append(data);
                AccountLog.LIZJ("ForceVerifyInterceptor", StringBuilderCache.release(sb3));
                int iOptInt = data.optInt("error_code", -1);
                JSONObject jSONObjectOptJSONObject3 = data.optJSONObject("ext_data");
                if (jSONObjectOptJSONObject3 != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject3.optJSONObject("state")) != null && (numValueOf = Integer.valueOf(jSONObjectOptJSONObject2.optInt("living_detect_state"))) != null && numValueOf.intValue() == 1) {
                    AccountLog.LIZJ("ForceVerifyInterceptor", "verify success");
                    C0VO5 c0vo52 = new C0VO5();
                    c0vo52.LIZ = true;
                    c0vo52.LIZIZ = Integer.valueOf(iOptInt);
                    taskCompletionSource2.LIZJ(c0vo52);
                    return;
                }
                AccountLog.LIZJ("ForceVerifyInterceptor", "verify failure: liveDetectState != 1");
                C0VO5 c0vo53 = new C0VO5();
                c0vo53.LIZ = false;
                c0vo53.LIZIZ = Integer.valueOf(iOptInt);
                taskCompletionSource2.LIZJ(c0vo53);
            }
        }, new IAwemeCert.IWebEventCallbackProxy() { // from class: X.0VOQ
            @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.IWebEventCallbackProxy
            public void onWebEvent(String str4, JSONObject jSONObject3) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onWebEvent: ");
                sb3.append(str4);
                sb3.append(", data: ");
                sb3.append(jSONObject3);
                sb3.append(", ignore");
                AccountLog.LIZJ("ForceVerifyInterceptor", StringBuilderCache.release(sb3));
            }
        });
        Task task2 = taskCompletionSource2.getTask();
        Intrinsics.checkNotNullExpressionValue(task2, "getTask(...)");
        task2.waitForCompletion();
        Integer num = ((C0VO5) task2.getResult()).LIZIZ;
        if (num != null && num.intValue() == -10000) {
            z2 = false;
        } else {
            z2 = true;
        }
        int i2 = this.b;
        String str4 = this.a;
        boolean z3 = ((C0VO5) task2.getResult()).LIZ;
        Integer num2 = ((C0VO5) task2.getResult()).LIZIZ;
        if (num2 != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = -102;
        }
        task2.getResult().getClass();
        C0VOO.LIZ(str4, i2, z2, z3, "unknown error", iIntValue);
        jSONObject2.put("error_code", ((C0VO5) task2.getResult()).LIZIZ);
        if (((C0VO5) task2.getResult()).LIZ) {
            if (StringUtilsKt.isNonNullOrEmpty(strOptString3)) {
                renamedArrayMap.put("profile_key", strOptString3);
            }
            if (StringUtilsKt.isNonNullOrEmpty(strOptString4)) {
                renamedArrayMap.put("sms_code_key", StringUtils.encryptWithXor(strOptString4));
                renamedArrayMap.put("mix_mode", ProfileManager.VERSION);
            }
            if (StringUtilsKt.isNonNullOrEmpty(strOptString5)) {
                renamedArrayMap.put("email_code_key", StringUtils.encryptWithXor(strOptString5));
                renamedArrayMap.put("mix_mode", ProfileManager.VERSION);
            }
            if (StringUtilsKt.isNonNullOrEmpty(strOptString) && jSONObjectOptJSONObject != null) {
                if (jSONObjectOptJSONObject.has("auth_ticket")) {
                    renamedArrayMap.put("auth_ticket", strOptString);
                } else if (jSONObjectOptJSONObject.has("identity_ticket")) {
                    renamedArrayMap.put("identity_ticket", strOptString);
                }
            }
            if (StringUtilsKt.isNonNullOrEmpty(strOptString2)) {
                renamedArrayMap.put(Scene.SCENE_SERVICE, strOptString2);
            }
            if (renamedArrayMap.isEmpty()) {
                renamedArrayMap.put("device_id", TeaAgent.getServerDeviceId());
            }
            TerminalMonitor.monitorStatusRate("monitor_realname_authentication", 0, jSONObject2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("verify result success[");
            sb3.append(((C0VO5) task2.getResult()).LIZ);
            sb3.append("], newParams[");
            sb3.append(renamedArrayMap);
            sb3.append(']');
            AccountLog.LIZJ("ForceVerifyInterceptor", StringBuilderCache.release(sb3));
            return renamedArrayMap;
        }
        TerminalMonitor.monitorStatusRate("monitor_realname_authentication", 1, jSONObject2);
        AccountLog.LIZJ("ForceVerifyInterceptor", "verify result !success");
        return renamedArrayMap;
    }
}
