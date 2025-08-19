package X;

import com.bytedance.bdp.app.miniapp.se.feedback.FeedbackLogHandler;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapphost.AppBrandLogger;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/* renamed from: X.0JFh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C493100JFh implements InterfaceC493170JFo {
    public static final String LIZJ = C0JEF.LIZJ(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), "feedbackALogger.txt");
    public final MiniAppContext LIZ;
    public BufferedWriter LIZIZ;

    @Override // X.InterfaceC493170JFo
    public final void log() {
        if (((FeedbackLogHandler) this.LIZ.getService(FeedbackLogHandler.class)).getSwitch() && this.LIZIZ != null) {
            AppBrandLogger.registerFeedbackLogger(new AppBrandLogger.ILogger() { // from class: X.0JFi
                @Override // com.tt.miniapphost.AppBrandLogger.ILogger
                public final void flush() {
                }

                @Override // com.tt.miniapphost.AppBrandLogger.ILogger
                public final void logD(String str, String str2) throws IOException {
                    try {
                        this.LIZ.LIZIZ.write(C0JEF.LIZIZ("debug: ", str, str2));
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fee2.FeedbackALogger$1", "logD", "java/io/IOException", ProfileManager.VERSION);
                        AppBrandLogger.stacktrace(6, "tma_FeedbackALogger", e.getStackTrace());
                    }
                }

                @Override // com.tt.miniapphost.AppBrandLogger.ILogger
                public final void logI(String str, String str2) throws IOException {
                    try {
                        this.LIZ.LIZIZ.write(C0JEF.LIZIZ("info: ", str, str2));
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fee2.FeedbackALogger$1", "logI", "java/io/IOException", ProfileManager.VERSION);
                        AppBrandLogger.stacktrace(6, "tma_FeedbackALogger", e.getStackTrace());
                    }
                }

                @Override // com.tt.miniapphost.AppBrandLogger.ILogger
                public final void logW(String str, String str2) throws IOException {
                    try {
                        this.LIZ.LIZIZ.write(C0JEF.LIZIZ("warn: ", str, str2));
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fee2.FeedbackALogger$1", "logW", "java/io/IOException", ProfileManager.VERSION);
                        AppBrandLogger.stacktrace(6, "tma_FeedbackALogger", e.getStackTrace());
                    }
                }

                @Override // com.tt.miniapphost.AppBrandLogger.ILogger
                public final void logE(String str, String str2) throws IOException {
                    try {
                        this.LIZ.LIZIZ.write(C0JEF.LIZIZ("error: ", str, str2));
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fee2.FeedbackALogger$1", "logE", "java/io/IOException", ProfileManager.VERSION);
                        AppBrandLogger.stacktrace(6, "tma_FeedbackALogger", e.getStackTrace());
                    }
                }

                @Override // com.tt.miniapphost.AppBrandLogger.ILogger
                public final void logE(String str, String str2, Throwable th) throws IOException {
                    try {
                        this.LIZ.LIZIZ.write(C0JEF.LIZIZ("error: ", str, str2, th.getStackTrace()));
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fee2.FeedbackALogger$1", "logE", "java/io/IOException", ProfileManager.VERSION);
                        AppBrandLogger.stacktrace(6, "tma_FeedbackALogger", e.getStackTrace());
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC493170JFo
    public final void stop() throws IOException {
        try {
            AppBrandLogger.registerFeedbackLogger(null);
            BufferedWriter bufferedWriter = this.LIZIZ;
            if (bufferedWriter != null) {
                bufferedWriter.flush();
                this.LIZIZ.close();
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fee2.fee151", "sto", "java/io/IOException", ProfileManager.VERSION);
            AppBrandLogger.stacktrace(6, "tma_FeedbackALogger", e.getStackTrace());
        }
    }

    @Override // X.InterfaceC493170JFo
    public final void init() {
        try {
            File file = new File(LIZJ);
            if (file.exists()) {
                this.LIZIZ = new BufferedWriter(new FileWriter(file));
            } else if (file.createNewFile()) {
                this.LIZIZ = new BufferedWriter(new FileWriter(file));
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fee2.fee151", "in", "java/io/IOException", ProfileManager.VERSION);
            AppBrandLogger.stacktrace(6, "tma_FeedbackALogger", e.getStackTrace());
        }
    }

    public C493100JFh(MiniAppContext miniAppContext) {
        this.LIZ = miniAppContext;
    }
}
