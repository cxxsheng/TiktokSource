package X;

import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;

/* renamed from: X.0V1s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC795330V1s extends AbsApiCall<C795340V1t> {
    public abstract void LIZ(C795340V1t c795340V1t);

    public abstract void LIZIZ(C795340V1t c795340V1t, String str);

    public abstract void LIZJ(C795340V1t c795340V1t);

    @Override // com.bytedance.sdk.account.api.call.AbsApiCall
    public final void onResponse(BaseApiResponse baseApiResponse) {
        C795340V1t c795340V1t = (C795340V1t) baseApiResponse;
        if (c795340V1t.success) {
            LIZJ(c795340V1t);
            return;
        }
        if (c795340V1t.isBindExist()) {
            if (c795340V1t.LIZJ != null) {
                LIZIZ(c795340V1t, c795340V1t.LIZIZ);
                return;
            } else {
                LIZ(c795340V1t);
                return;
            }
        }
        LIZ(c795340V1t);
    }
}
