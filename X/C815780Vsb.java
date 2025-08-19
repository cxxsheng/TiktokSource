package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.newmedia.data.AppBaseUtils;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Vsb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C815780Vsb {
    public static void LIZ(JSONObject jSONObject, C1440650nU4 c1440650nU4) throws JSONException {
        if (jSONObject != null && jSONObject.length() > 0) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                if (obj instanceof Integer) {
                    c1440650nU4.LIZIZ(next, ((Integer) obj).intValue());
                } else if (obj instanceof Long) {
                    c1440650nU4.LIZJ(next, ((Long) obj).longValue());
                } else if (obj instanceof Double) {
                    c1440650nU4.LIZ(next, ((Double) obj).doubleValue());
                } else if (obj instanceof String) {
                    c1440650nU4.LIZLLL(next, (String) obj);
                } else if (obj instanceof JSONObject) {
                    LIZ((JSONObject) obj, c1440650nU4);
                }
            }
        }
    }

    public static void LIZIZ(Context context, JSONObject jSONObject) {
        Activity activity;
        try {
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                if ((activity instanceof AbsActivity) && !((AbsActivity) activity).isActive()) {
                    return;
                }
                String strOptString = jSONObject.optString("type");
                if (StringUtils.isEmpty(strOptString) || strOptString.indexOf(58) >= 0) {
                    return;
                }
                C1440650nU4 c1440650nU4 = new C1440650nU4("sslocal://".concat(strOptString));
                LIZ(jSONObject.optJSONObject("args"), c1440650nU4);
                AppBaseUtils.startAdsAppActivity(activity, c1440650nU4.LJ(), null, null, AppBaseUtils.LIZ("bpea-bullet_open_appjump", null, null), true, false);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.ut.act13", "op", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
