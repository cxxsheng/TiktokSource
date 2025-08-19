package X;

import com.bytedance.android.btm.api.model.EventModelV3;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import org.json.JSONObject;

/* renamed from: X.1Ezg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2303731Ezg {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        if (BtmSetting.LIZLLL.LIZIZ().LIZJ().LJJIJ().LJ() == 1) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(JSONObject jSONObject) {
        C2303321Ez1.LJFF.LIZ().onEventV3(new EventModelV3("source_btm_token_procedure", jSONObject));
    }
}
