package X;

import com.bytedance.apm.util.JsonUtils;
import org.json.JSONObject;

/* renamed from: X.0jQ9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1284460jQ9 {
    public static volatile C1284460jQ9 LIZIZ;
    public int LIZ;

    public static C1284460jQ9 LIZ() {
        if (LIZIZ == null) {
            synchronized (C1284460jQ9.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C1284460jQ9();
                }
            }
        }
        return LIZIZ;
    }

    public static int LIZIZ(JSONObject jSONObject) {
        int iOptInt = JsonUtils.optInt(jSONObject, "performance_modules", "smooth", "block_monitor_mode");
        if (iOptInt != 11) {
            if (iOptInt != 101) {
                if (iOptInt != 1001) {
                    return 1;
                }
                return 0;
            }
            return 3;
        }
        return 2;
    }
}
