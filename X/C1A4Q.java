package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.frameworks.baselib.network.TTNetInitMetrics;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.client.SsCall;
import com.bytedance.ttnet.HttpClient;
import com.bytedance.ttnet.TTNetInit;
import java.net.MalformedURLException;

/* renamed from: X.1A4Q, reason: invalid class name */
/* loaded from: classes41.dex */
public class C1A4Q implements InterfaceC1292740jdV {
    public static volatile C1A4Q LIZJ;
    public final C1A5E LIZ;
    public volatile int LIZIZ;

    public C1A4Q(C1A5E c1a5e) {
        this.LIZ = c1a5e;
    }

    @Override // com.bytedance.retrofit2.client.Client
    public final SsCall newSsCall(Request request) {
        try {
            return this.LIZ.newSsCall(request);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ttn.HttpClient$SsCronetHttpClientWrap", "newSsCall", "java/lang/Throwable", ProfileManager.VERSION);
            if (!(th instanceof MalformedURLException) && (th.getMessage() == null || !th.getMessage().contains("MalformedURLException"))) {
                Logger.debug();
                TTNetInitMetrics.CronetInitMode cronetInitMode = TTNetInitMetrics.LJ().LIZ;
                if (cronetInitMode == TTNetInitMetrics.CronetInitMode.PRE_INIT || cronetInitMode == TTNetInitMetrics.CronetInitMode.FORCE_INIT) {
                    int i = this.LIZIZ + 1;
                    this.LIZIZ = i;
                    if (i > 3) {
                        if (!C2177601A4d.LJ.get()) {
                            Logger.debug();
                            HttpClient.sIsCronetException = true;
                        }
                        String strLIZIZ = C1280820jKH.LIZIZ(th);
                        HttpClient.sCronetExceptionMessage = strLIZIZ;
                        if (strLIZIZ.length() > 256) {
                            HttpClient.sCronetExceptionMessage = HttpClient.sCronetExceptionMessage.substring(0, 256);
                        }
                    }
                }
            }
            TTNetInit.notifyColdStartFinish();
            if (request.getMetrics() != null) {
                String strLIZIZ2 = C1280820jKH.LIZIZ(th);
                if (strLIZIZ2.length() > 1024) {
                    strLIZIZ2 = strLIZIZ2.substring(0, 1024);
                }
                request.getMetrics().requestFallbackMessage = strLIZIZ2;
                request.getMetrics().requestFallbackReason = 10;
                Logger.debug();
            }
            return HttpClient.OK3_IMPL.LIZ().newSsCall(request);
        }
    }
}
