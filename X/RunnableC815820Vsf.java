package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.ICrossPlatformLegacyService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Vsf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class RunnableC815820Vsf implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ JSONObject a;
    public final /* synthetic */ JsMsg b;
    public final /* synthetic */ JSONObject c;
    public final /* synthetic */ C815800Vsd d;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        int i;
        int i2;
        final int i3 = 63;
        final int i4 = 0;
        try {
            String string = JSONObjectProtectorUtils.getString(this.a, "user_id");
            long j = ((ICrossPlatformLegacyService) ServiceManagerExt.LIZIZ(ICrossPlatformLegacyService.class)).queryUser(this.a.optString("sec_user_id"), string).roomId;
            if (j == 0) {
                i2 = 47;
                i = 0;
            } else {
                i = 1;
                i2 = 31;
            }
            this.a.put("room_id", String.valueOf(j));
            i4 = i;
            i3 = i2;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.AwemeParamMethod$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.web.j.AwemeParamMethod$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        Worker.postMain(new Runnable() { // from class: X.0Vse
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                if (i3 != 47) {
                    RunnableC815820Vsf runnableC815820Vsf = this.c;
                    runnableC815820Vsf.d.open(runnableC815820Vsf.b.params);
                }
                RunnableC815820Vsf runnableC815820Vsf2 = this.c;
                C815800Vsd c815800Vsd = runnableC815820Vsf2.d;
                JSONObject jSONObject = runnableC815820Vsf2.c;
                int i5 = i4;
                c815800Vsd.getClass();
                try {
                    jSONObject.put("code", i5);
                } catch (JSONException e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.web.j.awe34", "seres18js", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                }
                RunnableC815820Vsf runnableC815820Vsf3 = this.c;
                C815800Vsd c815800Vsd2 = runnableC815820Vsf3.d;
                c815800Vsd2.a.invokeJsCallback(c815800Vsd2.b, runnableC815820Vsf3.a);
            }
        });
    }

    public RunnableC815820Vsf(C815800Vsd c815800Vsd, JSONObject jSONObject, JsMsg jsMsg, JSONObject jSONObject2) {
        this.d = c815800Vsd;
        this.a = jSONObject;
        this.b = jsMsg;
        this.c = jSONObject2;
    }
}
