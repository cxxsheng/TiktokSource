package X;

import Y.ACallableS27S1100000_44;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IMonitorDepend;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.core.event.SplashMonitorEventManager;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18WL, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18WL extends AbstractC21332118Tk {
    public static long LJIIIIZZ;
    public static volatile boolean LJIIIZ;
    public final CopyOnWriteArrayList<String> LJII = new CopyOnWriteArrayList<>();

    @Override // com.ss.android.ad.splash.core.network.AbsSplashRequest
    public final boolean LIZIZ() {
        return true;
    }

    @Override // com.ss.android.ad.splash.core.network.AbsSplashRequest
    public final void LJ(String adStatus) {
        Intrinsics.checkNotNullParameter(adStatus, "adStatus");
        SplashAdLogger.REQUEST.d("SplashSearchRequest", "preload begins...");
        long jCurrentTimeMillis = System.currentTimeMillis();
        LJIIIIZZ = System.currentTimeMillis();
        try {
            Future futureSubmit = C18WZ.LIZIZ.submit(new ACallableS27S1100000_44(this, adStatus, 7));
            Intrinsics.checkNotNullExpressionValue(futureSubmit, "getNetWorkExecutor().sub…dUrl(), params)\n        }");
            if (LIZJ((C18W6) futureSubmit.get(30L, TimeUnit.SECONDS), jCurrentTimeMillis, null, null)) {
                List<C18YD> list = C18W1.LIZIZ().LIZ;
                C18XQ c18xqLJI = C18XQ.LJI();
                List<C18YD> list2 = C18W1.LIZIZ().LIZ;
                c18xqLJI.getClass();
                C18XQ.LJIIIIZZ(list2);
                LJFF(this.LJFF, list, this.LJI);
                C21344018Xz c21344018Xz = C18WR.LJII().LIZ;
                c21344018Xz.erase("key_last_request_show_ads");
                c21344018Xz.apply();
                SplashAdLogger.PICK.aLogI("SplashAdRepertory", "clearLastRequestShowAds清理完成", 0L);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.n.SplashSearchRequest", "realRequestSplash", "java/lang/Exception", ProfileManager.VERSION);
            Lazy<SplashMonitorEventManager> lazy = SplashMonitorEventManager.LJ;
            SplashMonitorEventManager splashMonitorEventManagerLIZ = C21331618Tf.LIZ();
            boolean z = this.LIZ;
            String stackTraceString = Log.getStackTraceString(e);
            splashMonitorEventManagerLIZ.getClass();
            SplashMonitorEventManager.LJ(stackTraceString, z);
            C18XO.LIZ().LIZJ(false);
            SplashAdLogger.REQUEST.aLogE("SplashSearchRequest", "请求数据失败，原因未知，可能出现了 Exception", e, 0L);
            IMonitorDepend iMonitorDepend = C1544500qBZ.LIZJ;
            if (iMonitorDepend != null) {
                iMonitorDepend.ensureNotReachHere(e, "Search RequestSplash", null);
            }
        }
    }
}
