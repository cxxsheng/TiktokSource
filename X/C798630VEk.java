package X;

import android.content.Context;
import android.text.TextUtils;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.ss.android.account.TTAccountInit;
import com.ss.android.ugc.aweme.account.business.network.transformer.PhoneBindTransformer;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VEk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C798630VEk implements C0V0G {
    public static volatile C798630VEk LIZIZ;
    public final Context LIZ = TTAccountInit.getConfig().getApplicationContext();

    public static C0V0G LIZ() {
        if (LIZIZ == null) {
            synchronized (C798630VEk.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C798630VEk();
                }
            }
        }
        return LIZIZ;
    }

    @Override // X.C0V0G
    public final void LIZLLL(AbstractC794140Uyn abstractC794140Uyn) {
        C798660VEn.LJIILJJIL(this.LIZ, "", abstractC794140Uyn).LJIIJJI();
    }

    @Override // X.C0V0G
    public final void LJJJJ(C802150VRy c802150VRy) {
        C798660VEn.LJIILJJIL(this.LIZ, null, c802150VRy).LJIIJJI();
    }

    @Override // X.C0V0G
    public final void LJIIIZ(String str, final AbstractC798930VFo abstractC798930VFo) {
        final Context context = this.LIZ;
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = C0VT7.LIZ("/passport/cancel/login/");
        c801200VOh.LJ("token", str);
        final C801210VOi c801210VOiLJII = c801200VOh.LJII();
        new C0VRO<C798950VFq>(context, c801210VOiLJII, abstractC798930VFo) { // from class: X.0VFR
            public static final /* synthetic */ int LJIILLIIL = 0;
            public C810030VjK LJIILJJIL;
            public JSONObject LJIILL;

            @Override // X.C0VRO
            public void onSendEvent(C798950VFq c798950VFq) {
                C0VRW.onEvent("passport_cancel_login", null, null, c798950VFq, this.LJ);
            }

            @Override // X.C0VRO
            public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
                this.LJIILL = jSONObject2;
            }

            @Override // X.C0VRO
            public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                this.LJIILJJIL = C0V2T.LIZJ(jSONObject, jSONObject2);
                this.LJIILL = jSONObject;
            }

            @Override // X.C0VRO
            public final BaseApiResponse LJIIL(final boolean z, C801250VOm c801250VOm) {
                C795340V1t c795340V1t = new C795340V1t(z) { // from class: X.0VFq
                };
                if (z) {
                    c795340V1t.LIZ = this.LJIILJJIL;
                } else {
                    c795340V1t.error = c801250VOm.LIZIZ;
                    c795340V1t.errorMsg = c801250VOm.LIZJ;
                }
                c795340V1t.result = this.LJIILL;
                return c795340V1t;
            }
        }.LJIIJJI();
    }

    @Override // X.C0V0G
    public final void LJJJJI(String str, final AbstractC794590UzW abstractC794590UzW) {
        final Context context = this.LIZ;
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = C0VT7.LIZ("/passport/password/check/");
        HashMap map = new HashMap();
        map.put("password", StringUtils.encryptWithXor(str));
        map.put("mix_mode", ProfileManager.VERSION);
        c801200VOh.LJFF(map);
        final C801210VOi c801210VOiLJII = c801200VOh.LJII();
        new C0VRO<C0V3I>(context, c801210VOiLJII, abstractC794590UzW) { // from class: X.0VFQ
            public static final /* synthetic */ int LJIILL = 0;
            public C0V3I LJIILJJIL;

            @Override // X.C0VRO
            public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
            }

            @Override // X.C0VRO
            public void onSendEvent(C0V3I c0v3i) {
                C0VRW.onEvent("passport_check_password", null, null, c0v3i, this.LJ);
            }

            @Override // X.C0VRO
            public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                this.LJIILJJIL = new C0V3I(true);
                jSONObject2.optString("captcha");
            }

            @Override // X.C0VRO
            public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
                C0V3I c0v3i = this.LJIILJJIL;
                if (c0v3i == null) {
                    c0v3i = new C0V3I(z);
                } else {
                    c0v3i.success = z;
                }
                if (!z) {
                    c0v3i.error = c801250VOm.LIZIZ;
                    c0v3i.errorMsg = c801250VOm.LIZJ;
                }
                return c0v3i;
            }
        }.LJIIJJI();
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0VFk] */
    @Override // X.C0V0G
    public final void LJJIJIIJIL(final String str, final C794570UzU c794570UzU) {
        final Context context = this.LIZ;
        final ?? r3 = new C0V1A(str) { // from class: X.0VFk
            {
                super(13);
            }
        };
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = C0VT7.LIZ("/passport/password/set/");
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty("")) {
            map.put("captcha", "");
        }
        map.put("password", StringUtils.encryptWithXor(str));
        map.put("mix_mode", ProfileManager.VERSION);
        c801200VOh.LJFF(map);
        final C801210VOi c801210VOiLJII = c801200VOh.LJII();
        new C0VRO<C0V19<C798890VFk>>(context, c801210VOiLJII, r3, c794570UzU) { // from class: X.0VFL
            public static final /* synthetic */ int LJIILL = 0;
            public final C798890VFk LJIILJJIL;

            @Override // X.C0VRO
            public void onSendEvent(C0V19<C798890VFk> c0v19) {
                C0VRW.onEvent("passport_mobile_set_password", "mobile", null, c0v19, this.LJ);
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
                return new C0V19(z, BuildConfig.VERSION_CODE, this.LJIILJJIL);
            }

            {
                this.LJIILJJIL = r3;
            }
        }.LJIIJJI();
    }

    @Override // X.C0V0G
    public final void LJ(String str, String str2, C798590VEg c798590VEg) {
        LJJIII(str, str2, null, c798590VEg);
    }

    @Override // X.C0V0G
    public final void LJJIIJZLJL(String str, Map map, final C794030Uyc c794030Uyc) {
        final Context context = this.LIZ;
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = C0VT7.LIZ("/passport/auth/mask_mobile_one_login/");
        HashMap map2 = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map2.put("mask_mobile", str);
        }
        c801200VOh.LJI(map2, map);
        final C801210VOi c801210VOiLJII = c801200VOh.LJII();
        new C0VRO<C795340V1t>(context, c801210VOiLJII, c794030Uyc) { // from class: X.0VFO
            public static final /* synthetic */ int LJIILL = 0;
            public C795340V1t LJIILJJIL;

            @Override // X.C0VRO
            public void onSendEvent(C795340V1t c795340V1t) {
                C0VRW.onEvent("passport_auth_mask_mobile_one_login", null, null, c795340V1t, this.LJ);
            }

            @Override // X.C0VRO
            public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
                C795340V1t c795340V1t = new C795340V1t(false, 10057);
                this.LJIILJJIL = c795340V1t;
                c795340V1t.result = jSONObject2;
            }

            @Override // X.C0VRO
            public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                C795340V1t c795340V1t = new C795340V1t(true, 10057);
                this.LJIILJJIL = c795340V1t;
                c795340V1t.result = jSONObject;
                c795340V1t.LIZ = C0V2T.LIZJ(jSONObject, jSONObject2);
            }

            @Override // X.C0VRO
            public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
                if (this.LJIILJJIL == null) {
                    this.LJIILJJIL = new C795340V1t(z, 10057);
                }
                if (!z) {
                    C795340V1t c795340V1t = this.LJIILJJIL;
                    c795340V1t.error = c801250VOm.LIZIZ;
                    c795340V1t.errorMsg = c801250VOm.LIZJ;
                }
                return this.LJIILJJIL;
            }
        }.LJIIJJI();
    }

    @Override // X.C0V0G
    public final void LJJJ(String str, int i, AbstractC794490UzM abstractC794490UzM) {
        Context context = this.LIZ;
        C798790VFa c798790VFa = new C798790VFa(str, i);
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = C0VT7.LIZ("/passport/mobile/validate_code/v1/");
        c801200VOh.LJFF(C798680VEp.LJIILJJIL(c798790VFa));
        new C798680VEp(context, c801200VOh.LJII(), c798790VFa, abstractC794490UzM).LJIIJJI();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0063  */
    @Override // X.C0V0G
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJJ(java.lang.String r10, java.lang.String[] r11, final X.C793850UyK r12) throws java.io.UnsupportedEncodingException {
        /*
            r9 = this;
            android.content.Context r3 = r9.LIZ
            X.0VOh r5 = new X.0VOh
            r5.<init>()
            java.lang.String r0 = "/passport/mobile/mobile_card_login/"
            java.lang.String r0 = X.C0VT7.LIZ(r0)
            r5.LIZ = r0
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            java.lang.String r1 = "mix_mode"
            java.lang.String r0 = "1"
            r4.put(r1, r0)
            java.lang.String r1 = "mobile"
            java.lang.String r0 = com.bytedance.common.utility.StringUtils.encryptWithXor(r10)
            r4.put(r1, r0)
            r2 = 0
            if (r11 == 0) goto L63
            int r0 = r11.length
            if (r0 <= 0) goto L63
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            int r7 = r11.length
            r6 = 0
        L31:
            if (r6 >= r7) goto L54
            r1 = r11[r6]
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L48
            java.lang.String r0 = r8.toString()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L4b
            r8.append(r1)
        L48:
            int r6 = r6 + 1
            goto L31
        L4b:
            java.lang.String r0 = ","
            r8.append(r0)
            r8.append(r1)
            goto L48
        L54:
            java.lang.String r1 = r8.toString()
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L63
            java.lang.String r1 = com.bytedance.common.utility.StringUtils.encryptWithXor(r1)
            goto L64
        L63:
            r1 = r2
        L64:
            java.lang.String r0 = "mobile_card"
            r4.put(r0, r1)
            r5.LJI(r4, r2)
            X.0VOi r1 = r5.LJII()
            X.0VFM r0 = new X.0VFM
            r0.<init>(r3, r1, r12)
            r0.LJIIJJI()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C798630VEk.LJJJJJ(java.lang.String, java.lang.String[], X.0UyK):void");
    }

    @Override // X.C0V0G
    public final void LJIIJJI(String str, int i, Map map, final C794150Uyo c794150Uyo) {
        final Context context = this.LIZ;
        final C0VFW c0vfw = new C0VFW(str, "", i);
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = C0VT7.LIZ("/passport/mobile/send_voice_code/");
        HashMap map2 = new HashMap();
        map2.put("mobile", StringUtils.encryptWithXor(str));
        if (!TextUtils.isEmpty("")) {
            map2.put("old_mobile", StringUtils.encryptWithXor(""));
        }
        map2.put("captcha", "");
        map2.put("type", StringUtils.encryptWithXor(String.valueOf(i)));
        map2.put("unbind_exist", StringUtils.encryptWithXor(String.valueOf(0)));
        map2.put("mix_mode", ProfileManager.VERSION);
        c801200VOh.LJI(map2, map);
        final C801210VOi c801210VOiLJII = c801200VOh.LJII();
        new C0VRO<C0V19<C0VFW>>(context, c801210VOiLJII, c0vfw, c794150Uyo) { // from class: X.0VFJ
            public static final /* synthetic */ int LJIILL = 0;
            public final C0VFW LJIILJJIL;

            @Override // X.C0VRO
            public void onSendEvent(C0V19<C0VFW> c0v19) {
                C0VRW.onEvent("passport_mobile_send_voice_code", null, null, c0v19, this.LJ);
            }

            @Override // X.C0VRO
            public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
                C0V2N.LIZJ(this.LJIILJJIL, jSONObject);
                this.LJIILJJIL.LIZLLL = jSONObject2;
            }

            @Override // X.C0VRO
            public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
                return new C0V19(z, 1002, this.LJIILJJIL);
            }

            @Override // X.C0VRO
            public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                this.LJIILJJIL.LJIIJJI = jSONObject2.optInt("retry_time", 30);
                this.LJIILJJIL.LIZLLL = jSONObject;
            }

            {
                this.LJIILJJIL = c0vfw;
            }
        }.LJIIJJI();
    }

    @Override // X.C0V0G
    public final void LJIJJ(String str, String str2, Map map, C794950V0g c794950V0g) {
        Context context = this.LIZ;
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = C0VT7.LIZ("/passport/password/reset_by_ticket/");
        HashMap map2 = new HashMap();
        map2.put("password", StringUtils.encryptWithXor(str));
        map2.put("ticket", StringUtils.encryptWithXor(str2));
        map2.put("mix_mode", ProfileManager.VERSION);
        if (map != null) {
            map2.putAll(map);
        }
        c801200VOh.LJFF(map2);
        new C798710VEs(context, c801200VOh.LJII(), "mobile", c794950V0g).LJIIJJI();
    }

    @Override // X.C0V0G
    public final void LJJIII(String str, String str2, Map map, final AbstractC793800UyF abstractC793800UyF) {
        C798920VFn.LIZ = 3;
        C798920VFn.LIZIZ = str;
        final Context context = this.LIZ;
        final C794240Uyx c794240Uyx = new C794240Uyx(str, str2, "");
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = C0VT7.LIZ("/passport/mobile/login/");
        HashMap map2 = new HashMap();
        map2.put("mobile", StringUtils.encryptWithXor(str));
        if (!TextUtils.isEmpty("")) {
            map2.put("captcha", "");
        }
        map2.put("password", StringUtils.encryptWithXor(str2));
        map2.put("mix_mode", ProfileManager.VERSION);
        c801200VOh.LJI(map2, map);
        c801200VOh.LIZJ();
        final C801210VOi c801210VOiLJII = c801200VOh.LJII();
        new C0VRO<C0V19<C794240Uyx>>(context, c801210VOiLJII, c794240Uyx, abstractC793800UyF) { // from class: X.0VF1
            public static final /* synthetic */ int LJIILL = 0;
            public final C794240Uyx LJIILJJIL;

            @Override // X.C0VRO
            public void onSendEvent(C0V19<C794240Uyx> c0v19) {
                C0VRW.onEvent("passport_account_login", "mobile", null, c0v19, this.LJ);
            }

            @Override // X.C0VRO
            public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
                C0V2N.LIZJ(this.LJIILJJIL, jSONObject);
                this.LJIILJJIL.LIZLLL = jSONObject2;
            }

            @Override // X.C0VRO
            public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                this.LJIILJJIL.LJFF = C0V2T.LIZJ(jSONObject, jSONObject2);
                this.LJIILJJIL.LIZLLL = jSONObject;
            }

            @Override // X.C0VRO
            public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
                return new C0V19(z, 1007, this.LJIILJJIL);
            }

            {
                this.LJIILJJIL = c794240Uyx;
            }
        }.LJIIJJI();
    }

    @Override // X.C0V0G
    public final void LJJIJIIJI(String str, String str2, Map map, final C793840UyJ c793840UyJ) {
        C798920VFn.LIZ = 2;
        C798920VFn.LIZIZ = str;
        final Context context = this.LIZ;
        final C794210Uyu c794210Uyu = new C794210Uyu(str, str2);
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = C0VT7.LIZ("/passport/mobile/sms_login_continue/");
        HashMap map2 = new HashMap();
        map2.put("mobile", StringUtils.encryptWithXor(str));
        map2.put("sms_code_key", StringUtils.encryptWithXor(String.valueOf(str2)));
        map2.put("mix_mode", ProfileManager.VERSION);
        c801200VOh.LJI(map2, map);
        final C801210VOi c801210VOiLJII = c801200VOh.LJII();
        new C0VRO<C0V19<C794210Uyu>>(context, c801210VOiLJII, c794210Uyu, c793840UyJ) { // from class: X.0VFE
            public static final /* synthetic */ int LJIILL = 0;
            public final C794210Uyu LJIILJJIL;

            @Override // X.C0VRO
            public void onSendEvent(C0V19<C794210Uyu> c0v19) {
                C0VRW.onEvent("passport_mobile_login_continue", "mobile", "login_continue", c0v19, this.LJ);
            }

            @Override // X.C0VRO
            public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
                C0V2N.LIZJ(this.LJIILJJIL, jSONObject);
                this.LJIILJJIL.LIZLLL = jSONObject2;
            }

            @Override // X.C0VRO
            public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                this.LJIILJJIL.LJFF = C0V2T.LIZJ(jSONObject, jSONObject2);
                this.LJIILJJIL.LIZLLL = jSONObject;
            }

            @Override // X.C0VRO
            public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
                return new C0V19(z, 1022, this.LJIILJJIL);
            }

            {
                this.LJIILJJIL = c794210Uyu;
            }
        }.LJIIJJI();
    }

    @Override // X.C0V0G
    public final void LJJIJIL(String str, String str2, String str3, final C794400UzD c794400UzD) {
        final Context context = this.LIZ;
        final C794310Uz4 c794310Uz4 = new C794310Uz4(str, str2, str3);
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = C0VT7.LIZ("/passport/password/reset/");
        HashMap map = new HashMap();
        map.put("mobile", StringUtils.encryptWithXor(str));
        if (!TextUtils.isEmpty("")) {
            map.put("captcha", "");
        }
        map.put("code", StringUtils.encryptWithXor(str2));
        map.put("password", StringUtils.encryptWithXor(str3));
        map.put("mix_mode", ProfileManager.VERSION);
        c801200VOh.LJI(map, null);
        final C801210VOi c801210VOiLJII = c801200VOh.LJII();
        new C0VRO<C0V19<C794310Uz4>>(context, c801210VOiLJII, c794310Uz4, c794400UzD) { // from class: X.0VF4
            public static final /* synthetic */ int LJIILLIIL = 0;
            public final C794310Uz4 LJIILJJIL;
            public final boolean LJIILL = true;

            @Override // X.C0VRO
            public void onSendEvent(C0V19<C794310Uz4> c0v19) {
                C0VRW.onEvent("passport_mobile_reset_password", "mobile", null, c0v19, this.LJ);
            }

            @Override // X.C0VRO
            public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
                C0V2N.LIZJ(this.LJIILJJIL, jSONObject);
                this.LJIILJJIL.LIZLLL = jSONObject2;
            }

            @Override // X.C0VRO
            public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
                return new C0V19(z, 1003, this.LJIILJJIL);
            }

            @Override // X.C0VRO
            public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                if (this.LJIILL) {
                    this.LJIILJJIL.LJFF = C0V2T.LIZJ(jSONObject, jSONObject2);
                } else {
                    this.LJIILJJIL.LJFF = null;
                }
                this.LJIILJJIL.LIZLLL = jSONObject;
            }

            {
                this.LJIILJJIL = c794310Uz4;
            }
        }.LJIIJJI();
    }

    @Override // X.C0V0G
    public final void LJIIJ(String str, String str2, Map map, final PhoneBindTransformer.AnonymousClass1 anonymousClass1) {
        final Context context = this.LIZ;
        final C795070V0s c795070V0s = new C795070V0s(str, str2);
        c795070V0s.LJFF = "";
        c795070V0s.LJI = "";
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = C0VT7.LIZ("/passport/mobile/bind/v1/");
        HashMap map2 = new HashMap();
        if (!TextUtils.isEmpty("")) {
            map2.put("captcha", "");
        }
        map2.put("code", StringUtils.encryptWithXor(str2));
        map2.put("mobile", StringUtils.encryptWithXor(str));
        map2.put("password", StringUtils.encryptWithXor(null));
        map2.put("unbind_exist", StringUtils.encryptWithXor(String.valueOf(0)));
        if (!TextUtils.isEmpty(c795070V0s.LJFF)) {
            map2.put("not_login_ticket", c795070V0s.LJFF);
        }
        if (!TextUtils.isEmpty(c795070V0s.LJI)) {
            map2.put("verify_ticket", c795070V0s.LJI);
        }
        map2.put("mix_mode", ProfileManager.VERSION);
        c801200VOh.LJI(map2, map);
        final C801210VOi c801210VOiLJII = c801200VOh.LJII();
        new C0VRO<C0V19<C795070V0s>>(context, c801210VOiLJII, c795070V0s, anonymousClass1) { // from class: X.0VFD
            public static final /* synthetic */ int LJIILL = 0;
            public final C795070V0s LJIILJJIL;

            @Override // X.C0VRO
            public void onSendEvent(C0V19<C795070V0s> c0v19) {
                C0VRW.onEvent("passport_mobile_bind", "mobile", null, c0v19, this.LJ);
            }

            @Override // X.C0VRO
            public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
                C0V2N.LIZJ(this.LJIILJJIL, jSONObject);
                this.LJIILJJIL.LIZLLL = jSONObject2;
            }

            @Override // X.C0VRO
            public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                this.LJIILJJIL.LJII = C0V2T.LIZJ(jSONObject, jSONObject2);
                this.LJIILJJIL.LIZLLL = jSONObject;
            }

            @Override // X.C0VRO
            public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
                return new C0V19(z, 1012, this.LJIILJJIL);
            }

            {
                this.LJIILJJIL = c795070V0s;
            }
        }.LJIIJJI();
    }

    @Override // X.C0V0G
    public final void LJJIIZ(String str, String str2, String str3, Map<String, String> map, final AbstractC794720Uzj abstractC794720Uzj) {
        C798920VFn.LIZ = 1;
        C798920VFn.LIZIZ = null;
        final Context context = this.LIZ;
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = C0VT7.LIZ("/passport/auth/one_login/");
        c801200VOh.LJI(C798650VEm.LJIILJJIL(str, str2, str3), map);
        final C801210VOi c801210VOiLJII = c801200VOh.LJII();
        new C0VRO<C795040V0p>(context, c801210VOiLJII, abstractC794720Uzj) { // from class: X.0VEm
            public static final /* synthetic */ int LJIILLIIL = 0;
            public C795040V0p LJIILJJIL;
            public final C0V2X LJIILL = new C0V2X();

            @Override // X.C0VRO
            public void onSendEvent(C795040V0p c795040V0p) {
                String str4 = "passport_auth_one_login";
                if (c795040V0p != null && !TextUtils.isEmpty(c795040V0p.mRequestUrl)) {
                    if (c795040V0p.mRequestUrl.contains("/passport/auth/one_login_continue/")) {
                        str4 = "passport_auth_one_login_continue";
                    } else if (c795040V0p.mRequestUrl.contains("/passport/auth/one_login_only/")) {
                        str4 = "passport_auth_one_login_only";
                    } else {
                        c795040V0p.mRequestUrl.contains("/passport/auth/one_login/");
                    }
                }
                C0VRW.onEvent(str4, null, null, c795040V0p, this.LJ);
            }

            @Override // X.C0VRO
            public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                C795040V0p c795040V0p = new C795040V0p(true);
                this.LJIILJJIL = c795040V0p;
                c795040V0p.LIZ = jSONObject2;
                c795040V0p.result = jSONObject;
                c795040V0p.LIZIZ = C0V2T.LIZJ(jSONObject, jSONObject2);
                C795040V0p c795040V0p2 = this.LJIILJJIL;
                jSONObject2.optString("captcha");
                c795040V0p2.getClass();
            }

            @Override // X.C0VRO
            public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
                C795040V0p c795040V0p = this.LJIILJJIL;
                if (c795040V0p == null) {
                    c795040V0p = new C795040V0p(z);
                } else {
                    c795040V0p.success = z;
                }
                if (!z) {
                    c795040V0p.error = c801250VOm.LIZIZ;
                    c795040V0p.errorMsg = c801250VOm.LIZJ;
                }
                return c795040V0p;
            }

            @Override // X.C0VRO
            public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
                C795040V0p c795040V0p = new C795040V0p(false);
                this.LJIILJJIL = c795040V0p;
                c795040V0p.LIZ = jSONObject;
                c795040V0p.result = jSONObject2;
                jSONObject.optString("captcha");
                C795040V0p c795040V0p2 = this.LJIILJJIL;
                jSONObject.optString("sms_code_key");
                c795040V0p2.getClass();
                C0V2N.LIZ(this.LJIILL, jSONObject);
            }

            public static Map LJIILJJIL(String str4, String str5, String str6) {
                HashMap map2 = new HashMap();
                map2.put("from", str5);
                map2.put("token", str4);
                map2.put("provider_app_id", str6);
                return map2;
            }
        }.LJIIJJI();
    }

    @Override // X.C0V0G
    public final void LJIILJJIL(String str, String str2, Integer num, Map map, final AbstractC793770UyC abstractC793770UyC) {
        C798920VFn.LIZ = 2;
        C798920VFn.LIZIZ = str;
        final Context context = this.LIZ;
        final C794230Uyw c794230Uyw = new C794230Uyw(str, str2, num, "");
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = C0VT7.LIZ("/passport/mobile/sms_login/");
        HashMap map2 = new HashMap();
        map2.put("mobile", StringUtils.encryptWithXor(str));
        if (!TextUtils.isEmpty("")) {
            map2.put("captcha", "");
        }
        map2.put("code", StringUtils.encryptWithXor(String.valueOf(str2)));
        map2.put("mix_mode", ProfileManager.VERSION);
        if (num != null) {
            map2.put("auth_opposite", String.valueOf(num));
        }
        c801200VOh.LJI(map2, map);
        c801200VOh.LIZJ();
        final C801210VOi c801210VOiLJII = c801200VOh.LJII();
        new C0VRO<C0V19<C794230Uyw>>(context, c801210VOiLJII, c794230Uyw, abstractC793770UyC) { // from class: X.0VEz
            public static final /* synthetic */ int LJIILL = 0;
            public final C794230Uyw LJIILJJIL;

            @Override // X.C0VRO
            public void onSendEvent(C0V19<C794230Uyw> c0v19) {
                C0VRW.onEvent("passport_mobile_login", "mobile", "login", c0v19, this.LJ);
            }

            @Override // X.C0VRO
            public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
                C0V2N.LIZJ(this.LJIILJJIL, jSONObject);
                this.LJIILJJIL.LIZLLL = jSONObject2;
            }

            @Override // X.C0VRO
            public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                this.LJIILJJIL.LJFF = C0V2T.LIZJ(jSONObject, jSONObject2);
                this.LJIILJJIL.LIZLLL = jSONObject;
            }

            @Override // X.C0VRO
            public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
                return new C0V19(z, 1006, this.LJIILJJIL);
            }

            {
                this.LJIILJJIL = c794230Uyw;
            }
        }.LJIIJJI();
    }

    @Override // X.C0V0G
    public final void LJIJI(String str, String str2, String str3, Map map, final C794910V0c c794910V0c) {
        final Context context = this.LIZ;
        final C0V08 c0v08 = new C0V08(str, str2, str3);
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = C0VT7.LIZ("/passport/password/change/");
        HashMap map2 = new HashMap();
        if (!TextUtils.isEmpty(str3)) {
            map2.put("captcha", str3);
        }
        map2.put("code", StringUtils.encryptWithXor(str));
        map2.put("password", StringUtils.encryptWithXor(str2));
        map2.put("mix_mode", ProfileManager.VERSION);
        c801200VOh.LJI(map2, map);
        final C801210VOi c801210VOiLJII = c801200VOh.LJII();
        new C0VRO<C0V19<C0V08>>(context, c801210VOiLJII, c0v08, c794910V0c) { // from class: X.0VFN
            public static final /* synthetic */ int LJIILL = 0;
            public final C0V08 LJIILJJIL;

            @Override // X.C0VRO
            public void onSendEvent(C0V19<C0V08> c0v19) {
                C0VRW.onEvent("passport_mobile_change_password", "mobile", null, c0v19, this.LJ);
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
                return new C0V19(z, 1010, this.LJIILJJIL);
            }

            {
                this.LJIILJJIL = c0v08;
            }
        }.LJIIJJI();
    }

    @Override // X.C0V0G
    public final void LJIJJLI(String str, String str2, int i, Map map, C794890V0a c794890V0a) {
        Context context = this.LIZ;
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = C0VT7.LIZ("/passport/mobile/check_code/");
        HashMap map2 = new HashMap();
        map2.put("mobile", StringUtils.encryptWithXor(str));
        map2.put("code", StringUtils.encryptWithXor(str2));
        map2.put("type", StringUtils.encryptWithXor(String.valueOf(i)));
        map2.put("mix_mode", ProfileManager.VERSION);
        map2.put("fixed_mix_mode", ProfileManager.VERSION);
        c801200VOh.LJI(map2, map);
        new C798770VEy(context, c801200VOh.LJII(), c794890V0a).LJIIJJI();
    }

    @Override // X.C0V0G
    public final void LJJ(String str, String str2, String str3, String str4, final C794440UzH c794440UzH) {
        final Context context = this.LIZ;
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = C0VT7.LIZ("/passport/shark/safe_verify/");
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map.put("not_login_ticket", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            map.put("target", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            map.put(Scene.SCENE_SERVICE, str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            map.put("old_mobile", StringUtils.encryptWithXor(str4));
        }
        map.put("mix_mode", ProfileManager.VERSION);
        c801200VOh.LJI(map, null);
        final C801210VOi c801210VOiLJII = c801200VOh.LJII();
        new C0VRO<C795420V2b>(context, c801210VOiLJII, c794440UzH) { // from class: X.0VFK
            public static final /* synthetic */ int LJIIZILJ = 0;
            public String LJIILJJIL;
            public boolean LJIILL;
            public JSONObject LJIILLIIL;

            @Override // X.C0VRO
            public void onSendEvent(C795420V2b c795420V2b) {
                C0VRW.onEvent("passport_shark_safe_verify", null, null, c795420V2b, this.LJ);
            }

            @Override // X.C0VRO
            public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
                this.LJIILLIIL = jSONObject2;
            }

            @Override // X.C0VRO
            public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                this.LJIILLIIL = jSONObject;
                this.LJIILJJIL = jSONObject2.optString("ticket");
                this.LJIILL = jSONObject2.optBoolean("safe");
            }

            @Override // X.C0VRO
            public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
                C795420V2b c795420V2b = new C795420V2b(z);
                if (z) {
                    c795420V2b.LIZ = this.LJIILJJIL;
                    c795420V2b.LIZIZ = this.LJIILL;
                } else {
                    c795420V2b.error = c801250VOm.LIZIZ;
                    c795420V2b.errorMsg = c801250VOm.LIZJ;
                }
                c795420V2b.result = this.LJIILLIIL;
                return c795420V2b;
            }
        }.LJIIJJI();
    }

    @Override // X.C0V0G
    public final void LJJIFFI(String str, String str2, String str3, Map map, final AbstractC794070Uyg abstractC794070Uyg) {
        C798920VFn.LIZ = 2;
        C798920VFn.LIZIZ = str;
        final Context context = this.LIZ;
        final C794200Uyt c794200Uyt = new C794200Uyt(str, str2, str3, map);
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = C0VT7.LIZ("/passport/mobile/bind_login/");
        HashMap map2 = new HashMap();
        if (!TextUtils.isEmpty("")) {
            map2.put("captcha", "");
        }
        map2.put("code", StringUtils.encryptWithXor(str2));
        map2.put("mobile", StringUtils.encryptWithXor(str));
        map2.put("profile_key", str3);
        map2.put("mix_mode", ProfileManager.VERSION);
        c801200VOh.LJI(map2, map);
        final C801210VOi c801210VOiLJII = c801200VOh.LJII();
        new C0VRO<C0V19<C794200Uyt>>(context, c801210VOiLJII, c794200Uyt, abstractC794070Uyg) { // from class: X.0VF0
            public static final /* synthetic */ int LJIILL = 0;
            public final C794200Uyt LJIILJJIL;

            @Override // X.C0VRO
            public void onSendEvent(C0V19<C794200Uyt> c0v19) {
                C0VRW.onEvent("passport_mobile_bind_login", "mobile", null, c0v19, this.LJ);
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
                return new C0V19(z, 10005, this.LJIILJJIL);
            }

            {
                this.LJIILJJIL = c794200Uyt;
            }
        }.LJIIJJI();
    }

    @Override // X.C0V0G
    public final void LJFF(String str, int i, boolean z, int i2, String str2, AbstractC794490UzM abstractC794490UzM) {
        Context context = this.LIZ;
        C798790VFa c798790VFa = new C798790VFa(i, i2, str, str2, z);
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = C0VT7.LIZ("/passport/mobile/validate_code/v1/");
        c801200VOh.LJFF(C798680VEp.LJIILJJIL(c798790VFa));
        new C798680VEp(context, c801200VOh.LJII(), c798790VFa, abstractC794490UzM).LJIIJJI();
    }

    @Override // X.C0V0G
    public final void LJI(String str, String str2, String str3, int i, Map<String, String> map, final AbstractC794830Uzu abstractC794830Uzu) {
        String strLIZ;
        final Context context = this.LIZ;
        final C794860Uzx c794860Uzx = new C794860Uzx(str, str2, str3, i);
        C801200VOh c801200VOh = new C801200VOh();
        if (TextUtils.isEmpty(str3)) {
            strLIZ = C0VT7.LIZ("/passport/auth/one_bind_mobile/");
        } else {
            strLIZ = C0VT7.LIZ("/passport/auth/one_bind_mobile/v2/");
        }
        c801200VOh.LIZ = strLIZ;
        HashMap map2 = new HashMap();
        map2.put("token", StringUtils.encryptWithXor(str));
        map2.put("from", StringUtils.encryptWithXor(str2));
        if (!TextUtils.isEmpty(str3)) {
            map2.put("password", StringUtils.encryptWithXor(str3));
        }
        map2.put("unbind_exist", StringUtils.encryptWithXor(String.valueOf(i)));
        map2.put("mix_mode", ProfileManager.VERSION);
        c801200VOh.LJI(map2, map);
        final C801210VOi c801210VOiLJII = c801200VOh.LJII();
        new C0VRO<C0V19<C794860Uzx>>(context, c801210VOiLJII, c794860Uzx, abstractC794830Uzu) { // from class: X.0VF3
            public static final /* synthetic */ int LJIILL = 0;
            public final C794860Uzx LJIILJJIL;

            @Override // X.C0VRO
            public void onSendEvent(C0V19<C794860Uzx> c0v19) {
                C0VRW.onEvent("passport_one_bind_mobile", "mobile", null, c0v19, this.LJ);
            }

            @Override // X.C0VRO
            public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
                C0V2N.LIZJ(this.LJIILJJIL, jSONObject);
                this.LJIILJJIL.LIZLLL = jSONObject2;
            }

            @Override // X.C0VRO
            public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                this.LJIILJJIL.LJFF = C0V2T.LIZJ(jSONObject, jSONObject2);
                this.LJIILJJIL.LIZLLL = jSONObject;
            }

            @Override // X.C0VRO
            public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
                return new C0V19(z, 1027, this.LJIILJJIL);
            }

            {
                this.LJIILJJIL = c794860Uzx;
            }
        }.LJIIJJI();
    }

    @Override // X.C0V0G
    public final void LJIIL(String str, String str2, String str3, String str4, Map map, final C794730Uzk c794730Uzk) {
        final Context context = this.LIZ;
        final C794220Uyv c794220Uyv = new C794220Uyv(str, str2, str3);
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = C0VT7.LIZ("/passport/mobile/bind_login/");
        HashMap map2 = new HashMap();
        map2.put("token", StringUtils.encryptWithXor(str));
        map2.put("from", StringUtils.encryptWithXor(str2));
        if (!TextUtils.isEmpty(str3)) {
            map2.put("profile_key", str3);
        }
        map2.put("bind_logic_type", String.valueOf(1));
        map2.put("mix_mode", ProfileManager.VERSION);
        map2.put("provider_app_id", str4);
        c801200VOh.LJI(map2, map);
        final C801210VOi c801210VOiLJII = c801200VOh.LJII();
        new C0VRO<C0V19<C794220Uyv>>(context, c801210VOiLJII, c794220Uyv, c794730Uzk) { // from class: X.0VEx
            public static final /* synthetic */ int LJIILL = 0;
            public final C794220Uyv LJIILJJIL;

            @Override // X.C0VRO
            public void onSendEvent(C0V19<C794220Uyv> c0v19) {
                C0VRW.onEvent("passport_one_bind_mobile", "mobile", "auth_force_bind_mobile", c0v19, this.LJ);
            }

            @Override // X.C0VRO
            public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                this.LJIILJJIL.LJFF = C0V2T.LIZJ(jSONObject, jSONObject2);
                this.LJIILJJIL.LIZLLL = jSONObject;
            }

            @Override // X.C0VRO
            public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
                return new C0V19(z, 10005, this.LJIILJJIL);
            }

            @Override // X.C0VRO
            public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
                C0V2N.LIZJ(this.LJIILJJIL, jSONObject);
                C794220Uyv c794220Uyv2 = this.LJIILJJIL;
                c794220Uyv2.LIZLLL = jSONObject2;
                jSONObject.optString("result_code");
                c794220Uyv2.getClass();
            }

            {
                this.LJIILJJIL = c794220Uyv;
            }
        }.LJIIJJI();
    }

    @Override // X.C0V0G
    public final void LJJI(String str, String str2, String str3, String str4, Map map, final C794360Uz9 c794360Uz9) {
        final Context context = this.LIZ;
        final C798810VFc c798810VFc = new C798810VFc(str, str2, str3, str4, map);
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = C0VT7.LIZ("/passport/mobile/change/v1/");
        HashMap map2 = new HashMap();
        map2.put("mobile", StringUtils.encryptWithXor(str));
        if (!TextUtils.isEmpty(str3)) {
            map2.put("captcha", str3);
        }
        map2.put("code", StringUtils.encryptWithXor(str2));
        map2.put("mix_mode", ProfileManager.VERSION);
        if (!TextUtils.isEmpty(str4)) {
            map2.put("ticket", str4);
        }
        c801200VOh.LJI(map2, map);
        final C801210VOi c801210VOiLJII = c801200VOh.LJII();
        new C0VRO<C0V19<C798810VFc>>(context, c801210VOiLJII, c798810VFc, c794360Uz9) { // from class: X.0VFG
            public static final /* synthetic */ int LJIILL = 0;
            public final C798810VFc LJIILJJIL;

            @Override // X.C0VRO
            public void onSendEvent(C0V19<C798810VFc> c0v19) {
                C0VRW.onEvent("passport_mobile_change", "mobile", null, c0v19, this.LJ);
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
                return new C0V19(z, 1011, this.LJIILJJIL);
            }

            {
                this.LJIILJJIL = c798810VFc;
            }
        }.LJIIJJI();
    }

    @Override // X.C0V0G
    public final void LJJIL(String str, String str2, String str3, String str4, Map<String, String> map, final AbstractC795540V2n<C795340V1t> abstractC795540V2n) {
        C798920VFn.LIZ = 1;
        C798920VFn.LIZIZ = null;
        final Context context = this.LIZ;
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = C0VT7.LIZ("/passport/auth/validate_mobile_login/");
        HashMap map2 = new HashMap();
        map2.put("from", str4);
        map2.put("token", str3);
        map2.put("mobile", StringUtils.encryptWithXor(str2));
        if (!TextUtils.isEmpty(str)) {
            map2.put("mask_mobile", StringUtils.encryptWithXor(str));
        }
        map2.put("mix_mode", ProfileManager.VERSION);
        c801200VOh.LJI(map2, map);
        final C801210VOi c801210VOiLJII = c801200VOh.LJII();
        new C0VRO<C795340V1t>(context, c801210VOiLJII, abstractC795540V2n) { // from class: X.0VF7
            public static final /* synthetic */ int LJIILLIIL = 0;
            public final C0V2U LJIILJJIL = new C0V2U();
            public JSONObject LJIILL;

            @Override // X.C0VRO
            public void onSendEvent(C795340V1t c795340V1t) {
                C0VRW.onEvent("passport_auth_validate_mobile_login", null, null, c795340V1t, this.LJ);
            }

            @Override // X.C0VRO
            public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
                this.LJIILL = jSONObject2;
                C0V2T.LIZIZ(this.LJIILJJIL, jSONObject);
            }

            @Override // X.C0VRO
            public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                this.LJIILL = jSONObject;
                this.LJIILJJIL.LJ = C0V2W.LIZ(jSONObject);
            }

            @Override // X.C0VRO
            public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
                C795340V1t c795340V1tLIZ = C0V2T.LIZ(this.LJIILJJIL, z, 40001);
                c795340V1tLIZ.result = this.LJIILL;
                return c795340V1tLIZ;
            }
        }.LJIIJJI();
    }

    @Override // X.C0V0G
    public final void LJIJ(String str, String str2, Integer num, Long l, String str3, Map map, final C795010V0m c795010V0m) {
        C798920VFn.LIZ = 7;
        C798920VFn.LIZIZ = null;
        final Context context = this.LIZ;
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = C0VT7.LIZ("/passport/device/one_login/");
        HashMap map2 = new HashMap();
        map2.put("encrypted", ProfileManager.VERSION);
        map2.put("mix_mode", ProfileManager.VERSION);
        if (!TextUtils.isEmpty(str)) {
            map2.put("sec_user_id", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            map2.put("d_ticket", StringUtils.encryptWithXor(str2));
        }
        if (num != null) {
            map2.put("last_login_way", String.valueOf(num));
        }
        if (l != null) {
            map2.put("last_login_time", String.valueOf(l));
        }
        if (!TextUtils.isEmpty(str3)) {
            map2.put("last_login_platform", str3);
        }
        c801200VOh.LJI(map2, map);
        final C801210VOi c801210VOiLIZLLL = c801200VOh.LIZLLL();
        new C0VRO<C795340V1t>(context, c801210VOiLIZLLL, c795010V0m) { // from class: X.0VFF
            public static final /* synthetic */ int LJIIZILJ = 0;
            public C810030VjK LJIILJJIL;
            public final C0V2X LJIILL = new C0V2X();
            public JSONObject LJIILLIIL;

            @Override // X.C0VRO
            public void onSendEvent(C795340V1t c795340V1t) throws JSONException {
                C0VRW.onRecentOneLoginEvent("passport_device_one_login", c795340V1t, null);
            }

            @Override // X.C0VRO
            public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
                C0V2N.LIZ(this.LJIILL, jSONObject);
                this.LJIILLIIL = jSONObject2;
            }

            @Override // X.C0VRO
            public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                this.LJIILJJIL = C0V2T.LIZJ(jSONObject, jSONObject2);
                this.LJIILLIIL = jSONObject;
            }

            @Override // X.C0VRO
            public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
                C795340V1t c795340V1t = new C795340V1t(z, 10037);
                if (z) {
                    c795340V1t.LIZ = this.LJIILJJIL;
                } else {
                    C0V2X c0v2x = this.LJIILL;
                    c795340V1t.error = c0v2x.LIZ;
                    c795340V1t.errorMsg = c0v2x.LIZIZ;
                    c795340V1t.LIZLLL = c0v2x.LIZJ;
                }
                c795340V1t.result = this.LJIILLIIL;
                return c795340V1t;
            }
        }.LJIIJJI();
    }

    @Override // X.C0V0G
    public final void LJJJI(String str, int i, String str2, int i2, String str3, String str4, Map map, AbstractC794140Uyn abstractC794140Uyn) {
        Context context = this.LIZ;
        C0VFW c0vfw = new C0VFW(i, str, i2, str2, str3, str4, map);
        C801200VOh c801200VOhLJIILL = C798660VEn.LJIILL(c0vfw);
        c801200VOhLJIILL.LIZ = C0VT7.LIZ("/passport/mobile/send_code/v1/");
        new C798660VEn(context, c801200VOhLJIILL.LJII(), c0vfw, abstractC794140Uyn).LJIIJJI();
    }
}
