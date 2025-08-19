package X;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0JAi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C491810JAi {
    public final String LIZ;
    public final boolean LIZIZ;
    public final List<String> LIZJ = new ArrayList();
    public final long LIZLLL;
    public final long LJ;

    public C491810JAi() {
        JSONObject jSONObject = SettingsDAO.getJSONObject(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), Settings.BDP_FAVORITES);
        if (jSONObject != null) {
            this.LIZ = jSONObject.optString("tip_str");
            this.LIZIZ = jSONObject.optInt("enable_cp_tip_str", 0) != 0;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("feed_scene_list");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    this.LIZJ.add(jSONArrayOptJSONArray.optString(i));
                }
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("interval");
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
