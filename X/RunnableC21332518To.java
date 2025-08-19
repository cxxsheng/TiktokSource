package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18To, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class RunnableC21332518To implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C18YD a;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        JSONObject jSONObjectLJJIIJZLJL = C21342318Xi.LJJIIJZLJL();
        if (jSONObjectLJJIIJZLJL == null) {
            jSONObjectLJJIIJZLJL = new JSONObject();
        }
        try {
            SplashAdLogger splashAdLogger = SplashAdLogger.REQUEST;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("广告展示次数增加了，增加后的次数为:");
            sb.append(this.a.L0);
            splashAdLogger.aLogD("SplashAd", StringBuilderCache.release(sb), 0L);
            jSONObjectLJJIIJZLJL.put(String.valueOf(this.a.k), this.a.L0);
            C18WR c18wrLJII = C18WR.LJII();
            c18wrLJII.LIZ.storeString("key_splash_show_times_map", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJJIIJZLJL));
            c18wrLJII.LIZJ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.mo.SplashAd$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public RunnableC21332518To(C18YD c18yd) {
        this.a = c18yd;
    }
}
