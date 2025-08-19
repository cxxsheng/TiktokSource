package X;

import android.text.TextUtils;
import com.bytedance.android.gamecp.download.exception.MonitorException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.11UO, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11UO {
    public static void LIZ(Runnable runnable) {
        try {
            runnable.run();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.do.exc8.Safe", "trcat1", "java/lang/Throwable", ProfileManager.VERSION);
            if (!(th instanceof MonitorException)) {
                C1303280juV.LIZ.monitorException(true, true, th, null);
                if (TextUtils.isEmpty(null)) {
                    throw th;
                }
                return;
            }
            throw th;
        }
    }
}
