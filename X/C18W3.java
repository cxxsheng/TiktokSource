package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* renamed from: X.18W3, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18W3 {
    public static C18W3 LIZ;

    public static List LIZIZ() throws Throwable {
        JSONArray jSONArray;
        String strLJIIJJI = C18WR.LJII().LJIIJJI();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!C20464714vi.LIZIZ(strLJIIJJI)) {
                jSONArray = new JSONArray(strLJIIJJI);
            } else {
                jSONArray = new JSONArray();
            }
            SplashAdLogger splashAdLogger = SplashAdLogger.REQUEST;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("generate json array time : ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            splashAdLogger.d("SplashAdLocalDataLoader", StringBuilderCache.release(sb));
            List<C18YD> listLIZ = C21342318Xi.LIZ(jSONArray, 0L, true, false);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("parseSplashAdList time : ");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
            splashAdLogger.d("SplashAdLocalDataLoader", StringBuilderCache.release(sb2));
            return listLIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.SplashAdLocalDataLoader", "abParseSplashAdList", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static void LIZJ() {
        C18W1 c18w1LIZIZ = C18W1.LIZIZ();
        try {
            String string = C18WR.LJII().LIZ.getString("key_splash_ad_penalty_period", "");
            if (!TextUtils.isEmpty(string)) {
                JSONArray jSONArray = new JSONArray(string);
                if (jSONArray.length() == 2) {
                    long j = JSONArrayProtectorUtils.getLong(jSONArray, 0) * 1000;
                    long j2 = JSONArrayProtectorUtils.getLong(jSONArray, 1) * 1000;
                    if (j > 0) {
                        c18w1LIZIZ.LJI = j;
                    } else {
                        c18w1LIZIZ.getClass();
                    }
                    if (j2 > 0) {
                        c18w1LIZIZ.LJII = j2;
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.SplashAdLocalDataLoader", "restorePenaltyPeriod", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LIZ(C18W1 c18w1) {
        JSONArray jSONArray = null;
        String string = C18WR.LJII().LIZ.getString("splash_marketing_data", null);
        try {
            if (!C20464714vi.LIZIZ(string)) {
                jSONArray = new JSONArray(string);
            }
            List<C18YD> listLIZ = C21342318Xi.LIZ(jSONArray, 0L, true, false);
            Iterator it = ((ArrayList) listLIZ).iterator();
            while (it.hasNext()) {
                ((C18YD) it.next()).L = -101;
            }
            c18w1.LJIILIIL = listLIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.SplashAdLocalDataLoader", "abLoadMarketingSplashData", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
