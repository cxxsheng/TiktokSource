package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.apt.sharedpref.HomeSpManager;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.main.MainTabPreferences;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HnM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC455810HnM implements Runnable {
    public static final RunnableC455810HnM a = new RunnableC455810HnM();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        ThreadPlus.submitRunnable(new Runnable() { // from class: X.0HnL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String string = KevaSpAopHook.getSharedPreferences(C455790HnK.LJ.d, "aweme_ug_data_sdk_setting", 0).getString("settings", "");
                if (!TextUtils.isEmpty(string)) {
                    try {
                        JSONObject jSONObject = new JSONObject(string);
                        synchronized (C455790HnK.LIZ) {
                            RunnableC455770HnI runnableC455770HnI = new RunnableC455770HnI(jSONObject);
                            if (!((MainTabPreferences) HomeSpManager.getSP(AppContextManager.INSTANCE.getApplicationContext(), MainTabPreferences.class)).getShouldShowPrivacyPolicyDialog(true) && !ComplianceServiceProvider.businessService().isGuestMode()) {
                                runnableC455770HnI.run();
                            } else {
                                C455790HnK.LIZIZ = runnableC455770HnI;
                            }
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.gro3.UniqueIdTask", "getOldSettings", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        });
    }
}
