package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lego.utils.ProcessUtils;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02h4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class CallableC697102h4 implements Callable {
    @Override // java.util.concurrent.Callable
    public final Object call() throws JSONException {
        String curProcessName;
        try {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            if (applicationContext != null) {
                curProcessName = ProcessUtils.getCurProcessName(applicationContext);
            } else {
                curProcessName = "";
            }
            int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - C697202h5.LIZ) / 1000);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("time", iCurrentTimeMillis);
            jSONObject.put("processName", curProcessName);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("background_start_sucess", jSONObject, "com.ss.android.ugc.aweme.logger.BackgroundStartReport", "com.ss.android.ugc.aweme.logger.BackgroundStartReport", "lambda$reportBackgroundStartUseTime$0", "()Ljava/lang/Object;", ProfileManager.VERSION);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.log3.bac14", "lam4bastusetim8", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
