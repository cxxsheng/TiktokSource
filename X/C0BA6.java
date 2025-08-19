package X;

import O.O;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0BA6, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BA6 {
    public static boolean LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            new StringBuilder();
            String strC = O.C(uri.getHost(), uri.getPath());
            if (!strC.startsWith("videoRecord/live") && !strC.startsWith("video_record/live")) {
                if (!uri.getHost().equals("video_record")) {
                    return false;
                }
                if (!TextUtils.equals(uri.getQueryParameter("record_type"), "live")) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.liv501", "wantlivrec", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }
}
