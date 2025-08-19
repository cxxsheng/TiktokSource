package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.ss.android.account.TTAccountInit;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0VEl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C798640VEl implements C0V0D {
    public static volatile C798640VEl LIZIZ;
    public final Context LIZ = TTAccountInit.getConfig().getApplicationContext();

    @Override // X.C0V0D
    public final void LJIIZILJ(final C802080VRr c802080VRr) {
        final Context context = this.LIZ;
        final C798880VFj c798880VFj = new C798880VFj(0);
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = C0VT7.LIZ("/passport/mobile/refresh_captcha/");
        HashMap map = new HashMap();
        map.put("type", String.valueOf(24));
        c801200VOh.LJFF(map);
        final C801210VOi c801210VOiLJII = c801200VOh.LJII();
        new C0VRO<C0V19<C798880VFj>>(context, c801210VOiLJII, c798880VFj, c802080VRr) { // from class: X.0VFI
            public static final /* synthetic */ int LJIILL = 0;
            public final C798880VFj LJIILJJIL;

            @Override // X.C0VRO
            public void onSendEvent(C0V19<C798880VFj> c0v19) {
                C0VRW.onEvent("passport_recaptcha_captcha", "mobile", null, c0v19, this.LJ);
            }

            @Override // X.C0VRO
            public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
                C0V2N.LIZJ(this.LJIILJJIL, jSONObject);
                this.LJIILJJIL.LIZLLL = jSONObject2;
            }

            @Override // X.C0VRO
            public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                this.LJIILJJIL.LJFF = jSONObject2.optString("captcha");
                this.LJIILJJIL.LIZLLL = jSONObject;
            }

            @Override // X.C0VRO
            public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
                return new C0V19(z, 1000, this.LJIILJJIL);
            }

            {
                this.LJIILJJIL = c798880VFj;
            }
        }.LJIIJJI();
    }

    @Override // X.C0V0D
    public final void LJJII(String str, String str2, String str3, final C794320Uz5 c794320Uz5) {
        final Context context = this.LIZ;
        final C798870VFi c798870VFi = new C798870VFi(str, str2, str3);
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = C0VT7.LIZ("/passport/mobile/authorize/");
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty("")) {
            map.put("captcha", "");
        }
        if (!TextUtils.isEmpty(str)) {
            map.put("mobile", StringUtils.encryptWithXor(str));
        }
        if (!TextUtils.isEmpty(str2)) {
            map.put("password", StringUtils.encryptWithXor(str2));
        }
        map.put("mix_mode", ProfileManager.VERSION);
        map.put("verify_user_id", str3);
        c801200VOh.LJFF(map);
        final C801210VOi c801210VOiLJII = c801200VOh.LJII();
        new C0VRO<C0V19<C798870VFi>>(context, c801210VOiLJII, c798870VFi, c794320Uz5) { // from class: X.0VF6
            public static final /* synthetic */ int LJIILL = 0;
            public final C798870VFi LJIILJJIL;

            @Override // X.C0VRO
            public void onSendEvent(C0V19<C798870VFi> c0v19) {
                C0VRW.onEvent("passport_mobile_authorize", null, null, c0v19, this.LJ);
            }

            @Override // X.C0VRO
            public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
                C0V2N.LIZJ(this.LJIILJJIL, jSONObject);
                this.LJIILJJIL.LIZLLL = jSONObject2;
            }

            @Override // X.C0VRO
            public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
                return new C0V19(z, 10003, this.LJIILJJIL);
            }

            @Override // X.C0VRO
            public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                C798870VFi c798870VFi2 = this.LJIILJJIL;
                jSONObject2.optString("token");
                c798870VFi2.getClass();
                C798870VFi c798870VFi3 = this.LJIILJJIL;
                C0V2T.LIZJ(jSONObject, jSONObject2);
                c798870VFi3.getClass();
                this.LJIILJJIL.LIZLLL = jSONObject;
            }

            {
                this.LJIILJJIL = c798870VFi;
            }
        }.LJIIJJI();
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0VFp] */
    @Override // X.C0V0D
    public final void LJJJJIZL(final String str, final String str2, Map map, final C0V0B c0v0b) {
        final Context context = this.LIZ;
        final ?? r3 = new C0V1A(str, str2) { // from class: X.0VFp
            {
                super(26);
            }
        };
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = C0VT7.LIZ("/passport/sms/authorize/");
        HashMap map2 = new HashMap();
        map2.put("mobile", StringUtils.encryptWithXor(str));
        if (!TextUtils.isEmpty("")) {
            map2.put("captcha", "");
        }
        map2.put("code", StringUtils.encryptWithXor(String.valueOf(str2)));
        map2.put("mix_mode", ProfileManager.VERSION);
        map2.put("type", StringUtils.encryptWithXor(String.valueOf(26)));
        map2.put("fixed_mix_mode", ProfileManager.VERSION);
        c801200VOh.LJI(map2, map);
        final C801210VOi c801210VOiLJII = c801200VOh.LJII();
        new C0VRO<C0V19<C798940VFp>>(context, c801210VOiLJII, r3, c0v0b) { // from class: X.0VEt
            public static final /* synthetic */ int LJIILL = 0;
            public final C798940VFp LJIILJJIL;

            @Override // X.C0VRO
            public void onSendEvent(C0V19<C798940VFp> c0v19) {
                C0VRW.onEvent("passport_sms_authorize", null, null, c0v19, this.LJ);
            }

            @Override // X.C0VRO
            public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
                C0V2N.LIZJ(this.LJIILJJIL, jSONObject);
                this.LJIILJJIL.LIZLLL = jSONObject2;
            }

            @Override // X.C0VRO
            public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
                return new C0V19(z, 10003, this.LJIILJJIL);
            }

            @Override // X.C0VRO
            public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                try {
                    C798940VFp c798940VFp = this.LJIILJJIL;
                    jSONObject2.optString("token");
                    c798940VFp.getClass();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.sd.ac.mob4.thr2.MobileQuickAuthThread", "pad", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                this.LJIILJJIL.LIZLLL = jSONObject;
            }

            {
                this.LJIILJJIL = r3;
            }
        }.LJIIJJI();
    }
}
