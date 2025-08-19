package X;

import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;

/* renamed from: X.08C9, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08C9 {
    public static final /* synthetic */ int LIZ = 0;

    public static HashMap LIZ() {
        try {
            HashMap map = (HashMap) new Gson().fromJson(ECSPService.INSTANCE.getString("jump_2_third_permission_date_map", ""), new TypeToken<HashMap<String, String>>() { // from class: X.089Z
            }.getType());
            if (map == null) {
                return new HashMap();
            }
            return map;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.thi2.thi3", "glaspedama", "java/lang/Exception", ProfileManager.VERSION);
            return new HashMap();
        }
    }
}
