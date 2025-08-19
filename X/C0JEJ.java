package X;

import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.se.feedback.FeedbackLogHandler;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.event.Event;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import org.json.JSONObject;

/* renamed from: X.0JEJ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JEJ implements InterfaceC493170JFo {
    public static final String LIZJ = C0JEF.LIZJ(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), "eventLog.txt");
    public final MiniAppContext LIZ;
    public BufferedWriter LIZIZ;

    @Override // X.InterfaceC493170JFo
    public final void log() {
        if (((FeedbackLogHandler) this.LIZ.getService(FeedbackLogHandler.class)).getSwitch() && this.LIZIZ != null) {
            Event.registerIFeedback(new BdpAppEvent.IFeedback() { // from class: X.0JEK
                @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.IFeedback
                public void onLogEvent(String str, JSONObject jSONObject) throws IOException {
                    try {
                        this.LIZ.LIZIZ.write(C0JEF.LIZIZ(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fee2.EventLogger$1", "onLogEvent", "java/io/IOException", ProfileManager.VERSION);
                        BdpLogger.printStacktrace(e);
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC493170JFo
    public final void stop() throws IOException {
        try {
            Event.unregisterIFeedback();
            BufferedWriter bufferedWriter = this.LIZIZ;
            if (bufferedWriter != null) {
                bufferedWriter.flush();
                this.LIZIZ.close();
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fee2.eve10", "sto", "java/io/IOException", ProfileManager.VERSION);
            BdpLogger.printStacktrace(e);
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
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fee2.eve10", "in", "java/io/IOException", ProfileManager.VERSION);
            BdpLogger.printStacktrace(e);
        }
    }

    public C0JEJ(MiniAppContext miniAppContext) {
        this.LIZ = miniAppContext;
    }
}
