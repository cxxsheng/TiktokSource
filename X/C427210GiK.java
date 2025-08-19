package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GiK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C427210GiK {
    public static final SimpleDateFormat LIZ = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    public static final String LIZ(long j) {
        try {
            String str = LIZ.format(new Date(j));
            Intrinsics.checkNotNull(str);
            return str;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ext1.for43", "forrel1tides1", "java/lang/Throwable", ProfileManager.VERSION);
            return "";
        }
    }
}
