package X;

import android.content.Context;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.ss.android.account.TTAccountInit;
import com.ss.android.token.TTTokenManager;
import java.util.ArrayList;
import org.json.JSONObject;

/* renamed from: X.0VRT, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VRT extends C0VRO<C801910VRa> {
    public static String LJIILL;
    public static String LJIILLIIL;
    public C801910VRa LJIILJJIL;

    /* JADX WARN: Removed duplicated region for block: B:19:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    @Override // X.C0VRO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onSendEvent(X.C801910VRa r17) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0VRT.onSendEvent(X.0VRa):void");
    }

    @Override // X.C0VRO
    public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
        C801910VRa c801910VRa = new C801910VRa(true);
        this.LJIILJJIL = c801910VRa;
        c801910VRa.result = jSONObject;
    }

    @Override // X.C0VRO
    public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
        C801910VRa c801910VRa = new C801910VRa(false);
        this.LJIILJJIL = c801910VRa;
        c801910VRa.result = jSONObject2;
        c801910VRa.LIZ = jSONObject.optString("error_name");
    }

    @Override // X.C0VRO
    public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
        C801910VRa c801910VRa = this.LJIILJJIL;
        if (c801910VRa == null) {
            c801910VRa = new C801910VRa(z);
        } else {
            c801910VRa.success = z;
        }
        if (!z) {
            c801910VRa.error = c801250VOm.LIZIZ;
            c801910VRa.errorMsg = c801250VOm.LIZJ;
        }
        return c801910VRa;
    }

    public C0VRT(Context context, C801210VOi c801210VOi, C0VGS c0vgs) {
        super(context, c801210VOi, c0vgs);
    }

    public static C0VRT LJIILJJIL(Context context, String str, C0VGS c0vgs) {
        C0VTE c0vteLIZ;
        LJIILL = C810020VjJ.LJIILJJIL(TTAccountInit.getConfig().getApplicationContext()).getSecUserId();
        LJIILLIIL = TTTokenManager.LJFF();
        if (TTAccountInit.LIZLLL != null) {
            c0vteLIZ = ((C0VOV) TTAccountInit.LIZLLL).LIZ();
        } else {
            c0vteLIZ = null;
        }
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = str;
        if (c0vteLIZ != null) {
            if (c801200VOh.LIZLLL == null) {
                c801200VOh.LIZLLL = new ArrayList();
            }
            c801200VOh.LIZLLL.add(c0vteLIZ);
        }
        return new C0VRT(context, c801200VOh.LIZLLL(), c0vgs);
    }
}
