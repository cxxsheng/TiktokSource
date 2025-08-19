package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import org.json.JSONObject;

/* renamed from: X.0VEs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C798710VEs extends C0VRO<C795380V1x> {
    public static final /* synthetic */ int LJIJ = 0;
    public final String LJIILJJIL;
    public final C0V2X LJIILL;
    public C810030VjK LJIILLIIL;
    public JSONObject LJIIZILJ;

    @Override // X.C0VRO
    public void onSendEvent(C795380V1x c795380V1x) {
        if (!TextUtils.isEmpty(this.LJIILJJIL)) {
            if (this.LJIILJJIL.equals("mobile")) {
                C0VRW.onEvent("passport_mobile_reset_password", "mobile", "ticket", c795380V1x, this.LJ);
            } else {
                if (!this.LJIILJJIL.equals("email")) {
                    return;
                }
                C0VRW.onEvent("passport_email_reset_password", "email", "ticket", c795380V1x, this.LJ);
            }
        }
    }

    @Override // X.C0VRO
    public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
        this.LJIIZILJ = jSONObject2;
        C0V2N.LIZ(this.LJIILL, jSONObject);
    }

    @Override // X.C0VRO
    public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
        this.LJIILLIIL = C0V2T.LIZJ(jSONObject, jSONObject2);
        this.LJIIZILJ = jSONObject;
    }

    @Override // X.C0VRO
    public final BaseApiResponse LJIIL(final boolean z, C801250VOm c801250VOm) {
        C795340V1t c795340V1t = new C795340V1t(z) { // from class: X.0V1x
        };
        if (z) {
            c795340V1t.LIZ = this.LJIILLIIL;
        } else {
            c795340V1t.error = c801250VOm.LIZIZ;
            c795340V1t.errorMsg = c801250VOm.LIZJ;
        }
        c795340V1t.result = this.LJIIZILJ;
        return c795340V1t;
    }

    public C798710VEs(Context context, C801210VOi c801210VOi, String str, C0V0O c0v0o) {
        super(context, c801210VOi, c0v0o);
        this.LJIILJJIL = "";
        this.LJIILJJIL = str;
        this.LJIILL = new C0V2X();
    }
}
