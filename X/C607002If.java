package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02If, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C607002If {
    public static final String LIZ(Uri uri, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (uri != null) {
            try {
                return uri.getQueryParameter(key);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.jo.ro.gro71", "safgqpar1", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
                return null;
            }
        }
        return null;
    }
}
