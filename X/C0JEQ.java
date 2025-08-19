package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.WebViewManager;
import com.minigame.merge.miniapp.feedback.FeedbackLogHandler;
import com.tt.miniapphost.AppBrandLogger;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/* renamed from: X.0JEQ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JEQ implements C0JG8 {
    public static final String LIZLLL = C0JED.LIZJ(HostAppInfoUtil.getHostApplication(), "appVConsole.txt");
    public WebViewManager LIZ;
    public BufferedWriter LIZIZ;
    public final C484670Iso LIZJ;

    @Override // X.C0JG8
    public final void log() {
        if (((FeedbackLogHandler) this.LIZJ.getService(FeedbackLogHandler.class)).getSwitch() && this.LIZIZ != null) {
            WebViewManager webViewManager = (WebViewManager) this.LIZJ.getService(WebViewManager.class);
            this.LIZ = webViewManager;
            if (webViewManager == null) {
                return;
            }
            webViewManager.registerFeedback(new C0JET(this));
        }
    }

    @Override // X.C0JG8
    public final void stop() throws IOException {
        try {
            WebViewManager webViewManager = this.LIZ;
            if (webViewManager != null) {
                webViewManager.unRegisterFeedback();
            }
            BufferedWriter bufferedWriter = this.LIZIZ;
            if (bufferedWriter != null) {
                bufferedWriter.flush();
                this.LIZIZ.close();
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.fee2.app47", "sto", "java/io/IOException", ProfileManager.VERSION);
            AppBrandLogger.stacktrace(6, "tmg_AppVConsoleLogger", e.getStackTrace());
        }
    }

    @Override // X.C0JG8
    public final void init() {
        try {
            File file = new File(LIZLLL);
            if (file.exists()) {
                this.LIZIZ = new BufferedWriter(new FileWriter(file));
            } else if (file.createNewFile()) {
                this.LIZIZ = new BufferedWriter(new FileWriter(file));
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.fee2.app47", "in", "java/io/IOException", ProfileManager.VERSION);
            AppBrandLogger.stacktrace(6, "tmg_AppVConsoleLogger", e.getStackTrace());
        }
    }

    public C0JEQ(C484670Iso c484670Iso) {
        this.LIZJ = c484670Iso;
    }
}
