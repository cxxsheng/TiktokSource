package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0295, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0295 {
    public static String LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return Uri.parse(str).buildUpon().clearQuery().toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.flo30", "gsoid", "java/lang/Exception", ProfileManager.VERSION);
            return str;
        }
    }
}
