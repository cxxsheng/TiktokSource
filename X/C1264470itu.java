package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;

/* renamed from: X.0itu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1264470itu {
    public static final C1264470itu LIZLLL = new C1264470itu();
    public File LIZ;
    public File LIZIZ;
    public File LIZJ;

    public C1264470itu() {
        String absolutePath;
        Context contextLJ;
        try {
            contextLJ = C1264990iuk.LJ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.con1.LogPathConfig", "getAppRootDirectory", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (contextLJ != null) {
            absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(contextLJ).getAbsolutePath();
        } else {
            absolutePath = "";
        }
        this.LIZ = new File(absolutePath, "npth");
        this.LIZIZ = new File(this.LIZ, "asdawd");
        new File(this.LIZ, "selflib");
        this.LIZJ = new File(this.LIZ, "PriorityMonitor");
        if (!this.LIZ.exists()) {
            this.LIZ.mkdirs();
        }
    }
}
