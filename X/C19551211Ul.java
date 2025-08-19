package X;

import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Ul, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19551211Ul extends RunnableC19553311Vg {
    public CallbackRunnable _d_p;
    public final C11XA g;
    public final /* synthetic */ C11X9 h;

    @Override // X.RunnableC19553311Vg, java.lang.Runnable
    public final void run() {
        C11XA c11xa;
        try {
            try {
                LIZJ(this.g);
                c11xa = this.g;
                c11xa.LJJJJIZL = false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.do.AdDownloadCompletedEventHandlerImpl$ListenInstallCorrectRunnable", "ru", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                c11xa = this.g;
                c11xa.LJJJJIZL = false;
            }
            C11MN.LIZ.LIZ(c11xa);
        } catch (Throwable th) {
            C11XA c11xa2 = this.g;
            c11xa2.LJJJJIZL = false;
            C11MN.LIZ.LIZ(c11xa2);
            throw th;
        }
    }

    public final void LIZJ(C11XA c11xa) throws JSONException {
        DownloadInfo downloadInfo;
        JSONObject jSONObjectLJIIJ;
        JSONObject jSONObject;
        if (c11xa == null || (downloadInfo = Downloader.getInstance(C11XO.LIZ()).getDownloadInfo(c11xa.LJFF)) == null) {
            return;
        }
        new JSONObject();
        try {
            if (c11xa.LJIJJLI.compareAndSet(false, true)) {
                if (!C11ZL.LJJII(c11xa) && !c11xa.LJIJ.get()) {
                    jSONObjectLJIIJ = LIZ(c11xa, downloadInfo);
                    if (c11xa.LJJ.compareAndSet(false, true) && c11xa.LJIL.get() && c11xa.LJJI.get() && (jSONObject = c11xa.LJJIIJZLJL) != null) {
                        C11UP.LIZLLL(jSONObjectLJIIJ, jSONObject);
                    } else {
                        C11X9.LJIILIIL().getClass();
                        JSONObject jSONObjectLJIIJJI = C11X9.LJIIJJI(c11xa, 1);
                        if (jSONObjectLJIIJJI != null && jSONObjectLJIIJJI.optInt("install_hijack_error_code") != -1) {
                            jSONObjectLJIIJ.putOpt("fail_status", Integer.valueOf(ReportExperiment.REPORT_RANDOM_MAX));
                            C11UP.LIZLLL(jSONObjectLJIIJ, jSONObjectLJIIJJI);
                        }
                        C11L4.LIZ.LIZJ(c11xa);
                        jSONObjectLJIIJ.put("install_result", "fail");
                    }
                    jSONObjectLJIIJ.putOpt("fail_status", Integer.valueOf(ReportExperiment.REPORT_RANDOM_MAX));
                    C11L4.LIZ.LIZJ(c11xa);
                    jSONObjectLJIIJ.put("install_result", "fail");
                } else {
                    int i = 4;
                    if (c11xa.LJJIIZ != 4) {
                        i = 3;
                    }
                    C11X9 c11x9 = this.h;
                    String str = c11xa.LIZ.LJFF;
                    c11x9.getClass();
                    jSONObjectLJIIJ = C11X9.LJIIJ(i, c11xa, str);
                    jSONObjectLJIIJ.put("install_result", "success");
                }
                C19531211Mt.LIZ.getClass();
                AdEventHandler.LJIIJJI(c11xa.LIZIZ.LIZ, "install_correct", jSONObjectLJIIJ, c11xa);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.AdDownloadCompletedEventHandlerImpl$ListenInstallCorrectRunnable", "trySendInstallCorrectEvent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public C19551211Ul(C11X9 c11x9, C11XA c11xa, int i) {
        this.h = c11x9;
        this.g = c11xa;
        this.d = i;
    }
}
