package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0vnP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1760160vnP {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONObject LIZJ(String str) {
        if (str != null && LIZ(str)) {
            try {
                return new JSONObject(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.por.api.ParseUtils", "parse2JSONObject", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public static boolean LIZ(String str) {
        if (str.length() > 0) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "Locale.getDefault()");
            Intrinsics.checkNotNullExpressionValue(str.toLowerCase(locale), "(this as java.lang.String).toLowerCase(locale)");
            if (!Intrinsics.areEqual("null", r1)) {
                return true;
            }
        }
        return false;
    }

    public static float LIZIZ(float f, String str) {
        if (str != null && LIZ(str)) {
            try {
                return Float.parseFloat(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.por.api.ParseUtils", "parse2Float", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return f;
    }
}
