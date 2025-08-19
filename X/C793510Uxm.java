package X;

import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.network.transformer.IntegratedLoginTransformer;
import io.reactivex.MaybeEmitter;
import org.json.JSONObject;

/* renamed from: X.0Uxm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C793510Uxm extends AbsApiCall<CommonRequestResponse> {
    public final /* synthetic */ MaybeEmitter<CommonRequestResponse> c;
    public final /* synthetic */ IntegratedLoginTransformer d;

    @Override // com.bytedance.sdk.account.api.call.AbsApiCall
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final void onResponse(CommonRequestResponse commonRequestResponse) {
        C793560Uxr c793560Uxr;
        C793560Uxr c793560Uxr2;
        C793560Uxr c793560Uxr3;
        C797960VBv c797960VBv;
        C797950VBu c797950VBu = C798360VDj.LIZIZ;
        c797950VBu.LJ();
        if (c797950VBu.LIZJ && (c793560Uxr3 = c797950VBu.LJI) != null && (c797960VBv = c797950VBu.LJIIIIZZ) != null) {
            c797960VBv.LIZLLL = (System.currentTimeMillis() - c797950VBu.LIZ) - c793560Uxr3.LIZ;
        }
        if (commonRequestResponse != null) {
            if (commonRequestResponse.success) {
                this.c.onSuccess(commonRequestResponse);
                C798490VDw.LIZ.getClass();
                C798490VDw.LIZ(true);
            } else {
                C798490VDw c798490VDw = C798490VDw.LIZ;
                int i = commonRequestResponse.error;
                c798490VDw.getClass();
                C798490VDw.LJII = Integer.valueOf(i);
                if (c797950VBu.LIZJ && (c793560Uxr2 = c797950VBu.LJI) != null) {
                    c793560Uxr2.LJ = 0;
                }
                MaybeEmitter<CommonRequestResponse> maybeEmitter = this.c;
                int i2 = commonRequestResponse.error;
                String str = commonRequestResponse.errorMsg;
                if (str == null) {
                    str = "";
                }
                C793370UxY c793370UxY = this.d.LIZIZ;
                Scene scene = c793370UxY.LIZ;
                Step step = c793370UxY.LIZIZ;
                JSONObject jSONObject = commonRequestResponse.data;
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                maybeEmitter.onError(new NetworkException(i2, str, scene, step, jSONObject, commonRequestResponse));
            }
        } else {
            C798490VDw.LIZ.getClass();
            C798490VDw.LJII = -1;
            if (c797950VBu.LIZJ && (c793560Uxr = c797950VBu.LJI) != null) {
                c793560Uxr.LJ = 0;
            }
            MaybeEmitter<CommonRequestResponse> maybeEmitter2 = this.c;
            C793500Uxl c793500Uxl = NetworkException.Companion;
            C793370UxY c793370UxY2 = this.d.LIZIZ;
            Scene scene2 = c793370UxY2.LIZ;
            Step step2 = c793370UxY2.LIZIZ;
            c793500Uxl.getClass();
            maybeEmitter2.onError(C793500Uxl.LIZ(scene2, step2));
        }
        this.c.onComplete();
    }

    public C793510Uxm(MaybeEmitter<CommonRequestResponse> maybeEmitter, IntegratedLoginTransformer integratedLoginTransformer) {
        this.c = maybeEmitter;
        this.d = integratedLoginTransformer;
    }
}
