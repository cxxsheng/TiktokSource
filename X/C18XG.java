package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.core.event.SplashMonitorEventManager;
import com.ss.android.ad.splash.core.ui.parallax.BDASplashParallaxStrategy;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONObject;

/* renamed from: X.18XG, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18XG {
    public static boolean LIZ() {
        C19898812md c19898812md;
        JSONObject jSONObject;
        BDASplashParallaxStrategy.LJJIIZI.getClass();
        if (C18XH.LIZ() && (c19898812md = C18WZ.LIZLLL().LJJIFFI) != null) {
            if (c19898812md.LIZIZ() == 2) {
                return true;
            }
            if (c19898812md.LIZIZ() == 1) {
                String string = C18WR.LJII().LIZ.getString("key_parallax_fallback_info", "");
                C19898812md c19898812md2 = C18WZ.LIZLLL().LJJIFFI;
                if (string != null && string.length() != 0 && c19898812md2 != null) {
                    try {
                        jSONObject = new JSONObject(string);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.co.ui.parallax.BDASplashParallaxStrategy$Companion", "getParallaxCacheInfo", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    if (((int) (((System.currentTimeMillis() - jSONObject.optLong("timestamp")) / 1000) / 86400)) > c19898812md2.LIZJ()) {
                        C21344018Xz c21344018Xz = C18WR.LJII().LIZ;
                        c21344018Xz.erase("key_parallax_fallback_info");
                        c21344018Xz.apply();
                        Lazy<SplashMonitorEventManager> lazy = SplashMonitorEventManager.LJ;
                        C21331618Tf.LIZ().getClass();
                        HashMap map = new HashMap();
                        map.put("sence", "style_load");
                        SplashMonitorEventManager.LIZ("bdas_parallax_fallback_monitor", map);
                    } else if (!jSONObject.optBoolean("enable")) {
                        return true;
                    }
                } else {
                    Lazy<SplashMonitorEventManager> lazy2 = SplashMonitorEventManager.LJ;
                    C21331618Tf.LIZ().getClass();
                    HashMap map2 = new HashMap();
                    map2.put("sence", "style_load");
                    SplashMonitorEventManager.LIZ("bdas_parallax_fallback_monitor", map2);
                }
            }
        }
        return false;
    }
}
