package X;

import android.content.Context;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.ss.android.account.TTAccountInit;
import java.util.ArrayList;
import org.json.JSONObject;

/* renamed from: X.0VGo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C799190VGo extends C0VRO<C0VGV> {
    public C0VGV LJIILJJIL;

    @Override // X.C0VRO
    public void onSendEvent(C0VGV c0vgv) {
        C0VRW.onEvent("passport_account_info", null, null, c0vgv, this.LJ);
    }

    @Override // X.C0VRO
    public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
        C0VGV c0vgv = new C0VGV(true);
        this.LJIILJJIL = c0vgv;
        c0vgv.result = jSONObject;
        c0vgv.LIZ = C0V2T.LIZJ(jSONObject, jSONObject2);
    }

    @Override // X.C0VRO
    public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
        C0VGV c0vgv = this.LJIILJJIL;
        if (c0vgv == null) {
            c0vgv = new C0VGV(z);
        } else {
            c0vgv.success = z;
        }
        if (!z) {
            c0vgv.error = c801250VOm.LIZIZ;
            c0vgv.errorMsg = c801250VOm.LIZJ;
        }
        return c0vgv;
    }

    @Override // X.C0VRO
    public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
        C0VGV c0vgv = new C0VGV(false);
        this.LJIILJJIL = c0vgv;
        c0vgv.result = jSONObject2;
        if (jSONObject.has("name")) {
            C0VGV c0vgv2 = this.LJIILJJIL;
            jSONObject.optString("name");
            c0vgv2.getClass();
        } else {
            if (!jSONObject.has("error_name")) {
                return;
            }
            C0VGV c0vgv3 = this.LJIILJJIL;
            jSONObject.optString("error_name");
            c0vgv3.getClass();
        }
    }

    public C799190VGo(Context context, C801210VOi c801210VOi, C0VGQ c0vgq) {
        super(context, c801210VOi, c0vgq);
    }

    public static C799190VGo LJIILJJIL(Context context, String str, C0VGQ c0vgq) {
        C0VTE c0vteLIZ;
        if (TTAccountInit.LIZLLL != null) {
            c0vteLIZ = ((C0VOV) TTAccountInit.LIZLLL).LIZ();
        } else {
            c0vteLIZ = null;
        }
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LJ(Scene.SCENE_SERVICE, str);
        c801200VOh.LIZ = C0VT7.LIZ("/passport/account/info/v2/");
        if (c0vteLIZ != null) {
            if (c801200VOh.LIZLLL == null) {
                c801200VOh.LIZLLL = new ArrayList();
            }
            c801200VOh.LIZLLL.add(c0vteLIZ);
        }
        return new C799190VGo(context, c801200VOh.LIZLLL(), c0vgq);
    }
}
