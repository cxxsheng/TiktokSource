package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.push.settings.Migration;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.0HXl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C446860HXl {
    public static Boolean LIZJ(Object obj) {
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof Integer) {
            Integer num = (Integer) obj;
            if (num.intValue() == 1) {
                return Boolean.TRUE;
            }
            if (num.intValue() == 0) {
                return Boolean.FALSE;
            }
            return null;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (!"true".equalsIgnoreCase(str) && !ProfileManager.VERSION.equals(str)) {
                if ("false".equalsIgnoreCase(str) || "0".equals(str)) {
                    return Boolean.FALSE;
                }
                return null;
            }
            return Boolean.TRUE;
        }
        return null;
    }

    public static boolean LIZIZ(JSONObject jSONObject, String str) {
        Boolean boolLIZJ = LIZJ(jSONObject.opt(str));
        if (boolLIZJ != null) {
            return boolLIZJ.booleanValue();
        }
        return false;
    }

    public static boolean LIZ(Migration migration, String str) {
        Object string;
        try {
            string = Boolean.valueOf(migration.getBoolean(str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.set1.JsonUtil", "optboo", "java/lang/Exception", ProfileManager.VERSION);
            try {
                string = Integer.valueOf(migration.getInt(str));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.pus.set1.JsonUtil", "optboo", "java/lang/Exception", ProfileManager.VERSION);
                string = migration.getString(str);
            }
        }
        Boolean boolLIZJ = LIZJ(string);
        if (boolLIZJ != null) {
            return boolLIZJ.booleanValue();
        }
        return false;
    }
}
