package X;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0wNy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1782830wNy {
    public volatile HashSet<String> LIZ = new HashSet<>();
    public volatile String LIZIZ;

    public C1782830wNy(JSONObject jSONObject) {
        this.LIZIZ = C496360JRv.LJIJJLI(R.string.__res_0x7f115893).toString();
        if (jSONObject == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AntiSpecialConfig config = ");
        sb.append(jSONObject);
        BdpLogger.e("imczy", StringBuilderCache.release(sb));
        this.LIZIZ = jSONObject.optString("tips_for_anti_addiction");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("un_adult_can_not_use_appid_list");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                this.LIZ.add(jSONArrayOptJSONArray.optString(i));
            }
        }
        if (TextUtils.isEmpty(this.LIZIZ.trim())) {
            this.LIZIZ = C496360JRv.LJIJJLI(R.string.__res_0x7f115893).toString();
        }
    }
}
