package X;

import android.app.Activity;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.android.livesdk.config.LynxPageConfig;
import com.bytedance.android.livesdkapi.TTLiveServiceMiddleware;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PQu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C648970PQu {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(String chorusBusinessType) {
        Activity topActivity;
        IMiddlewareLiveService liveService;
        Intrinsics.checkNotNullParameter(chorusBusinessType, "chorusBusinessType");
        LynxPageConfig realTimeChorusEducationPage = C668970Q5s.LJJJJZI().getRealTimeChorusEducationPage();
        String strComponent1 = realTimeChorusEducationPage.component1();
        String strComponent2 = realTimeChorusEducationPage.component2();
        C07Y1 c07y1 = new C07Y1(strComponent1);
        c07y1.LIZIZ("url", strComponent2);
        c07y1.LIZLLL("url").LIZIZ("chorus_business_type", chorusBusinessType);
        IMiddlewareHostApp iMiddlewareHostApp = (IMiddlewareHostApp) ServiceManager.getService(IMiddlewareHostApp.class);
        if (iMiddlewareHostApp != null && (topActivity = iMiddlewareHostApp.getTopActivity()) != null && (liveService = TTLiveServiceMiddleware.getLiveService()) != null) {
            liveService.handleSchema(topActivity, c07y1.LIZJ());
        }
    }

    @JvmStatic
    public static final void LIZJ(String chorusBusinessType) {
        Activity topActivity;
        IMiddlewareLiveService liveService;
        Intrinsics.checkNotNullParameter(chorusBusinessType, "chorusBusinessType");
        LynxPageConfig lynxPageConfigLIZ = C668970Q5s.LJJJJZI().LIZ();
        String strComponent1 = lynxPageConfigLIZ.component1();
        String strComponent2 = lynxPageConfigLIZ.component2();
        C07Y1 c07y1 = new C07Y1(strComponent1);
        c07y1.LIZIZ("url", strComponent2);
        c07y1.LIZLLL("url").LIZIZ("chorus_business_type", chorusBusinessType);
        IMiddlewareHostApp iMiddlewareHostApp = (IMiddlewareHostApp) ServiceManager.getService(IMiddlewareHostApp.class);
        if (iMiddlewareHostApp != null && (topActivity = iMiddlewareHostApp.getTopActivity()) != null && (liveService = TTLiveServiceMiddleware.getLiveService()) != null) {
            liveService.handleSchema(topActivity, c07y1.LIZJ());
        }
    }

    @JvmStatic
    public static final void LIZ(int i, String segment, String chorusId, String curUserChorusScore) {
        Activity topActivity;
        IMiddlewareLiveService liveService;
        Intrinsics.checkNotNullParameter(segment, "segment");
        Intrinsics.checkNotNullParameter(chorusId, "chorusId");
        Intrinsics.checkNotNullParameter(curUserChorusScore, "curUserChorusScore");
        LynxPageConfig realTimeChorusRankList = C668970Q5s.LJJJJZI().getRealTimeChorusRankList();
        String strComponent1 = realTimeChorusRankList.component1();
        String strComponent2 = realTimeChorusRankList.component2();
        C07Y1 c07y1 = new C07Y1(strComponent1);
        c07y1.LIZIZ("url", strComponent2);
        C07Y1 c07y1LIZLLL = c07y1.LIZLLL("url");
        c07y1LIZLLL.LIZIZ("request_page", "info_area");
        c07y1LIZLLL.LIZIZ("song_name", C648850PQi.LJ());
        c07y1LIZLLL.LIZIZ("ksong_id", C648850PQi.LIZLLL());
        c07y1LIZLLL.LIZIZ("function_type", "chorus");
        c07y1LIZLLL.LIZIZ("function_type2", "chorus");
        c07y1LIZLLL.LIZIZ("live_type", C270760AcZ.LIZLLL());
        c07y1LIZLLL.LIZIZ("user_type", C270760AcZ.LJI());
        c07y1LIZLLL.LIZIZ("segment", segment);
        c07y1LIZLLL.LIZIZ("chorus_id", chorusId);
        c07y1LIZLLL.LIZIZ("cur_user_chorus_score", curUserChorusScore);
        c07y1LIZLLL.LIZIZ("cur_user_is_sing", String.valueOf(i));
        IMiddlewareHostApp iMiddlewareHostApp = (IMiddlewareHostApp) ServiceManager.getService(IMiddlewareHostApp.class);
        if (iMiddlewareHostApp != null && (topActivity = iMiddlewareHostApp.getTopActivity()) != null && (liveService = TTLiveServiceMiddleware.getLiveService()) != null) {
            liveService.handleSchema(topActivity, c07y1.LIZJ());
        }
    }
}
