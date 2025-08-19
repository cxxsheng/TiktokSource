package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: X.0VEn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C798660VEn extends C0VRO<C0V19<C0VFW>> {
    public final C0VFW LJIILJJIL;

    @Override // X.C0VRO
    public void onSendEvent(C0V19<C0VFW> c0v19) {
        C0VRW.onEvent("passport_mobile_sendcode", "mobile", this.LIZIZ.LIZ("type"), c0v19, this.LJ);
    }

    public static C801200VOh LJIILL(C0VFW c0vfw) {
        C801200VOh c801200VOh = new C801200VOh();
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(c0vfw.LJFF)) {
            map.put("mobile", StringUtils.encryptWithXor(c0vfw.LJFF));
        }
        if (!TextUtils.isEmpty(c0vfw.LJIIJ)) {
            map.put("old_mobile", StringUtils.encryptWithXor(c0vfw.LJIIJ));
        }
        if (!TextUtils.isEmpty(c0vfw.LJI)) {
            map.put("captcha", c0vfw.LJI);
        }
        map.put("type", StringUtils.encryptWithXor(String.valueOf(c0vfw.LJIIIIZZ)));
        map.put("unbind_exist", StringUtils.encryptWithXor(String.valueOf(c0vfw.LJIIIZ)));
        map.put("mix_mode", ProfileManager.VERSION);
        int i = c0vfw.LJIIZILJ;
        if (i == 1) {
            map.put("check_register", ProfileManager.VERSION);
        } else if (i == 0) {
            map.put("check_register", "0");
        }
        if (!TextUtils.isEmpty(c0vfw.LJIIL)) {
            map.put("ticket", c0vfw.LJIIL);
        }
        map.put("auto_read", String.valueOf(c0vfw.LJIILIIL));
        if (!TextUtils.isEmpty(c0vfw.LJIILJJIL)) {
            map.put("shark_ticket", c0vfw.LJIILJJIL);
        }
        if (!TextUtils.isEmpty(null)) {
            map.put("auth_token", null);
        }
        if (!TextUtils.isEmpty(c0vfw.LJIILL)) {
            map.put("unusable_mobile_ticket", c0vfw.LJIILL);
        }
        c801200VOh.LJI(map, c0vfw.LJIILLIIL);
        return c801200VOh;
    }

    @Override // X.C0VRO
    public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
        C0V2N.LIZJ(this.LJIILJJIL, jSONObject);
        this.LJIILJJIL.LIZLLL = jSONObject2;
    }

    @Override // X.C0VRO
    public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
        this.LJIILJJIL.LJIIJJI = jSONObject2.optInt("retry_time", 30);
        this.LJIILJJIL.LIZLLL = jSONObject;
    }

    @Override // X.C0VRO
    public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
        if (z) {
            C0VFW c0vfw = this.LJIILJJIL;
            c0vfw.LIZ = 0;
            c0vfw.LIZIZ = "";
        }
        return new C0V19(z, 1002, this.LJIILJJIL);
    }

    public static C798660VEn LJIILJJIL(Context context, String str, AbstractC794140Uyn abstractC794140Uyn) {
        C0VFW c0vfw = new C0VFW("", str, 22);
        C801200VOh c801200VOhLJIILL = LJIILL(c0vfw);
        c801200VOhLJIILL.LIZ = C0VT7.LIZ("/passport/mobile/send_code/v1/");
        return new C798660VEn(context, c801200VOhLJIILL.LJII(), c0vfw, abstractC794140Uyn);
    }

    public C798660VEn(Context context, C801210VOi c801210VOi, C0VFW c0vfw, AbstractC794140Uyn abstractC794140Uyn) {
        super(context, c801210VOi, abstractC794140Uyn);
        this.LJIILJJIL = c0vfw;
    }
}
