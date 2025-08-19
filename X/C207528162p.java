package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.162p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207528162p {
    public static final Bundle LIZLLL(DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "<this>");
        Object obj = ditoViewModel.z.get("ARGUMENTS");
        if (obj instanceof Bundle) {
            return (Bundle) obj;
        }
        return null;
    }

    public static final boolean LJ(DitoViewModel ditoViewModel) {
        Bundle bundleLIZLLL;
        String string;
        if (ditoViewModel != null && (bundleLIZLLL = LIZLLL(ditoViewModel)) != null && (string = bundleLIZLLL.getString("extra_params")) != null) {
            try {
                if (new JSONObject(string).optBoolean("is_mix_new_style", false)) {
                    return true;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col.uti.col10", "gexpar", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static final void LIZ(Map map, Map map2) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (map2 != null) {
            map.putAll(map2);
        }
    }

    public static final void LIZIZ(Map map, JSONObject jSONObject) throws JSONException {
        String str;
        JSONObject jSONObjectLIZ;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (map != null && (str = (String) map.get("favorite_life_info")) != null && (jSONObjectLIZ = C1014680cP1.LIZ(str)) != null) {
            Iterator<String> itKeys = jSONObjectLIZ.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, jSONObjectLIZ.get(next));
            }
        }
    }

    public static final void LIZJ(Map<String, String> map, DitoViewModel ditoViewModel, JSONObject lifeExtraInfo) throws JSONException {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        Intrinsics.checkNotNullParameter(lifeExtraInfo, "lifeExtraInfo");
        C163C.LIZ(lifeExtraInfo, ditoViewModel);
        if (!TextUtils.isEmpty(ditoViewModel.y.get("life_homepage_fresh_type"))) {
            ((HashMap) map).put("life_homepage_fresh_type", ditoViewModel.y.get("life_homepage_fresh_type"));
            try {
                lifeExtraInfo.put("life_homepage_fresh_type", ditoViewModel.y.get("life_homepage_fresh_type"));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col.uti.col10", "aphomfre2mpar", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        ((HashMap) map).put("tab_city", ditoViewModel.y.get("tab_city"));
    }
}
