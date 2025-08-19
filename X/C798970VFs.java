package X;

import android.content.Context;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0VFs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C798970VFs extends C0VRO<C798960VFr> {
    public static final /* synthetic */ int LJIILJJIL = 0;

    @Override // X.C0VRO
    public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
    }

    @Override // X.C0VRO
    public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
    }

    @Override // X.C0VRO
    public void onSendEvent(C798960VFr c798960VFr) {
        C0VRW.onEvent("passport_auth_get_state", null, null, c798960VFr, this.LJ);
    }

    @Override // X.C0VRO
    public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
        C798960VFr c798960VFr = new C798960VFr(z);
        if (z) {
            List<C0VTE> list = c801250VOm.LJIIIIZZ;
            if (list != null && !list.isEmpty()) {
                Iterator<C0VTE> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C0VTE next = it.next();
                    if ("x-tt-passport-auth-state".equals(next.LIZ)) {
                        c798960VFr.LIZ = next.LIZIZ;
                        break;
                    }
                }
            }
            return c798960VFr;
        }
        c798960VFr.error = c801250VOm.LIZIZ;
        c798960VFr.errorMsg = c801250VOm.LIZJ;
        return c798960VFr;
    }

    public C798970VFs(Context context, C801210VOi c801210VOi, AbsApiCall<C798960VFr> absApiCall) {
        super(context, c801210VOi, absApiCall);
    }
}
