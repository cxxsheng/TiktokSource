package X;

import com.minigame.merge.miniapp.settings.keys.GameSettings;
import org.json.JSONObject;

/* renamed from: X.0x45, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1808940x45 {
    public static int LIZ() {
        JSONObject jSONObjectLIZLLL = C472780IZd.LIZLLL(GameSettings.TT_TMA_SWITCH.toString());
        if (jSONObjectLIZLLL == null) {
            return 20;
        }
        return jSONObjectLIZLLL.optInt("aweRankListNumPerPage", 20);
    }
}
