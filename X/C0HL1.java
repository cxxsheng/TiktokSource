package X;

import O.O;
import android.content.Context;
import android.os.Build;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;

/* renamed from: X.0HL1, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HL1 {
    public static void LIZIZ(File file, boolean z) throws IOException {
        if (z && !file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.we.tar", "trcloc2fi", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void LIZ(Context context, boolean z) throws IOException {
        boolean zCom_ss_android_ugc_aweme_lancet_FileLancet_delete;
        if (Build.VERSION.SDK_INT >= 28) {
            if (z) {
                new StringBuilder();
                File file = new File(O.C(context.getDataDir().getAbsolutePath(), "/app_webview/webview_data.lock"));
                if (file.exists()) {
                    try {
                        FileLock fileLockTryLock = new RandomAccessFile(file, "rw").getChannel().tryLock();
                        if (fileLockTryLock != null) {
                            fileLockTryLock.close();
                            return;
                        } else {
                            LIZIZ(file, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file));
                            return;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.we.tar", "chwevdloc2", "java/lang/Exception", ProfileManager.VERSION);
                        if (file.exists()) {
                            zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                        } else {
                            zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = false;
                        }
                        LIZIZ(file, zCom_ss_android_ugc_aweme_lancet_FileLancet_delete);
                        return;
                    }
                }
                return;
            }
            try {
                WebView.setDataDirectorySuffix(ToolUtils.getCurProcessName(context));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.we.tar", "sewevddir2", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
    }
}
