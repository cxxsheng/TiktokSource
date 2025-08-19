package X;

import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;

/* renamed from: X.0V2n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC795540V2n<T extends BaseApiResponse> extends AbsApiCall<T> {
    public String LIZ(T t2) {
        return null;
    }

    public boolean LIZIZ(T t2) {
        return false;
    }

    public boolean LIZJ(T t2) {
        return false;
    }

    public abstract void LIZLLL(T t2, int i);

    public void LJ(BaseApiResponse baseApiResponse) {
    }

    public abstract void LJFF(T t2);

    @Override // com.bytedance.sdk.account.api.call.AbsApiCall
    public final void onResponse(T t2) {
        if (t2.success) {
            LJFF(t2);
            return;
        }
        if (LIZIZ(t2)) {
            if (LIZJ(t2)) {
                LIZ(t2);
                LJ(t2);
                return;
            } else {
                LIZLLL(t2, t2.error);
                return;
            }
        }
        LIZLLL(t2, t2.error);
    }
}
