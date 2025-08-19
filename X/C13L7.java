package X;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.tiktok.ttm.ttmparam.ITTMParamData;

/* renamed from: X.13L7, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13L7 {
    public static String LIZJ(Object obj, String str) {
        try {
            if (obj instanceof String) {
                return (String) obj;
            }
            if (obj instanceof ITTMParamData) {
                return ((ITTMParamData) obj).getStringValue(str, UserPublishActiveness.INVALID_VALUE);
            }
            if (obj instanceof Number) {
                return obj.toString();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static double LIZ(Object obj, String str) {
        try {
            if (obj instanceof Number) {
                return ((Number) obj).doubleValue();
            }
            if (obj instanceof Boolean) {
                if (((Boolean) obj).booleanValue()) {
                    return 1.0d;
                }
                return 0.0d;
            }
            if (obj instanceof String) {
                return Double.parseDouble((String) obj);
            }
            if (obj instanceof ITTMParamData) {
                return ((ITTMParamData) obj).getDoubleValue(str, UserPublishActiveness.INVALID_VALUE);
            }
            return Double.MAX_VALUE;
        } catch (Exception unused) {
            return Double.MAX_VALUE;
        }
    }

    public static long LIZIZ(Object obj, String str) {
        try {
            if (obj instanceof Number) {
                return ((Number) obj).longValue();
            }
            if (obj instanceof Boolean) {
                if (((Boolean) obj).booleanValue()) {
                    return 1L;
                }
                return 0L;
            }
            if (obj instanceof String) {
                return Long.parseLong((String) obj);
            }
            if (obj instanceof ITTMParamData) {
                return ((ITTMParamData) obj).getIntValue(str, UserPublishActiveness.INVALID_VALUE);
            }
            return Long.MAX_VALUE;
        } catch (Exception unused) {
            return Long.MAX_VALUE;
        }
    }
}
