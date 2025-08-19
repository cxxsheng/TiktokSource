package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.ss.android.account.TTAccountInit;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0VEr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C798700VEr implements C0VLQ {
    public static volatile C798700VEr LIZIZ;
    public final Context LIZ = TTAccountInit.getConfig().getApplicationContext();

    public static C798700VEr LIZIZ() {
        if (LIZIZ == null) {
            synchronized (C798700VEr.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C798700VEr();
                }
            }
        }
        return LIZIZ;
    }

    @Override // X.C0VLQ
    public final void LIZ(final AbstractC799030VFy abstractC799030VFy) {
        final Context context = this.LIZ;
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = C0VT7.LIZ("/passport/vcd/get_auth_account/");
        final C801210VOi c801210VOiLIZLLL = c801200VOh.LIZLLL();
        new C0VRO<C799020VFx>(context, c801210VOiLIZLLL, abstractC799030VFy) { // from class: X.0VFw
            public static final /* synthetic */ int LJIILL = 0;
            public C799020VFx LJIILJJIL;

            @Override // X.C0VRO
            public void onSendEvent(C799020VFx c799020VFx) {
                C0VRW.onEvent("passport_vcd_get_auth_account", null, null, c799020VFx, this.LJ);
            }

            @Override // X.C0VRO
            public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
                C799020VFx c799020VFx = new C799020VFx(false);
                this.LJIILJJIL = c799020VFx;
                c799020VFx.result = jSONObject2;
            }

            @Override // X.C0VRO
            public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
                C799020VFx c799020VFx = this.LJIILJJIL;
                if (c799020VFx == null) {
                    c799020VFx = new C799020VFx(z);
                }
                if (!z) {
                    c799020VFx.error = c801250VOm.LIZIZ;
                    c799020VFx.errorMsg = c801250VOm.LIZJ;
                }
                return c799020VFx;
            }

            @Override // X.C0VRO
            public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                this.LJIILJJIL = new C799020VFx(true);
                jSONObject2.optString("login_way");
                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("current_user");
                JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("can_switch_user");
                if (jSONObjectOptJSONObject != null) {
                    this.LJIILJJIL.LIZ = C0V2T.LIZJ(jSONObject, jSONObjectOptJSONObject);
                }
                if (jSONObjectOptJSONObject2 != null) {
                    this.LJIILJJIL.LIZIZ = C0V2T.LIZJ(jSONObject, jSONObjectOptJSONObject2);
                }
                this.LJIILJJIL.result = jSONObject;
            }
        }.LJIIJJI();
    }

    @Override // X.C0VLQ
    public final void LJJIJL(long j, Map map, final C801490VPk c801490VPk) {
        final Context context = this.LIZ;
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = C0VT7.LIZ("/passport/vcd/switch_account/");
        c801200VOh.LJ("switch_user_aid", String.valueOf(j));
        c801200VOh.LJFF(map);
        final C801210VOi c801210VOiLJII = c801200VOh.LJII();
        new C0VRO<C795340V1t>(context, c801210VOiLJII, c801490VPk) { // from class: X.0VFP
            public static final /* synthetic */ int LJIILL = 0;
            public C795340V1t LJIILJJIL;

            @Override // X.C0VRO
            public void onSendEvent(C795340V1t c795340V1t) {
                C0VRW.onEvent("passport_vcd_switch_account", null, null, c795340V1t, this.LJ);
            }

            @Override // X.C0VRO
            public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
                C795340V1t c795340V1t = new C795340V1t(false, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
                this.LJIILJJIL = c795340V1t;
                c795340V1t.result = jSONObject2;
            }

            @Override // X.C0VRO
            public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                C795340V1t c795340V1t = new C795340V1t(true, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
                this.LJIILJJIL = c795340V1t;
                c795340V1t.result = jSONObject;
                c795340V1t.LIZ = C0V2T.LIZJ(jSONObject, jSONObject2);
            }

            @Override // X.C0VRO
            public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
                C795340V1t c795340V1t = this.LJIILJJIL;
                if (c795340V1t == null) {
                    c795340V1t = new C795340V1t(z, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
                }
                if (!z) {
                    c795340V1t.error = c801250VOm.LIZIZ;
                    c795340V1t.errorMsg = c801250VOm.LIZJ;
                }
                return c795340V1t;
            }
        }.LJIIJJI();
    }

    @Override // X.C0VLQ
    public final void LIZJ(Long l, Boolean bool, String str, final C808450Vgm c808450Vgm) {
        final Context context = this.LIZ;
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = C0VT7.LIZ("/user/vcd/authorize/");
        HashMap map = new HashMap();
        if (l != null) {
            map.put("secondary_user_id", String.valueOf(l));
        }
        if (bool != null) {
            map.put("unbind", String.valueOf(bool));
        }
        if (!TextUtils.isEmpty(str)) {
            map.put("scope", str);
        }
        c801200VOh.LJFF(map);
        final C801210VOi c801210VOiLJII = c801200VOh.LJII();
        new C0VRO<BaseApiResponse>(context, c801210VOiLJII, c808450Vgm) { // from class: X.0VFV
            public static final /* synthetic */ int LJIILL = 0;
            public JSONObject LJIILJJIL;

            @Override // X.C0VRO
            public void onSendEvent(BaseApiResponse baseApiResponse) {
                C0VRW.onEvent("user_vcd_authorize", null, null, baseApiResponse, this.LJ);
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
                BaseApiResponse baseApiResponse = new BaseApiResponse(z, 2005);
                if (!z) {
                    baseApiResponse.error = c801250VOm.LIZIZ;
                    baseApiResponse.errorMsg = c801250VOm.LIZJ;
                }
                baseApiResponse.result = this.LJIILJJIL;
                return baseApiResponse;
            }
        }.LJIIJJI();
    }
}
