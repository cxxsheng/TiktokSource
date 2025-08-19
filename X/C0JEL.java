package X;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.feedback.FeedbackLogHandler;
import com.tt.miniapphost.AppBrandLogger;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import org.json.JSONObject;

/* renamed from: X.0JEL, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JEL implements C0JG8 {
    public static final String LIZJ = C0JED.LIZJ(HostAppInfoUtil.getHostApplication(), "eventLog.txt");
    public final C484670Iso LIZ;
    public BufferedWriter LIZIZ;

    @Override // X.C0JG8
    public final void log() {
        if (((FeedbackLogHandler) this.LIZ.getService(FeedbackLogHandler.class)).getSwitch() && this.LIZIZ != null) {
            BdpAppEvent.registerIFeedback(new BdpAppEvent.IFeedback() { // from class: X.0JEM
                @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.IFeedback
                public void onLogEvent(String str, JSONObject jSONObject) throws IOException {
                    try {
                        this.LIZ.LIZIZ.write(C0JED.LIZIZ(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.fee2.EventLogger$1", "onLogEvent", "java/io/IOException", ProfileManager.VERSION);
                        AppBrandLogger.stacktrace(6, "tmg_EventLogger", e.getStackTrace());
                    }
                }
            });
        }
    }

    @Override // X.C0JG8
    public final void stop() throws IOException {
        try {
            BdpAppEvent.unregisterIFeedback();
            BufferedWriter bufferedWriter = this.LIZIZ;
            if (bufferedWriter != null) {
                bufferedWriter.flush();
                this.LIZIZ.close();
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.fee2.eve10", "sto", "java/io/IOException", ProfileManager.VERSION);
            AppBrandLogger.stacktrace(6, "tmg_EventLogger", e.getStackTrace());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.fee2.eve10", "in", "java/io/IOException", ProfileManager.VERSION);
            AppBrandLogger.stacktrace(6, "tmg_EventLogger", e.getStackTrace());
        }
    }

    public C0JEL(C484670Iso c484670Iso) {
        this.LIZ = c484670Iso;
    }
}
