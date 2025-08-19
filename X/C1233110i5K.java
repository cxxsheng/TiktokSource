package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0i5K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1233110i5K {
    public static final long LIZ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        long j = 0;
        if (z) {
            return 0L;
        }
        try {
            j = Long.parseLong(str);
            return j;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.liv9.uti.saf13", "saftlon", "java/lang/Throwable", ProfileManager.VERSION);
            return j;
        }
    }
}
