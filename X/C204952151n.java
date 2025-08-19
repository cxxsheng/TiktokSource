package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;

/* renamed from: X.151n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C204952151n {
    public static final Set<String> LIZJ;
    public String LIZ;
    public final Set<String> LIZIZ;

    static {
        HashSet hashSet = new HashSet();
        LIZJ = hashSet;
        hashSet.add("/luckycat/activity/settings/get_dynamic_settings/");
        hashSet.add("/luckycat/activity/settings/get_static_settings/");
        hashSet.add("/luckycat/activity/settings/get_polling_settings/");
        hashSet.add("/luckycat/crossover/v:version/ack_install/");
        hashSet.add("/luckycat/activity/phone_score/");
        hashSet.add("/luckycat/activity/apply_token/");
    }

    public C204952151n() {
        HashSet hashSet = new HashSet();
        this.LIZIZ = hashSet;
        this.LIZ = SharePrefHelper.getInstance().getPref("auto_trigger_path_list", "");
        hashSet.addAll(LIZJ);
        hashSet.addAll(LIZ(this.LIZ));
    }

    public static Set LIZ(String str) {
        JSONArray jSONArray;
        try {
            jSONArray = new JSONArray(str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.n.NetWorkColourManager", "parseJsonArray", "org/json/JSONException", ProfileManager.VERSION);
            LuckyDogLogger.i("NetWorkColourManager", e.getLocalizedMessage());
            jSONArray = null;
        }
        HashSet hashSet = new HashSet();
        if (jSONArray == null) {
            LuckyDogLogger.i("NetWorkColourManager", "addPath() 为空，return");
        } else {
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    String string = JSONArrayProtectorUtils.getString(jSONArray, i);
                    if (!TextUtils.isEmpty(string)) {
                        hashSet.add(string);
                    }
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ug.sd.luc.api.n.NetWorkColourManager", "parseJsonArray", "org/json/JSONException", ProfileManager.VERSION);
                    LuckyDogLogger.i("NetWorkColourManager", e2.getLocalizedMessage());
                }
            }
        }
        return hashSet;
    }
}
