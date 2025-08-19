package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.ss.android.account.TTAccountInit;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0VEu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C798730VEu implements InterfaceC793940UyT {
    public static volatile C798730VEu LIZIZ;
    public final Context LIZ = TTAccountInit.getConfig().getApplicationContext();

    public static InterfaceC793940UyT LIZ() {
        if (LIZIZ == null) {
            synchronized (C798730VEu.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C798730VEu();
                }
            }
        }
        return LIZIZ;
    }

    @Override // X.InterfaceC793940UyT
    public final void LJIIIIZZ(String str, C793930UyS c793930UyS) {
        C798670VEo.LJIILJJIL(this.LIZ, str, null, c793930UyS).LJIIJJI();
    }

    @Override // X.InterfaceC793940UyT
    public final void LJII(String str, Map map, C793930UyS c793930UyS) {
        C798670VEo.LJIILJJIL(this.LIZ, str, map, c793930UyS).LJIIJJI();
    }

    @Override // X.InterfaceC793940UyT
    public final void LJJIIZI(String str, Map map, final C793900UyP c793900UyP) {
        final Context context = this.LIZ;
        C801200VOh c801200VOh = new C801200VOh();
        HashMap map2 = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map2.put("service", str);
        }
        if (!TextUtils.isEmpty(null)) {
            map2.put(MiPushMessage.KEY_EXTRA, null);
        }
        map2.put(Scene.SCENE_SERVICE, String.valueOf(0));
        c801200VOh.LJI(map2, map);
        c801200VOh.LIZ = C0VT7.LIZ("/passport/mobile/get_qrcode/");
        final C801210VOi c801210VOiLIZLLL = c801200VOh.LIZLLL();
        new C0VRO(context, c801210VOiLIZLLL, c793900UyP) { // from class: X.0VEw
            public static final /* synthetic */ int LJIILL = 0;
            public C0V2G LJIILJJIL;

            @Override // X.C0VRO
            public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
            }

            @Override // X.C0VRO
            public void onSendEvent(BaseApiResponse baseApiResponse) {
                C0VRW.onEvent("passport_mobile_get_qrcode", null, null, baseApiResponse, this.LJ);
            }

            @Override // X.C0VRO
            public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
                C0V2G c0v2g = this.LJIILJJIL;
                if (c0v2g == null) {
                    c0v2g = new C0V2G(z, 10018);
                } else {
                    c0v2g.success = z;
                }
                if (!z) {
                    c0v2g.error = c801250VOm.LIZIZ;
                    c0v2g.errorMsg = c801250VOm.LIZJ;
                }
                return c0v2g;
            }

            @Override // X.C0VRO
            public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                C0V2G c0v2g = new C0V2G(true, 10018);
                this.LJIILJJIL = c0v2g;
                c0v2g.result = jSONObject;
                c0v2g.LIZ = jSONObject2.optString("qrcode");
                C0V2G c0v2g2 = this.LJIILJJIL;
                jSONObject2.optString("qrcode_index_url");
                c0v2g2.getClass();
                this.LJIILJJIL.LIZIZ = jSONObject2.optString("token");
                C0V2G c0v2g3 = this.LJIILJJIL;
                jSONObject2.optString("app_name");
                c0v2g3.getClass();
                C0V2G c0v2g4 = this.LJIILJJIL;
                jSONObject2.optString("web_name");
                c0v2g4.getClass();
                C0V2G c0v2g5 = this.LJIILJJIL;
                jSONObject2.optLong("expire_time");
                c0v2g5.getClass();
                C0V2G c0v2g6 = this.LJIILJJIL;
                jSONObject2.optBoolean("is_frontier");
                c0v2g6.getClass();
                C0V2G c0v2g7 = this.LJIILJJIL;
                jSONObject2.optJSONObject("frontier_params");
                c0v2g7.getClass();
            }
        }.LJIIJJI();
    }
}
