package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.18D7, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18D7 {
    public static Uri LJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return Uri.parse(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.sch6.h.par6", "safpaur", "java/lang/Throwable", ProfileManager.VERSION);
            C1484260ocP.LIZJ("ParsingUriParamHelper", th, true);
            return null;
        }
    }

    public static boolean LIZ(Uri uri, String str) {
        if (uri != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    if (uri.getQueryParameter(str) == null) {
                        return false;
                    }
                    return true;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann.sch6.h.par6", "isexi1par", "java/lang/Throwable", ProfileManager.VERSION);
                C1484260ocP.LIZJ("ParsingUriParamHelper", th, true);
            }
        }
        return false;
    }

    public static boolean LIZIZ(String str, Map map) {
        if (map != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    return ((HashMap) map).containsKey(str);
                }
                return false;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann.sch6.h.par6", "isexi1par", "java/lang/Throwable", ProfileManager.VERSION);
                C1484260ocP.LIZJ("ParsingUriParamHelper", th, true);
                return false;
            }
        }
        return false;
    }

    public static String LIZJ(Uri uri, String str) {
        if (uri != null && !TextUtils.isEmpty(str)) {
            try {
                return uri.getQueryParameter(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann.sch6.h.par6", "safgqpar", "java/lang/Throwable", ProfileManager.VERSION);
                C1484260ocP.LIZJ("ParsingUriParamHelper", th, true);
                return null;
            }
        }
        return null;
    }

    public static String LIZLLL(String str, Map map) {
        if (map != null && !TextUtils.isEmpty(str)) {
            try {
                return (String) ((HashMap) map).get(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann.sch6.h.par6", "safgqpar", "java/lang/Throwable", ProfileManager.VERSION);
                C1484260ocP.LIZJ("ParsingUriParamHelper", th, true);
                return null;
            }
        }
        return null;
    }
}
