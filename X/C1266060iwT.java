package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.util.FileUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;

/* renamed from: X.0iwT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1266060iwT {
    public final File LIZ;
    public final long LIZIZ = 604800;

    public final void LIZIZ() {
        try {
            FileUtils.LJI(this.LIZ, String.valueOf(System.currentTimeMillis() / 1000), false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.res2.ut.GuardFile", "createGuardFile", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final boolean LIZ() throws NumberFormatException {
        if (!this.LIZ.exists()) {
            return true;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            long j = Long.parseLong(FileUtils.LIZJ(this.LIZ.getAbsolutePath()));
            if (jCurrentTimeMillis < j || jCurrentTimeMillis - j < this.LIZIZ) {
                return false;
            }
            String absolutePath = this.LIZ.getAbsolutePath();
            if (!TextUtils.isEmpty(absolutePath)) {
                FileUtils.deleteFile(new File(absolutePath));
            }
            return true;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.res2.ut.GuardFile", "checkGuardFile", "java/io/IOException", ProfileManager.VERSION);
            return false;
        }
    }

    public C1266060iwT(String str, String str2) {
        this.LIZ = new File(str, str2);
    }
}
