package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;

/* renamed from: X.0LY3, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LY3 {
    public static void LIZ(File file) {
        if (!file.exists()) {
            return;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.diff.co.ut.FileUtils", "deleteQuietly", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZIZ(File file) {
        if (file.exists()) {
            if (file.isDirectory()) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file exists, but not a dir ");
            sb.append(file);
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        file.mkdirs();
    }
}
