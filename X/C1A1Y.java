package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.safemode.SmartProtected.state.ExceptionManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import org.apache.commons.io.FileUtils;

/* renamed from: X.1A1Y, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A1Y {
    public static volatile C1A1Y LIZIZ;
    public final File LIZ;

    public final long LIZIZ() {
        try {
            return Long.parseLong(FileUtils.readFileToString(this.LIZ, Charset.forName("UTF-8")));
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sa.sm.sta3.boo8", "glasboo1pro24tista8", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0L;
        }
    }

    public C1A1Y(Context context) {
        this.LIZ = new File(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath(), "BootProtectedData"), "bootP.json");
    }

    public static C1A1Y LIZ(Context context) {
        if (LIZIZ == null) {
            synchronized (ExceptionManager.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C1A1Y(context);
                }
            }
        }
        return LIZIZ;
    }
}
