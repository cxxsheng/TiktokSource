package X;

import com.bytedance.sdk.account.api.call.BaseApiResponse;
import java.util.Map;

/* renamed from: X.0VOp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C801280VOp implements C0VIO {
    public final /* synthetic */ boolean LIZ;
    public final /* synthetic */ BaseApiResponse LIZIZ;
    public final /* synthetic */ C0VRO LIZJ;

    public C801280VOp(C0VRO c0vro, boolean z, BaseApiResponse baseApiResponse) {
        this.LIZJ = c0vro;
        this.LIZ = z;
        this.LIZIZ = baseApiResponse;
    }

    public final void LIZ(Map map, boolean z, boolean z2) {
        C0VRO c0vro = this.LIZJ;
        C0VRQ c0vrq = c0vro.LJFF;
        boolean z3 = c0vrq.LIZ;
        if (z3) {
            c0vrq.LJII = true;
        }
        if (z && z2) {
            if (z3) {
                c0vrq.LJIIIIZZ = true;
            }
            if (map != null && !map.isEmpty()) {
                C0VRO c0vro2 = this.LIZJ;
                C801210VOi c801210VOi = c0vro2.LIZIZ;
                Map<String, String> map2 = c801210VOi.LIZJ;
                if (map2 != null) {
                    map2.putAll(map);
                } else {
                    C801200VOh c801200VOh = new C801200VOh(c801210VOi);
                    c801200VOh.LJFF(map);
                    c0vro2.LIZIZ = c801200VOh.LIZIZ();
                }
            }
            C0VRO c0vro3 = this.LIZJ;
            c0vro3.LIZJ = new C801250VOm(c0vro3.LIZIZ);
            c0vro3.LJIIJJI();
            return;
        }
        if (!this.LIZ && c0vro.LJIILIIL(this.LIZIZ, true)) {
            return;
        }
        BaseApiResponse baseApiResponse = this.LIZIZ;
        baseApiResponse.error = -1008;
        baseApiResponse.errorMsg = "";
        this.LIZJ.LJI(baseApiResponse);
    }
}
