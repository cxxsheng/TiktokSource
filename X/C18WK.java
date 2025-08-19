package X;

import Y.ACallableS27S1100000_44;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IMonitorDepend;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.core.event.SplashMonitorEventManager;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18WK, reason: invalid class name */
/* loaded from: classes40.dex */
public class C18WK extends AbstractC21332118Tk {
    public static volatile long LJIIIIZZ;
    public static long LJIIIZ = 20000;
    public static final /* synthetic */ int LJIIJ = 0;
    public final Map<String, String> LJII = new LinkedHashMap();

    @Override // com.ss.android.ad.splash.core.network.AbsSplashRequest
    public boolean LIZIZ() {
        if (System.currentTimeMillis() - LJIIIIZZ > LJIIIZ) {
            return true;
        }
        return false;
    }

    public void LJII(long j) {
        LJIIIIZZ = j;
    }

    @Override // com.ss.android.ad.splash.core.network.AbsSplashRequest
    public final void LJ(String adStatus) {
        Intrinsics.checkNotNullParameter(adStatus, "adStatus");
        SplashAdLogger.REQUEST.d("SplashPreloadRequest", "preload begins...");
        long jCurrentTimeMillis = System.currentTimeMillis();
        LJII(jCurrentTimeMillis);
        try {
            Future futureSubmit = C18WZ.LIZIZ.submit(new ACallableS27S1100000_44(this, adStatus, 6));
            Intrinsics.checkNotNullExpressionValue(futureSubmit, "getNetWorkExecutor().sub…dUrl(), params)\n        }");
            if (LIZJ((C18W6) futureSubmit.get(30L, TimeUnit.SECONDS), jCurrentTimeMillis, null, null)) {
                List<C18YD> list = C18W1.LIZIZ().LIZ;
                C18XQ c18xqLJI = C18XQ.LJI();
                ArrayList arrayList = new ArrayList();
                if (list != null) {
                    for (C18YD it : list) {
                        Intrinsics.checkNotNullExpressionValue(it, "it");
                        arrayList.add(it);
                    }
                }
                List<C18YD> list2 = C18W1.LIZIZ().LJIILIIL;
                if (list2 != null) {
                    for (C18YD it2 : list2) {
                        Intrinsics.checkNotNullExpressionValue(it2, "it");
                        arrayList.add(it2);
                    }
                }
                c18xqLJI.getClass();
                C18XQ.LJIIIIZZ(arrayList);
                LJFF(this.LJFF, list, this.LJI);
                C21344018Xz c21344018Xz = C18WR.LJII().LIZ;
                c21344018Xz.erase("key_last_request_show_ads");
                c21344018Xz.apply();
                SplashAdLogger.PICK.aLogI("SplashAdRepertory", "clearLastRequestShowAds清理完成", 0L);
                return;
            }
            String str = C18WZ.LIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.n.SplashPreloadRequest", "realRequestSplash", "java/lang/Exception", ProfileManager.VERSION);
            Lazy<SplashMonitorEventManager> lazy = SplashMonitorEventManager.LJ;
            SplashMonitorEventManager splashMonitorEventManagerLIZ = C21331618Tf.LIZ();
            boolean z = this.LIZ;
            String stackTraceString = Log.getStackTraceString(e);
            splashMonitorEventManagerLIZ.getClass();
            SplashMonitorEventManager.LJ(stackTraceString, z);
            C18XO.LIZ().LIZJ(false);
            SplashAdLogger.REQUEST.aLogE("SplashPreloadRequest", "请求数据失败，原因未知，出现了 Exception", e, 0L);
            if (C18WZ.LJJIIJ != null) {
                Log.getStackTraceString(e);
            }
            IMonitorDepend iMonitorDepend = C1544500qBZ.LIZJ;
            if (iMonitorDepend != null) {
                iMonitorDepend.ensureNotReachHere(e, "Preload RequestSplash", null);
            }
        }
    }
}
