package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.022K, reason: invalid class name */
/* loaded from: classes.dex */
public final class C022K {
    public static boolean LIZ(Uri uri, String str) {
        if (uri != null && !uri.isOpaque() && !TextUtils.isEmpty(str)) {
            try {
                return ProfileManager.VERSION.equals(uri.getQueryParameter(str));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.ut.uri1", "safeGetBoolParam", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    public static String LIZIZ(Uri uri, String str) {
        if (uri != null && !uri.isOpaque() && !TextUtils.isEmpty(str)) {
            try {
                return uri.getQueryParameter(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.ut.uri1", "safeGetUrlParam", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }
}
