package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0VGX, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VGX extends AbsApiCall<C798910VFm> {
    public final /* synthetic */ String c;
    public final /* synthetic */ Map d = null;
    public final /* synthetic */ AbsApiCall e;
    public final /* synthetic */ C798740VEv f;

    @Override // com.bytedance.sdk.account.api.call.AbsApiCall
    public final void onResponse(BaseApiResponse baseApiResponse) {
        C0VGZ c0vgz = new C0VGZ(baseApiResponse, "logout", this.c);
        if (c0vgz.LIZIZ == 1 && !TextUtils.isEmpty(c0vgz.LIZJ)) {
            LIZ(c0vgz.LIZJ, this.d, this.e);
        } else if (c0vgz.LIZIZ == 2) {
            this.f.LJJIJ(new AbsApiCall<C798860VFh>() { // from class: X.0VGb
                @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                public final void onResponse(BaseApiResponse baseApiResponse2) {
                    C0VGX c0vgx = this.c;
                    c0vgx.e.onResponse(new C0VGZ(baseApiResponse2, "logout_all", c0vgx.c));
                }
            });
        } else {
            this.e.onResponse(c0vgz);
        }
    }

    public C0VGX(C798740VEv c798740VEv, String str, C799050VGa c799050VGa) {
        this.f = c798740VEv;
        this.c = str;
        this.e = c799050VGa;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0VGY] */
    public final void LIZ(String str, final Map<String, String> map, final AbsApiCall<C0VGZ> absApiCall) {
        C798740VEv c798740VEv = this.f;
        final ?? r3 = new C0VGR() { // from class: X.0VGY
            @Override // X.AbstractC795540V2n
            public final void LJFF(BaseApiResponse baseApiResponse) {
                absApiCall.onResponse(new C0VGZ(baseApiResponse, "switch", this.e.c));
            }

            @Override // X.AbstractC795540V2n
            public final void LIZLLL(BaseApiResponse baseApiResponse, int i) {
                C0VGZ c0vgz = new C0VGZ(baseApiResponse, "switch", this.e.c);
                if (!TextUtils.isEmpty(c0vgz.LIZJ)) {
                    this.e.LIZ(c0vgz.LIZJ, map, absApiCall);
                } else {
                    absApiCall.onResponse(c0vgz);
                }
            }
        };
        final Context context = c798740VEv.LIZ;
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = C0VT7.LIZ("/passport/account/switch/");
        c801200VOh.LJ("sec_to_user_id", str);
        c801200VOh.LJFF(map);
        final C801210VOi c801210VOiLJII = c801200VOh.LJII();
        new C0VRO<C0VGU>(context, c801210VOiLJII, r3) { // from class: X.0VGT
            public static final /* synthetic */ int LJIILL = 0;
            public C810030VjK LJIILJJIL;

            @Override // X.C0VRO
            public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
            }

            @Override // X.C0VRO
            public void onSendEvent(C0VGU c0vgu) {
                C0VRW.onEvent("passport_account_switch", null, null, c0vgu, this.LJ);
            }

            @Override // X.C0VRO
            public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                this.LJIILJJIL = C0V2T.LIZJ(jSONObject, jSONObject2);
            }

            @Override // X.C0VRO
            public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
                C0VGU c0vgu = new C0VGU(z);
                if (z) {
                    c0vgu.LIZ = this.LJIILJJIL;
                    return c0vgu;
                }
                c0vgu.error = c801250VOm.LIZIZ;
                c0vgu.errorMsg = c801250VOm.LIZJ;
                return c0vgu;
            }
        }.LJIIJJI();
    }
}
