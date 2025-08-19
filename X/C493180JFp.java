package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.debug.PerformanceService;
import com.minigame.merge.miniapp.feedback.FeedbackLogHandler;
import com.tt.miniapphost.AppBrandLogger;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/* renamed from: X.0JFp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C493180JFp implements C0JG8 {
    public static final String LIZLLL = C0JED.LIZJ(HostAppInfoUtil.getHostApplication(), "performance.txt");
    public final C484670Iso LIZ;
    public BufferedWriter LIZIZ;
    public long LIZJ;

    @Override // X.C0JG8
    public final void log() {
        if (((FeedbackLogHandler) this.LIZ.getService(FeedbackLogHandler.class)).getSwitch() && this.LIZIZ != null) {
            ((PerformanceService) this.LIZ.getService(PerformanceService.class)).setMinimumInterval(1000L);
            ((PerformanceService) this.LIZ.getService(PerformanceService.class)).setFeedBack(new C0JGR() { // from class: X.0JFw
                @Override // X.C0JGR
                public final void LIZ(String str) throws IOException {
                    try {
                        this.LIZ.LIZIZ.write(C0JED.LIZIZ(str));
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.fee2.PerformanceLogger$1", "onPerformanceReport", "java/io/IOException", ProfileManager.VERSION);
                        AppBrandLogger.stacktrace(6, "tmg_PerformanceLogger", e.getStackTrace());
                    }
                }
            });
        }
    }

    @Override // X.C0JG8
    public final void init() {
        this.LIZJ = ((PerformanceService) this.LIZ.getService(PerformanceService.class)).getMinimumInterval();
        try {
            File file = new File(LIZLLL);
            if (file.exists()) {
                this.LIZIZ = new BufferedWriter(new FileWriter(file));
            } else if (file.createNewFile()) {
                this.LIZIZ = new BufferedWriter(new FileWriter(file));
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.fee2.per16", "in", "java/io/IOException", ProfileManager.VERSION);
            AppBrandLogger.stacktrace(6, "tmg_PerformanceLogger", e.getStackTrace());
        }
    }

    @Override // X.C0JG8
    public final void stop() throws IOException {
        try {
            ((PerformanceService) this.LIZ.getService(PerformanceService.class)).setMinimumInterval(this.LIZJ);
            ((PerformanceService) this.LIZ.getService(PerformanceService.class)).setFeedBack(null);
            BufferedWriter bufferedWriter = this.LIZIZ;
            if (bufferedWriter != null) {
                bufferedWriter.flush();
                this.LIZIZ.close();
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.fee2.per16", "sto", "java/io/IOException", ProfileManager.VERSION);
            AppBrandLogger.stacktrace(6, "tmg_PerformanceLogger", e.getStackTrace());
        }
    }

    public C493180JFp(C484670Iso c484670Iso) {
        this.LIZ = c484670Iso;
    }
}
