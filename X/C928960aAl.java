package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;

/* renamed from: X.0aAl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C928960aAl {
    public static final String[] LIZ = {"webcast_room", "webcast_vs_draw", "webcast_vs_room"};

    public static boolean LIZ(String str) {
        if (str == null) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri == null) {
                return false;
            }
            for (String str2 : LIZ) {
                if (TextUtils.equals(str2, uri.getHost())) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.liv9.ut.liv194", "matlivsch", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static Uri LIZIZ(Uri uri, String str, String str2) {
        if (!TextUtils.isEmpty(str) && uri != null && !TextUtils.isEmpty(uri.toString())) {
            Uri.Builder builderBuildUpon = uri.buildUpon();
            builderBuildUpon.clearQuery();
            for (String str3 : uri.getQueryParameterNames()) {
                if (!TextUtils.equals(str3, str)) {
                    Iterator<String> it = uri.getQueryParameters(str3).iterator();
                    while (it.hasNext()) {
                        builderBuildUpon.appendQueryParameter(str3, it.next());
                    }
                } else {
                    builderBuildUpon.appendQueryParameter(str3, str2);
                }
            }
            return builderBuildUpon.build();
        }
        return uri;
    }
}
