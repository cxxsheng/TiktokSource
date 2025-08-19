package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0VEp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C798680VEp extends C0VRO<C795050V0q> {
    public static final /* synthetic */ int LJIILL = 0;
    public final C798790VFa LJIILJJIL;

    @Override // X.C0VRO
    public void onSendEvent(C795050V0q c795050V0q) {
        C0VRW.onEvent("passport_mobile_validate_code_v1", null, null, c795050V0q, this.LJ);
    }

    public static Map<String, String> LJIILJJIL(C798790VFa c798790VFa) {
        HashMap map = new HashMap();
        String str = ProfileManager.VERSION;
        map.put("mix_mode", ProfileManager.VERSION);
        map.put("fixed_mix_mode", ProfileManager.VERSION);
        map.put("code", StringUtils.encryptWithXor(Uri.encode(c798790VFa.LJFF)));
        map.put("type", StringUtils.encryptWithXor(String.valueOf(c798790VFa.LJII)));
        if (!c798790VFa.LJI) {
            str = "0";
        }
        map.put("need_ticket", str);
        int i = c798790VFa.LJIIIIZZ;
        if (i > 0) {
            map.put(Scene.SCENE_SERVICE, String.valueOf(i));
        }
        if (!TextUtils.isEmpty(c798790VFa.LJIIIZ)) {
            map.put("shark_ticket", c798790VFa.LJIIIZ);
        }
        return map;
    }

    @Override // X.C0VRO
    public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
        C0V2N.LIZ(this.LJIILJJIL, jSONObject);
    }

    @Override // X.C0VRO
    public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 != null) {
            this.LJIILJJIL.LJ = jSONObject2.optString("ticket", "");
        }
    }

    @Override // X.C0VRO
    public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
        C795050V0q c795050V0q = new C795050V0q(z);
        if (z) {
            c795050V0q.LIZ = this.LJIILJJIL.LJ;
            return c795050V0q;
        }
        C798790VFa c798790VFa = this.LJIILJJIL;
        c795050V0q.error = c798790VFa.LIZ;
        c795050V0q.errorMsg = c798790VFa.LIZIZ;
        return c795050V0q;
    }

    public C798680VEp(Context context, C801210VOi c801210VOi, C798790VFa c798790VFa, AbstractC794490UzM abstractC794490UzM) {
        super(context, c801210VOi, abstractC794490UzM);
        this.LJIILJJIL = c798790VFa;
    }
}
