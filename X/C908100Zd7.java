package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0Zd7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C908100Zd7 {
    public final String LIZ;
    public final TransmitHandler LIZIZ;
    public final Map<String, RunnableC908120Zd9> LIZJ;

    public C908100Zd7(String str) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DyVideoViewLogger_<init>_handler");
        this.LIZIZ = transmitHandler;
        this.LIZJ = new HashMap();
        this.LIZ = str;
    }

    public final void LIZ(final String str, String str2, String str3) {
        final String string = str2;
        RunnableC908120Zd9 runnableC908120Zd9 = (RunnableC908120Zd9) ((HashMap) this.LIZJ).get(str);
        if (runnableC908120Zd9 == null) {
            if ("UNKNOWN".equals(string)) {
                if (PlayerSettingCenter.getVideoViewLogPrintTrace()) {
                    StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
                    StringBuilder sb = new StringBuilder();
                    for (int videoViewLogTraceStart = PlayerSettingCenter.getVideoViewLogTraceStart(); videoViewLogTraceStart <= PlayerSettingCenter.getVideoViewLogTraceEnd() && videoViewLogTraceStart < stackTrace.length; videoViewLogTraceStart++) {
                        sb.append(stackTrace[videoViewLogTraceStart].getClassName());
                        sb.append(Constants.COLON_SEPARATOR);
                        sb.append(stackTrace[videoViewLogTraceStart].getMethodName());
                        sb.append("->");
                    }
                    string = sb.toString();
                } else {
                    string = "-_-";
                }
            }
            final String str4 = this.LIZ;
            RunnableC908120Zd9 runnableC908120Zd92 = new RunnableC908120Zd9(str4, str, string) { // from class: X.0Zd8
                public CallbackRunnable _d_p;

                @Override // X.RunnableC908120Zd9, java.lang.Runnable
                public final void run() {
                    super.run();
                    ((HashMap) this.d.LIZJ).remove(str);
                }
            };
            StringBuilder sb2 = runnableC908120Zd92.b;
            sb2.append(str3);
            sb2.append(", ");
            ((HashMap) this.LIZJ).put(str, runnableC908120Zd92);
            this.LIZIZ.postDelayed(runnableC908120Zd92, PlayerSettingCenter.getVideoViewLogPrintTraceInternal());
            return;
        }
        StringBuilder sb3 = runnableC908120Zd9.b;
        sb3.append(str3);
        sb3.append(", ");
    }
}
