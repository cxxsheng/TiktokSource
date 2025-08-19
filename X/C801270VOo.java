package X;

import android.content.Context;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.ss.android.token.TTTokenManager;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0VOo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public class C801270VOo implements InterfaceC801320VOt {
    public final /* synthetic */ Map LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ AbsApiCall LIZJ;
    public final /* synthetic */ C0VP6 LIZLLL;
    public final /* synthetic */ C0VP0 LJ;

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0VOr] */
    public final void LIZ(final Object obj, Map map) {
        Map map2 = this.LIZ;
        if (map != null && !map.isEmpty()) {
            if (map2 != null) {
                map2.putAll(map);
                map = map2;
            }
        } else {
            map = map2;
        }
        final Context context = this.LJ.LIZ;
        final String str = this.LIZIZ;
        final ?? r2 = new AbsApiCall<C798910VFm>() { // from class: X.0VOr
            @Override // com.bytedance.sdk.account.api.call.AbsApiCall
            public final void onResponse(BaseApiResponse baseApiResponse) {
                C798910VFm c798910VFm = (C798910VFm) baseApiResponse;
                AbsApiCall absApiCall = this.d.LIZJ;
                if (absApiCall != null) {
                    absApiCall.dispatchOnResponse(c798910VFm);
                }
                if (TTTokenManager.LIZLLL() != null) {
                    TTTokenManager.LIZLLL().LIZIZ(this.d.LIZLLL, c798910VFm, obj);
                }
            }
        };
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = C0VT7.LIZ("/passport/user/logout/");
        c801200VOh.LJ("logout_from", str);
        c801200VOh.LJFF(map);
        final C801210VOi c801210VOiLJII = c801200VOh.LJII();
        new C0VRO<C798910VFm>(context, c801210VOiLJII, str, r2) { // from class: X.0VFS
            public static final /* synthetic */ int LJIILLIIL = 0;
            public final String LJIILJJIL;
            public final C0V2X LJIILL = new C0V2X();

            @Override // X.C0VRO
            public void onSendEvent(C798910VFm c798910VFm) {
                C0VRW.onEvent("passport_logout", null, null, c798910VFm, this.LJ);
            }

            @Override // X.C0VRO
            public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
                C0V2N.LIZ(this.LJIILL, jSONObject);
            }

            @Override // X.C0VRO
            public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                this.LJIILL.LIZLLL = jSONObject.optString("session_key");
            }

            @Override // X.C0VRO
            public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
                C798910VFm c798910VFm = new C798910VFm(z);
                if (!z) {
                    C0V2X c0v2x = this.LJIILL;
                    c798910VFm.error = c0v2x.LIZ;
                    c798910VFm.errorMsg = c0v2x.LIZIZ;
                }
                c798910VFm.LIZ = this.LJIILJJIL;
                return c798910VFm;
            }

            {
                this.LJIILJJIL = str;
            }
        }.LJIIJJI();
    }

    public C801270VOo(C0VP0 c0vp0, Map map, String str, AbsApiCall absApiCall, C0VP6 c0vp6) {
        this.LJ = c0vp0;
        this.LIZ = map;
        this.LIZIZ = str;
        this.LIZJ = absApiCall;
        this.LIZLLL = c0vp6;
    }
}
