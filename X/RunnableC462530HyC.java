package X;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: X.0HyC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC462530HyC implements Runnable {
    public static boolean b;
    public CallbackRunnable _d_p;
    public final InterfaceC462630HyM a;

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String appId;
        try {
            HashMap map = new HashMap();
            C462510HyA c462510HyA = C462600HyJ.LIZ;
            InterfaceC462550HyE interfaceC462550HyE = c462510HyA.LIZ;
            if (interfaceC462550HyE != null) {
                interfaceC462550HyE.getHost();
                str = "https://praisewindow.ugsdk.cn";
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            map.put(Constants.PACKAGE_NAME, c462510HyA.LIZJ());
            InterfaceC462550HyE interfaceC462550HyE2 = c462510HyA.LIZ;
            if (interfaceC462550HyE2 != null) {
                appId = interfaceC462550HyE2.getAppId();
            } else {
                appId = null;
            }
            map.put(Constants.APP_ID, appId);
            map.put("token", "WGzRHALelikNBSunxKOJhZyBWtAqZCEAcZYTuXzpLRX");
            map.put("source", "window");
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("/zebra/praise/url");
            c462510HyA.getClass();
            if (TextUtils.isEmpty(null)) {
                ((C462560HyF) this.a).LIZ();
                return;
            }
            JSONObject jSONObject = new JSONObject((String) null);
            int iOptInt = jSONObject.optInt("code");
            jSONObject.optString("message");
            if (iOptInt == 0) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                final String strOptString = "";
                if (jSONObjectOptJSONObject != null) {
                    strOptString = jSONObjectOptJSONObject.optString("deep_link");
                }
                if (!TextUtils.isEmpty(strOptString)) {
                    final C462560HyF c462560HyF = (C462560HyF) this.a;
                    c462560HyF.LIZIZ.LIZ.post(new Runnable() { // from class: X.0HyB
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            RunnableC462530HyC.b = false;
                            Intent intent = new Intent("android.intent.action.VIEW");
                            intent.setData(Uri.parse(strOptString));
                            intent.setFlags(268435456);
                            try {
                                C462600HyJ.LIZ.LJ(c462560HyF.LIZ, intent);
                                C462540HyD.onMarketEvent(c462560HyF.LIZIZ.LIZJ);
                            } catch (ActivityNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.praisedialoglib.man.PraiseDialogManager$10$1", "ru", "android/content/ActivityNotFoundException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                c462560HyF.LIZIZ.LJI(true);
                            }
                        }
                    });
                    return;
                } else {
                    ((C462560HyF) this.a).LIZ();
                    return;
                }
            }
            ((C462560HyF) this.a).LIZ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.praisedialoglib.req1.GetXiaomiDeeplinkThread", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            ((C462560HyF) this.a).LIZ();
        }
    }

    public RunnableC462530HyC(C462560HyF c462560HyF) {
        this.a = c462560HyF;
    }
}
