package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VEo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C798670VEo extends C0VRO {
    public C0V2H LJIILJJIL;

    @Override // X.C0VRO
    public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
    }

    @Override // X.C0VRO
    public void onSendEvent(BaseApiResponse baseApiResponse) {
        C0VRW.onEvent("passport_mobile_check_qrconnect", null, null, baseApiResponse, this.LJ);
    }

    @Override // X.C0VRO
    public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
        C0V2H c0v2h = this.LJIILJJIL;
        if (c0v2h == null) {
            c0v2h = new C0V2H(z, 10019);
        } else {
            c0v2h.success = z;
        }
        if (!z) {
            c0v2h.error = c801250VOm.LIZIZ;
            c0v2h.errorMsg = c801250VOm.LIZJ;
        }
        return c0v2h;
    }

    @Override // X.C0VRO
    public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        this.LJIILJJIL = new C0V2H(true, 10019);
        jSONObject2.optString("qrcode");
        this.LJIILJJIL.LJ = jSONObject2.optString("status");
        C0V2H c0v2h = this.LJIILJJIL;
        jSONObject2.optString("app_name");
        c0v2h.getClass();
        C0V2H c0v2h2 = this.LJIILJJIL;
        jSONObject2.optString("web_name");
        c0v2h2.getClass();
        C0V2H c0v2h3 = this.LJIILJJIL;
        jSONObject2.optString("qrcode_index_url");
        c0v2h3.getClass();
        C0V2H c0v2h4 = this.LJIILJJIL;
        jSONObject2.optString("token");
        c0v2h4.getClass();
        C0V2H c0v2h5 = this.LJIILJJIL;
        jSONObject2.optString("redirect_url");
        c0v2h5.getClass();
        C0V2H c0v2h6 = this.LJIILJJIL;
        jSONObject2.optString(MiPushMessage.KEY_EXTRA);
        c0v2h6.getClass();
        C0V2H c0v2h7 = this.LJIILJJIL;
        jSONObject2.optInt("scan_app_id");
        c0v2h7.getClass();
        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("user_data");
        if (jSONObjectOptJSONObject != null) {
            jSONObject.put("data", jSONObjectOptJSONObject);
            this.LJIILJJIL.LIZ = C0V2T.LIZJ(jSONObject, jSONObjectOptJSONObject);
        }
    }

    public C798670VEo(Context context, C801210VOi c801210VOi, C793930UyS c793930UyS) {
        super(context, c801210VOi, c793930UyS);
    }

    public static C798670VEo LJIILJJIL(Context context, String str, Map map, C793930UyS c793930UyS) {
        C801200VOh c801200VOh = new C801200VOh();
        HashMap map2 = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map2.put("token", str);
        }
        if (!TextUtils.isEmpty("aweme.snssdk.com")) {
            map2.put("service", "aweme.snssdk.com");
        }
        if (!TextUtils.isEmpty(null)) {
            map2.put(MiPushMessage.KEY_EXTRA, null);
        }
        map2.put(Scene.SCENE_SERVICE, String.valueOf(0));
        c801200VOh.LJI(map2, map);
        c801200VOh.LIZ = C0VT7.LIZ("/passport/mobile/check_qrconnect/");
        return new C798670VEo(context, c801200VOh.LIZLLL(), c793930UyS);
    }
}
