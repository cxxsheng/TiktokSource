package X;

import com.bytedance.android.livesdkapi.paramtransfer.utils.BusinessParamsType;
import org.json.JSONException;

/* renamed from: X.0a1K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C923110a1K extends C534570Kr6 {
    @Override // com.bytedance.android.livesdkapi.paramtransfer.produce.BaseRoomParamsProducer
    public final String LIZJ() {
        return C0BO1.LIZ(BusinessParamsType.LIVE_COMMUNITY_PARAMS);
    }

    @Override // com.bytedance.android.livesdkapi.paramtransfer.produce.BaseRoomParamsProducer
    public final void LJIIJ() throws JSONException {
        C534570Kr6.LJIILIIL(this.LJ, this.LIZLLL.toString(), "live_community_params", "entrance");
    }

    public C923110a1K(Object obj) {
        super(obj);
    }
}
