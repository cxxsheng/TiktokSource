package X;

import android.text.TextUtils;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0JAj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C491820JAj {
    public final String LIZ;
    public final boolean LIZIZ;
    public final List<String> LIZJ = new ArrayList();
    public final long LIZLLL;
    public final long LJ;

    public C491820JAj() {
        HostAppInfoUtil.getHostApplication();
        JSONObject jSONObjectLIZLLL = C485420Iu1.LIZLLL(GameSettings.BDP_FAVORITES);
        if (jSONObjectLIZLLL != null) {
            this.LIZ = jSONObjectLIZLLL.optString("tip_str");
            this.LIZIZ = jSONObjectLIZLLL.optInt("enable_cp_tip_str", 0) != 0;
            JSONArray jSONArrayOptJSONArray = jSONObjectLIZLLL.optJSONArray("feed_scene_list");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    ((ArrayList) this.LIZJ).add(jSONArrayOptJSONArray.optString(i));
                }
            }
            JSONObject jSONObjectOptJSONObject = jSONObjectLIZLLL.optJSONObject("interval");
            if (jSONObjectOptJSONObject != null) {
                this.LIZLLL = (long) (jSONObjectOptJSONObject.optDouble("bubble") * 1000.0d);
                this.LJ = (long) (jSONObjectOptJSONObject.optDouble("floating") * 1000.0d);
            }
        }
        if (TextUtils.isEmpty(this.LIZ)) {
            this.LIZ = ResUtils.getString(R.string.__res_0x7f1159a4);
        }
        if (this.LIZLLL <= 0) {
            this.LIZLLL = 259200000L;
        }
        if (this.LJ <= 0) {
            this.LJ = 604800000L;
        }
    }
}
