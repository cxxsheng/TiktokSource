package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.08B4, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08B4 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(long j, String str, String str2) {
        Object objFromJson;
        if (str != null && str.length() != 0) {
            try {
                objFromJson = GsonUtil.getGson().fromJson(str, new TypeToken<HashMap<String, String>>() { // from class: X.08B3
                }.getType());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.mob.pla142", "lsta9pag", "java/lang/Exception", ProfileManager.VERSION);
                objFromJson = null;
            }
            Map map = (Map) objFromJson;
            if (map != null && !map.isEmpty()) {
                HashMap map2 = new HashMap();
                map2.putAll(map);
                map2.put("search_params", GsonProtectorUtils.toJson(GsonUtil.getGson(), objFromJson));
                map2.put("duration", String.valueOf(j));
                if (str2 == null) {
                    str2 = "";
                }
                map2.put("first_page_openway", str2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("stay_page", map2, "com.ss.android.ugc.aweme.playlet.mob.PlayletSearchLogger", "com.ss.android.ugc.aweme.playlet.mob.PlayletSearchLogger", "logStayPage", "(JLjava/lang/String;Ljava/lang/String;)V", "0");
            }
        }
    }
}
