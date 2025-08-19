package X;

import com.bytedance.android.ec.core.address.api.AddressItemVO;
import com.bytedance.android.ec.core.address.api.RecommendAddressConfig;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GbI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2339571GbI {
    public long LIZ = C2339531GbE.LJIIIZ() + 1800;
    public volatile JSONObject LIZIZ = null;
    public AddressItemVO LIZJ;

    public final void LIZ() {
        this.LIZJ = null;
        this.LIZIZ = null;
    }

    public final JSONObject LIZIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("invalid_time", this.LIZ);
        jSONObject.put("address", this.LIZIZ);
        return jSONObject;
    }

    public final void LIZJ(AddressItemVO addressItemVO) {
        JSONObject addressVO;
        RecommendAddressConfig config;
        if (addressItemVO != null) {
            addressVO = addressItemVO.getAddressVO();
        } else {
            addressVO = null;
        }
        this.LIZIZ = addressVO;
        if (addressItemVO != null && (config = addressItemVO.getConfig()) != null) {
            this.LIZ = config.getInvalidTime();
        }
        this.LIZJ = addressItemVO;
    }
}
