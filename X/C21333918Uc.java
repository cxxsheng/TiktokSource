package X;

import android.content.Context;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.common.SplashSDKManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi;
import java.util.List;

/* renamed from: X.18Uc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21333918Uc implements InterfaceC21334018Ud {
    public final /* synthetic */ C18UD LIZ;
    public final /* synthetic */ SplashSDKManager LIZIZ;

    public final boolean LIZ() {
        String strName;
        List<String> listLIZIZ = this.LIZ.LIZIZ();
        if (listLIZIZ != null) {
            IRouteMonitorApi iRouteMonitorApiLJJJJLL = RouteMonitor.LJJJJLL();
            if (iRouteMonitorApiLJJJJLL != null) {
                strName = iRouteMonitorApiLJJJJLL.getLaunchMode().name();
            } else {
                strName = "";
            }
            if (listLIZIZ.contains(strName)) {
                C18NE.LIZ(new C18MI("filter", 1000));
                C18TJ.LJFF("filter_by_launch_model", false);
                C18VN.LIZLLL.getClass();
                C18WS.LIZJ().getClass();
                C18WS.LJIIIZ(5, false);
                SplashAdLogger splashAdLogger = SplashAdLogger.PICK;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("服务端过滤此次类型的启动 $launchMode;下发集合是 ");
                sb.append(listLIZIZ);
                splashAdLogger.i("SplashSDKManager", StringBuilderCache.release(sb));
                return false;
            }
            return true;
        }
        return true;
    }

    public C21333918Uc(SplashSDKManager splashSDKManager, C18WQ c18wq, Context context) {
        this.LIZIZ = splashSDKManager;
        this.LIZ = c18wq;
    }
}
