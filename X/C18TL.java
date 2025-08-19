package X;

import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashDisableLogReport;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.common.SplashSDKManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.init.interceptor.SplashAdInterceptorManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.log.point.MobTracePoint;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdCachePickServiceImpl;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdCachePickState;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdRealtimeHelper;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18TL, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18TL implements C18TM {
    public final /* synthetic */ Context LIZ;

    public C18TL(Context context) {
        this.LIZ = context;
    }

    public final boolean LIZ(C18YD c18yd) {
        int i;
        String adId = c18yd.M;
        int i2 = c18yd.L;
        boolean z = false;
        if (i2 == -1) {
            i = 1;
        } else {
            i = 0;
        }
        int i3 = c18yd.F;
        Intrinsics.checkNotNullParameter(adId, "adId");
        C18TJ.LIZ = adId;
        C18TJ.LIZIZ = i;
        C18TJ.LJFF = i3;
        C18TJ.LIZJ = i2;
        if (!SplashDisableLogReport.LIZ() && !C18TJ.LJIIIIZZ) {
            C18TJ.LJIIIIZZ = true;
            C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP("draw_ad", "pick_start", null, null, null, null, "top_view", 60));
            c1570200qr1LIZ.LJIILIIL.LIZJ(C18TJ.LIZ, "splash_id");
            c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(C18TJ.LIZIZ), "splash_ad_type");
            c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(C18TJ.LIZJ), "splash_show_type");
            c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(C18TJ.LJFF), "ad_load_type");
            c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(C18TJ.LIZLLL ? 1 : 0), "is_cold_start");
            c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(C18TJ.LJ ? 1 : 0), "is_app_cold_start");
            c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(C18TJ.LJI ? 1 : 0), "is_for_real_time");
            c1570200qr1LIZ.LIZIZ();
        }
        C18NF.LJ(adId, C18TQ.LIZIZ(c18yd, SplashSDKManager.LIZJ.LIZIZ, SplashAdRealtimeHelper.LIZJ()));
        C18NF.LIZ(adId, new MobTracePoint(MobTracePoint.Mob.PICK_START));
        C18NF.LIZ(adId, new C19893412ll("pick_cost"));
        if (SplashAdCachePickState.PRE_PICKING == SplashAdCachePickServiceImpl.LIZLLL().LIZ()) {
            z = true;
        }
        Map<String, C18T0> map = SplashAdInterceptorManager.LIZ;
        boolean z2 = !SplashAdInterceptorManager.LIZLLL(AppContextManager.INSTANCE.getApplicationContext(), adId, z);
        C18NF.LIZ(adId, new C19893412ll("pick_cost"));
        SplashAdLogger splashAdLogger = SplashAdLogger.PICK;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isOriginSplashAdPlayReadyV2 show id:");
        sb.append(adId);
        sb.append(" result:");
        sb.append(z2);
        splashAdLogger.i("SplashSDKManager", StringBuilderCache.release(sb));
        return z2;
    }
}
