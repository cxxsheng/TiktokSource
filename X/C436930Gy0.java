package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gy0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C436930Gy0 {
    public static final /* synthetic */ int LIZ = 0;

    public static long LIZ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            long length = new File(path).length();
            if (Intrinsics.areEqual("unit_mb", "unit_mb")) {
                return length / 1048576;
            }
            if (Intrinsics.areEqual("unit_mb", "unit_kb")) {
                return length / 1024;
            }
            return 0L;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.ut.FileUtils", "gfisi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0L;
        }
    }
}
