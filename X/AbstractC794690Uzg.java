package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.ss.android.ugc.aweme.account.business.network.transformer.login.OneKeyLoginTransformer$subscribe$oneKeyLoginAdapter$1;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Uzg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC794690Uzg extends AbstractC794700Uzh implements C0V0Y {
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public final C0V0G LJ;

    @Override // X.C0V0Y
    public final void LIZIZ() {
    }

    public AbstractC794690Uzg(Context context) {
        context.getApplicationContext();
        this.LJ = C798630VEk.LIZ();
    }

    @Override // X.C0VIV
    public final void LJ(C0V1C c0v1c) throws JSONException, NumberFormatException {
        AbstractC794700Uzh.LJI(c0v1c);
        ((OneKeyLoginTransformer$subscribe$oneKeyLoginAdapter$1) this).LJII(c0v1c);
    }

    @Override // X.C0VIV
    public final void LIZ(Bundle bundle) {
        this.LIZIZ = bundle.getString("access_token");
        this.LIZJ = bundle.getString("carrier_from");
        this.LIZLLL = bundle.getString("carrier_app_id");
        this.LJ.LJJIIZ(this.LIZIZ, this.LIZJ, this.LIZLLL, this.LIZ, new AbstractC794720Uzj() { // from class: X.0Uzf
            @Override // X.AbstractC795540V2n
            public final void LJFF(BaseApiResponse baseApiResponse) {
                ((OneKeyLoginTransformer$subscribe$oneKeyLoginAdapter$1) this.c).LJIIIIZZ((C795040V0p) baseApiResponse);
            }

            @Override // X.AbstractC795540V2n
            public final void LIZLLL(BaseApiResponse baseApiResponse, int i) throws JSONException, NumberFormatException {
                AbstractC794690Uzg abstractC794690Uzg = this.c;
                C794710Uzi c794710Uzi = new C794710Uzi();
                c794710Uzi.LJIIIZ = baseApiResponse;
                c794710Uzi.LJIIIIZZ = 4;
                c794710Uzi.LIZJ = String.valueOf(baseApiResponse.error);
                c794710Uzi.LIZLLL = baseApiResponse.errorMsg;
                JSONObject jSONObject = baseApiResponse.result;
                if (jSONObject != null) {
                    c794710Uzi.LJI = jSONObject.optJSONObject("data");
                }
                ((OneKeyLoginTransformer$subscribe$oneKeyLoginAdapter$1) abstractC794690Uzg).LJII(c794710Uzi);
            }
        });
    }
}
