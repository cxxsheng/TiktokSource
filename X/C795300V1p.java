package X;

import android.text.TextUtils;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* renamed from: X.0V1p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C795300V1p extends AbsApiCall<C795340V1t> {
    public final WeakReference<InterfaceC795310V1q> c;

    public C795300V1p(InterfaceC795310V1q interfaceC795310V1q) {
        this.c = new WeakReference<>(interfaceC795310V1q);
    }

    @Override // com.bytedance.sdk.account.api.call.AbsApiCall
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final void onResponse(C795340V1t c795340V1t) {
        if (c795340V1t.success) {
            if (this.c.get() != null) {
                InterfaceC795310V1q interfaceC795310V1q = this.c.get();
                C810030VjK c810030VjK = c795340V1t.LIZ;
                interfaceC795310V1q.LLLLLLZ(c810030VjK, c810030VjK.LJIILJJIL);
                return;
            }
            return;
        }
        if (this.c.get() == null) {
            return;
        }
        String strOptString = c795340V1t.LIZLLL;
        JSONObject jSONObject = c795340V1t.result;
        if (jSONObject != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (TextUtils.isEmpty(strOptString) && jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("profile_key")) {
                strOptString = jSONObjectOptJSONObject.optString("profile_key", "");
            }
        }
        this.c.get().W1(c795340V1t.error, c795340V1t.errorMsg, c795340V1t.LIZIZ, strOptString, c795340V1t);
    }
}
