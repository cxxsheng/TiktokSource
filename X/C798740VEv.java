package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.ss.android.account.TTAccountInit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VEv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C798740VEv implements C0V0I {
    public static volatile C798740VEv LIZIZ;
    public final Context LIZ = TTAccountInit.getConfig().getApplicationContext();

    public static C0V0I LIZ() {
        if (LIZIZ == null) {
            synchronized (C798740VEv.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C798740VEv();
                }
            }
        }
        return LIZIZ;
    }

    @Override // X.C0V0I
    public final void LJIILIIL(C0V1K c0v1k) {
        Context context = this.LIZ;
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = C0VT7.LIZ("/passport/general/login_guiding_strategy/");
        c801200VOh.LJFF(null);
        new C0VRO<BaseApiResponse>(context, c801200VOh.LIZLLL(), c0v1k) { // from class: X.0VFU
            public static final /* synthetic */ int LJIILL = 0;
            public JSONObject LJIILJJIL;

            @Override // X.C0VRO
            public void onSendEvent(BaseApiResponse baseApiResponse) {
                C0VRW.onEvent("passport_general_login_guiding_strategy", null, null, baseApiResponse, this.LJ);
            }

            @Override // X.C0VRO
            public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
                this.LJIILJJIL = jSONObject2;
            }

            @Override // X.C0VRO
            public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                this.LJIILJJIL = jSONObject;
            }

            @Override // X.C0VRO
            public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
                BaseApiResponse baseApiResponse = new BaseApiResponse(z, 30001);
                baseApiResponse.result = this.LJIILJJIL;
                if (!z) {
                    baseApiResponse.error = c801250VOm.LIZIZ;
                    baseApiResponse.errorMsg = c801250VOm.LIZJ;
                }
                return baseApiResponse;
            }
        }.LJIIJJI();
    }

    @Override // X.C0V0I
    public final void LJJIJ(final AbsApiCall<C798860VFh> absApiCall) {
        final Context context = this.LIZ;
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = C0VT7.LIZ("/passport/account/logout_others/");
        final C801210VOi c801210VOiLJII = c801200VOh.LJII();
        new C0VRO<C798860VFh>(context, c801210VOiLJII, absApiCall) { // from class: X.0VF5
            public static final /* synthetic */ int LJIILL = 0;
            public final List<String> LJIILJJIL = new ArrayList();

            @Override // X.C0VRO
            public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
            }

            @Override // X.C0VRO
            public void onSendEvent(C798860VFh c798860VFh) {
                C0VRW.onEvent("passport_logout_others", null, null, c798860VFh, this.LJ);
            }

            @Override // X.C0VRO
            public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("logout_user_ids");
                if (jSONArrayOptJSONArray != null) {
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        ((ArrayList) this.LJIILJJIL).add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i));
                    }
                }
            }

            @Override // X.C0VRO
            public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
                C798860VFh c798860VFh = new C798860VFh(z);
                if (z) {
                    c798860VFh.LIZ = this.LJIILJJIL;
                    return c798860VFh;
                }
                c798860VFh.error = c801250VOm.LIZIZ;
                c798860VFh.errorMsg = c801250VOm.LIZJ;
                return c798860VFh;
            }
        }.LJIIJJI();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0VGa] */
    public final void LIZIZ(C0VP6 c0vp6, final C804250Va0 c804250Va0) {
        ?? r0 = new AbsApiCall<C0VGZ>() { // from class: X.0VGa
            @Override // com.bytedance.sdk.account.api.call.AbsApiCall
            public final void onResponse(BaseApiResponse baseApiResponse) throws JSONException {
                C0VGZ c0vgz = (C0VGZ) baseApiResponse;
                c804250Va0.onResponse(c0vgz);
                C810020VjJ c810020VjJLJIILJJIL = C810020VjJ.LJIILJJIL(this.d.LIZ);
                if (!c810020VjJLJIILJJIL.isLogin()) {
                    c810020VjJLJIILJJIL.LJ(false);
                    C0VMA c0vma = new C0VMA(3);
                    HashMap map = new HashMap();
                    c0vma.LIZLLL = map;
                    map.put("logout_type", c0vgz.LIZLLL);
                    c810020VjJLJIILJJIL.LJIIZILJ(c0vma);
                }
            }
        };
        String str = c0vp6.LIZIZ;
        C0VP0.LIZ().LIZJ(str, null, null, c0vp6, new C0VGX(this, str, r0));
    }

    @Override // X.C0V0I
    public final void LJJIIJ(String str, final C795570V2q c795570V2q) {
        final Context context = this.LIZ;
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = C0VT7.LIZ("/passport/account/remove/");
        c801200VOh.LJ("removed_user_id", str);
        final C801210VOi c801210VOiLJII = c801200VOh.LJII();
        new C0VRO<BaseApiResponse>(context, c801210VOiLJII, c795570V2q) { // from class: X.0VFT
            public static final /* synthetic */ int LJIILL = 0;
            public JSONObject LJIILJJIL;

            @Override // X.C0VRO
            public void onSendEvent(BaseApiResponse baseApiResponse) {
                C0VRW.onEvent("passport_account_remove", null, null, baseApiResponse, this.LJ);
            }

            @Override // X.C0VRO
            public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
                this.LJIILJJIL = jSONObject2;
            }

            @Override // X.C0VRO
            public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                this.LJIILJJIL = jSONObject;
            }

            @Override // X.C0VRO
            public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
                BaseApiResponse baseApiResponse = new BaseApiResponse(z, 10048);
                if (!z) {
                    baseApiResponse.error = c801250VOm.LIZIZ;
                    baseApiResponse.errorMsg = c801250VOm.LIZJ;
                }
                baseApiResponse.result = this.LJIILJJIL;
                return baseApiResponse;
            }
        }.LJIIJJI();
    }

    @Override // X.C0V0I
    public final void LJIILLIIL(String str, String str2, C793750UyA c793750UyA) {
        LJJJIL(str, str2, null, c793750UyA);
    }

    @Override // X.C0V0I
    public final void LJIL(String str, String str2, Map map, C0V0M c0v0m) {
        Context context = this.LIZ;
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = C631990Ojq.LIZJ(C0VT7.LIZ("/passport/password/reset_by_email_ticket/"));
        HashMap map2 = new HashMap();
        map2.put("password", StringUtils.encryptWithXor(str));
        map2.put("ticket", str2);
        map2.put("mix_mode", ProfileManager.VERSION);
        c801200VOh.LJI(map2, map);
        new C798710VEs(context, c801200VOh.LJII(), "email", c0v0m).LJIIJJI();
    }

    @Override // X.C0V0I
    public final void LJJIJLIJ(String str, int i, Map map, final C794170Uyq c794170Uyq) {
        final Context context = this.LIZ;
        final C798800VFb c798800VFb = new C798800VFb(i, str, map);
        C801200VOh c801200VOh = new C801200VOh();
        HashMap map2 = new HashMap();
        if (!TextUtils.isEmpty(c798800VFb.LJFF)) {
            map2.put("email", StringUtils.encryptWithXor(c798800VFb.LJFF));
        }
        if (!TextUtils.isEmpty(c798800VFb.LJI)) {
            map2.put("captcha", c798800VFb.LJI);
        }
        map2.put("type", StringUtils.encryptWithXor(String.valueOf(c798800VFb.LJII)));
        if (!TextUtils.isEmpty(c798800VFb.LJIIJ)) {
            map2.put("password", StringUtils.encryptWithXor(c798800VFb.LJIIJ));
        }
        if (!TextUtils.isEmpty(c798800VFb.LJIIIIZZ)) {
            map2.put("next", c798800VFb.LJIIIIZZ);
        }
        map2.put("mix_mode", ProfileManager.VERSION);
        c801200VOh.LJI(map2, c798800VFb.LJIIIZ);
        c801200VOh.LIZ = C631990Ojq.LIZJ(C0VT7.LIZ("/passport/email/send_code/"));
        final C801210VOi c801210VOiLJII = c801200VOh.LJII();
        new C0VRO<C0V19<C798800VFb>>(context, c801210VOiLJII, c798800VFb, c794170Uyq) { // from class: X.0VFH
            public static final /* synthetic */ int LJIILL = 0;
            public final C798800VFb LJIILJJIL;

            @Override // X.C0VRO
            public void onSendEvent(C0V19<C798800VFb> c0v19) {
                C0VRW.onEvent("passport_email_send_code", "email", this.LIZIZ.LIZ("type"), c0v19, this.LJ);
            }

            @Override // X.C0VRO
            public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                this.LJIILJJIL.LIZLLL = jSONObject;
            }

            @Override // X.C0VRO
            public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
                C0V2N.LIZJ(this.LJIILJJIL, jSONObject);
                this.LJIILJJIL.LIZLLL = jSONObject2;
            }

            @Override // X.C0VRO
            public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
                return new C0V19(z, 1024, this.LJIILJJIL);
            }

            {
                this.LJIILJJIL = c798800VFb;
            }
        }.LJIIJJI();
    }

    @Override // X.C0V0I
    public final void LJJJIL(String str, String str2, Map map, final C793750UyA c793750UyA) {
        C798920VFn.LIZ = 4;
        C798920VFn.LIZIZ = str;
        final Context context = this.LIZ;
        final C794250Uyy c794250Uyy = new C794250Uyy(str, null, null, null, str2, null, "");
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = C0VT7.LIZ("/passport/user/login/");
        HashMap map2 = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map2.put("email", StringUtils.encryptWithXor(str));
        }
        if (!TextUtils.isEmpty(null)) {
            map2.put("mobile", StringUtils.encryptWithXor(null));
        }
        if (!TextUtils.isEmpty(null)) {
            map2.put("username", StringUtils.encryptWithXor(null));
        }
        if (!TextUtils.isEmpty(null)) {
            map2.put("account", StringUtils.encryptWithXor(null));
        }
        if (!TextUtils.isEmpty(null)) {
            map2.put("token", null);
        }
        if (!TextUtils.isEmpty("")) {
            map2.put("captcha", "");
        }
        map2.put("password", StringUtils.encryptWithXor(c794250Uyy.LJFF));
        map2.put("mix_mode", ProfileManager.VERSION);
        c801200VOh.LJFF(map2);
        c801200VOh.LJFF(map);
        final C801210VOi c801210VOiLJII = c801200VOh.LJII();
        new C0VRO<C0V19<C794250Uyy>>(context, c801210VOiLJII, c794250Uyy, c793750UyA) { // from class: X.0VF2
            public static final /* synthetic */ int LJIILL = 0;
            public final C794250Uyy LJIILJJIL;

            @Override // X.C0VRO
            public void onSendEvent(C0V19<C794250Uyy> c0v19) {
                C0VRW.onEvent("passport_account_login", null, null, c0v19, this.LJ);
            }

            @Override // X.C0VRO
            public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
                C0V2N.LIZJ(this.LJIILJJIL, jSONObject);
                this.LJIILJJIL.LIZLLL = jSONObject2;
            }

            @Override // X.C0VRO
            public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                this.LJIILJJIL.LJI = C0V2T.LIZJ(jSONObject, jSONObject2);
                this.LJIILJJIL.LIZLLL = jSONObject;
            }

            @Override // X.C0VRO
            public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
                return new C0V19(z, 1016, this.LJIILJJIL);
            }

            {
                this.LJIILJJIL = c794250Uyy;
            }
        }.LJIIJJI();
    }

    @Override // X.C0V0I
    public final void LJJIZ(String str, String str2, int i, Map map, C795080V0t c795080V0t) {
        Context context = this.LIZ;
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = C631990Ojq.LIZJ(C0VT7.LIZ("/passport/email/check_code/"));
        HashMap map2 = new HashMap();
        map2.put("email", StringUtils.encryptWithXor(str));
        map2.put("code", StringUtils.encryptWithXor(str2));
        map2.put("type", StringUtils.encryptWithXor(String.valueOf(i)));
        map2.put("mix_mode", ProfileManager.VERSION);
        map2.put("fixed_mix_mode", ProfileManager.VERSION);
        c801200VOh.LJI(map2, map);
        new C798770VEy(context, c801200VOh.LJII(), c795080V0t).LJIIJJI();
    }
}
