package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0lAb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1351700lAb {
    public static final String LIZ(Uri uri, String str) {
        try {
            return uri.getQueryParameter(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.hy.se.ut.ExtKt", "safgqpar1", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
