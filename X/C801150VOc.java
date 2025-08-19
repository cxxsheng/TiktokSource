package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.ss.android.cert.manager.CertManager;
import com.ss.android.cert.manager.callback.CertResultCallback;
import com.ss.android.cert.manager.model.CertResult;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0VOc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C801150VOc implements InterfaceC801190VOg {
    @Override // X.InterfaceC801190VOg
    public final String getName() {
        return "real_name_check";
    }

    public static void LIZJ(int i, JSONObject jSONObject, final InterfaceC801160VOd interfaceC801160VOd) throws UnsupportedEncodingException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject == null) {
            interfaceC801160VOd.onError(-1, "data is null");
            return;
        }
        String ticket = jSONObjectOptJSONObject.optString("auth_ticket");
        if (TextUtils.isEmpty(ticket)) {
            ticket = jSONObjectOptJSONObject.optString("identity_ticket");
        }
        String profileKey = jSONObjectOptJSONObject.optString("profile_key");
        String strOptString = jSONObjectOptJSONObject.optString("sms_code_key");
        String strOptString2 = jSONObjectOptJSONObject.optString("email_code_key");
        String strOptString3 = jSONObjectOptJSONObject.optString("flow");
        String scene = jSONObjectOptJSONObject.optString(Scene.SCENE_SERVICE);
        if (TextUtils.isEmpty(scene)) {
            if (i == 2080) {
                scene = "douyin_security_face_auth_passport_register";
            } else {
                scene = "douyin_security_face_auth_passport";
            }
        }
        final HashMap map = new HashMap();
        Intrinsics.checkExpressionValueIsNotNull(ticket, "ticket");
        map.put("identity_ticket", ticket);
        map.put("auth_ticket", ticket);
        Intrinsics.checkExpressionValueIsNotNull(scene, "scene");
        map.put(Scene.SCENE_SERVICE, scene);
        if (!TextUtils.isEmpty(profileKey)) {
            Intrinsics.checkExpressionValueIsNotNull(profileKey, "profileKey");
            map.put("profile_key", profileKey);
        }
        if (!TextUtils.isEmpty(strOptString)) {
            String strEncryptWithXor = StringUtils.encryptWithXor(strOptString);
            Intrinsics.checkExpressionValueIsNotNull(strEncryptWithXor, "StringUtils.encryptWithXor(smsCodeKey)");
            map.put("sms_code_key", strEncryptWithXor);
            map.put("mix_mode", ProfileManager.VERSION);
        }
        if (!TextUtils.isEmpty(strOptString2)) {
            String strEncryptWithXor2 = StringUtils.encryptWithXor(strOptString2);
            Intrinsics.checkExpressionValueIsNotNull(strEncryptWithXor2, "StringUtils.encryptWithXor(emailCodeKey)");
            map.put("email_code_key", strEncryptWithXor2);
            map.put("mix_mode", ProfileManager.VERSION);
        }
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("use_new_api", String.valueOf(true)), TuplesKt.to("mode", "0"), TuplesKt.to(Scene.SCENE_SERVICE, scene), TuplesKt.to("ticket", ticket));
        if (!TextUtils.isEmpty(strOptString3)) {
            mapHashMapOf.put("flow", strOptString3);
        }
        CertManager.getInstance().startCertFlow(C804190VZu.LIZ(), mapHashMapOf, new CertResultCallback() { // from class: X.0VOe
            @Override // com.ss.android.cert.manager.callback.CertResultCallback
            public final void onCertResult(CertResult result) {
                JSONObject jSONObjectOptJSONObject2;
                JSONObject jSONObjectOptJSONObject3;
                Intrinsics.checkExpressionValueIsNotNull(result, "result");
                int code = result.getCode();
                String message = result.getMessage();
                if (message == null) {
                    message = "";
                }
                JSONObject extra = result.getExtra();
                if (extra != null && (jSONObjectOptJSONObject2 = extra.optJSONObject("ext_data")) != null && (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("state")) != null && jSONObjectOptJSONObject3.optInt("living_detect_state") == 1) {
                    interfaceC801160VOd.LIZ(map);
                } else {
                    interfaceC801160VOd.onError(code, message);
                }
            }
        });
    }

    @Override // X.InterfaceC801190VOg
    public final boolean LIZ(int i, Map map, BaseApiResponse baseApiResponse, C801280VOp c801280VOp) {
        JSONObject jSONObject;
        if ((i != 2079 && i != 2080 && i != 2124) || (jSONObject = baseApiResponse.result) == null || jSONObject.optJSONObject("data") == null) {
            return false;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CertErrorHandler_handle");
        transmitHandler.post(new RunnableC801380VOz(this, i, c801280VOp, baseApiResponse));
        return true;
    }
}
