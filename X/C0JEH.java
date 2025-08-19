package X;

import com.bytedance.bdp.app.miniapp.se.feedback.FeedbackLogHandler;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.base.MiniAppContext;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/* renamed from: X.0JEH, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JEH implements InterfaceC493170JFo {
    public static final String LIZLLL = C0JEF.LIZJ(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), "appVConsole.txt");
    public WebViewManager LIZ;
    public BufferedWriter LIZIZ;
    public final MiniAppContext LIZJ;

    @Override // X.InterfaceC493170JFo
    public final void init() {
        try {
            File file = new File(LIZLLL);
            if (file.exists()) {
                this.LIZIZ = new BufferedWriter(new FileWriter(file));
            } else if (file.createNewFile()) {
                this.LIZIZ = new BufferedWriter(new FileWriter(file));
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fee2.app47", "in", "java/io/IOException", ProfileManager.VERSION);
            BdpLogger.printStacktrace(e);
        }
    }

    @Override // X.InterfaceC493170JFo
    public final void log() {
        if (((FeedbackLogHandler) this.LIZJ.getService(FeedbackLogHandler.class)).getSwitch() && this.LIZIZ != null) {
            WebViewManager webViewManager = (WebViewManager) this.LIZJ.getService(WebViewManager.class);
            this.LIZ = webViewManager;
            if (webViewManager == null) {
                return;
            }
            webViewManager.registerFeedback(new WebViewManager.IFeedback() { // from class: X.0JEI
                @Override // com.tt.miniapp.WebViewManager.IFeedback
                public final void onPublish(int i, String str, String str2) throws IOException {
                    try {
                        this.LIZ.LIZIZ.write(C0JEF.LIZIZ(Integer.valueOf(i), str, str2));
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fee2.AppVConsoleLogger$1", "onPublish", "java/io/IOException", ProfileManager.VERSION);
                        BdpLogger.printStacktrace(e);
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC493170JFo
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
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fee2.app47", "sto", "java/io/IOException", ProfileManager.VERSION);
            BdpLogger.printStacktrace(e);
        }
    }

    public C0JEH(MiniAppContext miniAppContext) {
        this.LIZJ = miniAppContext;
    }
}
