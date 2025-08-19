package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.feedback.FeedbackLogHandler;
import com.tt.miniapphost.AppBrandLogger;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/* renamed from: X.0JFk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C493130JFk implements C0JG8 {
    public static final String LIZJ = C0JED.LIZJ(HostAppInfoUtil.getHostApplication(), "feedbackALogger.txt");
    public final C484670Iso LIZ;
    public BufferedWriter LIZIZ;

    @Override // X.C0JG8
    public final void log() {
        if (((FeedbackLogHandler) this.LIZ.getService(FeedbackLogHandler.class)).getSwitch() && this.LIZIZ != null) {
            AppBrandLogger.registerFeedbackLogger(new AppBrandLogger.ILogger() { // from class: X.0JFj
                @Override // com.tt.miniapphost.AppBrandLogger.ILogger
                public final void flush() {
                }

                @Override // com.tt.miniapphost.AppBrandLogger.ILogger
                public final void logD(String str, String str2) throws IOException {
                    try {
                        this.LIZ.LIZIZ.write(C0JED.LIZIZ("debug: ", str, str2));
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.fee2.FeedbackALogger$1", "logD", "java/io/IOException", ProfileManager.VERSION);
                        AppBrandLogger.stacktrace(6, "tmg_FeedbackALogger", e.getStackTrace());
                    }
                }

                @Override // com.tt.miniapphost.AppBrandLogger.ILogger
                public final void logI(String str, String str2) throws IOException {
                    try {
                        this.LIZ.LIZIZ.write(C0JED.LIZIZ("info: ", str, str2));
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.fee2.FeedbackALogger$1", "logI", "java/io/IOException", ProfileManager.VERSION);
                        AppBrandLogger.stacktrace(6, "tmg_FeedbackALogger", e.getStackTrace());
                    }
                }

                @Override // com.tt.miniapphost.AppBrandLogger.ILogger
                public final void logW(String str, String str2) throws IOException {
                    try {
                        this.LIZ.LIZIZ.write(C0JED.LIZIZ("warn: ", str, str2));
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.fee2.FeedbackALogger$1", "logW", "java/io/IOException", ProfileManager.VERSION);
                        AppBrandLogger.stacktrace(6, "tmg_FeedbackALogger", e.getStackTrace());
                    }
                }

                @Override // com.tt.miniapphost.AppBrandLogger.ILogger
                public final void logE(String str, String str2) throws IOException {
                    try {
                        this.LIZ.LIZIZ.write(C0JED.LIZIZ("error: ", str, str2));
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.fee2.FeedbackALogger$1", "logE", "java/io/IOException", ProfileManager.VERSION);
                        AppBrandLogger.stacktrace(6, "tmg_FeedbackALogger", e.getStackTrace());
                    }
                }

                @Override // com.tt.miniapphost.AppBrandLogger.ILogger
                public final void logE(String str, String str2, Throwable th) throws IOException {
                    try {
                        this.LIZ.LIZIZ.write(C0JED.LIZIZ("error: ", str, str2, th.getStackTrace()));
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.fee2.FeedbackALogger$1", "logE", "java/io/IOException", ProfileManager.VERSION);
                        AppBrandLogger.stacktrace(6, "tmg_FeedbackALogger", e.getStackTrace());
                    }
                }
            });
        }
    }

    @Override // X.C0JG8
    public final void stop() throws IOException {
        try {
            AppBrandLogger.registerFeedbackLogger(null);
            BufferedWriter bufferedWriter = this.LIZIZ;
            if (bufferedWriter != null) {
                bufferedWriter.flush();
                this.LIZIZ.close();
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.fee2.fee151", "sto", "java/io/IOException", ProfileManager.VERSION);
            AppBrandLogger.stacktrace(6, "tmg_FeedbackALogger", e.getStackTrace());
        }
    }

    @Override // X.C0JG8
    public final void init() {
        try {
            File file = new File(LIZJ);
            if (file.exists()) {
                this.LIZIZ = new BufferedWriter(new FileWriter(file));
            } else if (file.createNewFile()) {
                this.LIZIZ = new BufferedWriter(new FileWriter(file));
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.fee2.fee151", "in", "java/io/IOException", ProfileManager.VERSION);
            AppBrandLogger.stacktrace(6, "tmg_FeedbackALogger", e.getStackTrace());
        }
    }

    public C493130JFk(C484670Iso c484670Iso) {
        this.LIZ = c484670Iso;
    }
}
