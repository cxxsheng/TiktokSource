package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import org.json.JSONObject;

/* renamed from: X.0VEy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C798770VEy extends C0VRO<C0V1J> {
    public static final /* synthetic */ int LJIILLIIL = 0;
    public String LJIILJJIL;
    public JSONObject LJIILL;

    @Override // X.C0VRO
    public void onSendEvent(C0V1J c0v1j) {
        String str;
        if (!TextUtils.isEmpty(c0v1j.mRequestUrl)) {
            if (c0v1j.mRequestUrl.contains(C0VT7.LIZ("/passport/mobile/check_code/"))) {
                str = "passport_mobile_check_code";
            } else {
                str = "passport_email_check_code";
            }
            C0VRW.onEvent(str, null, null, c0v1j, this.LJ);
        }
    }

    @Override // X.C0VRO
    public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
        this.LJIILL = jSONObject2;
    }

    @Override // X.C0VRO
    public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
        this.LJIILJJIL = jSONObject2.optString("ticket");
        this.LJIILL = jSONObject;
    }

    @Override // X.C0VRO
    public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
        C0V1J c0v1j = new C0V1J(z);
        if (z) {
            c0v1j.LIZ = this.LJIILJJIL;
        } else {
            c0v1j.error = c801250VOm.LIZIZ;
            c0v1j.errorMsg = c801250VOm.LIZJ;
        }
        c0v1j.result = this.LJIILL;
        return c0v1j;
    }

    public C798770VEy(Context context, C801210VOi c801210VOi, AbstractC794900V0b abstractC794900V0b) {
        super(context, c801210VOi, abstractC794900V0b);
    }
}
