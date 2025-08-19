package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Locale;
import java.util.Map;

/* renamed from: X.12u7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19945212u7 {
    public static float LIZJ(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Float.parseFloat(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ml.FeaturesUtils", "parseToFloat", "java/lang/Exception", ProfileManager.VERSION);
                if (TextUtils.equals(str.toLowerCase(Locale.getDefault()), "true")) {
                    return 1.0f;
                }
                return 0.0f;
            }
        }
        return 0.0f;
    }

    public static Number LIZLLL(Object obj) {
        if (obj instanceof Number) {
            return (Number) obj;
        }
        if (obj instanceof String) {
            return Float.valueOf(LIZJ((String) obj));
        }
        if (obj instanceof Boolean) {
            if (((Boolean) obj).booleanValue()) {
                return 1;
            }
            return 0;
        }
        return null;
    }

    public static Number LIZIZ(String str, Map map) {
        return LIZLLL(LIZ(str, map));
    }

    public static Object LIZ(String str, Map map) {
        C19948612uf c19948612uf;
        Object obj = map.get(str);
        if (obj == null) {
            if (C19944812u3.LIZ == null || str == null || (c19948612uf = C19945012u5.LIZ) == null) {
                return null;
            }
            return c19948612uf.LJFF(str, null);
        }
        return obj;
    }
}
