package X;

import android.text.TextUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import org.json.JSONObject;

/* renamed from: X.0IZd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C472780IZd {
    public static JSONObject LIZ(String str) {
        return ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson(str);
    }

    public static JSONObject LIZIZ(String str) {
        JSONObject jSONObjectLIZ = LIZ(str);
        if (jSONObjectLIZ != null && jSONObjectLIZ.keys().hasNext()) {
            return jSONObjectLIZ;
        }
        return LIZLLL(str);
    }

    public static JSONObject LIZJ(String str) {
        JSONObject jSONObjectLIZLLL = LIZLLL(str);
        if (jSONObjectLIZLLL != null && jSONObjectLIZLLL.length() != 0) {
            return jSONObjectLIZLLL;
        }
        return LIZ(str);
    }

    public static JSONObject LIZLLL(String str) {
        HostAppInfoUtil.getHostApplication();
        JSONObject jSONObjectLJIIIIZZ = C485420Iu1.LJIIIIZZ();
        if (jSONObjectLJIIIIZZ == null) {
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            return jSONObjectLJIIIIZZ;
        }
        return jSONObjectLJIIIIZZ.optJSONObject(str);
    }
}
