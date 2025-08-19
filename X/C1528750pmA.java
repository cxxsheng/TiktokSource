package X;

import android.app.Application;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.ForestConfig;
import com.bytedance.forest.model.GeckoConfig;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.poi.toolkit.res.MobUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.language.RegionHelper;
import com.ss.android.ugc.aweme.res.ForestConfigSeriveImpl;
import com.ss.android.ugc.aweme.res.IForestConfigService;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pmA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1528750pmA {
    public static final C1528750pmA LIZ = new C1528750pmA();
    public static volatile Forest LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public final Forest LIZ() {
        Forest forest;
        Application application;
        if (LIZIZ == null) {
            synchronized (this) {
                IForestConfigService iForestConfigServiceLIZJ = ForestConfigSeriveImpl.LIZJ();
                try {
                    String geckoAccessKey = iForestConfigServiceLIZJ.getGeckoAccessKey();
                    AppContextManager appContextManager = AppContextManager.INSTANCE;
                    long appId = appContextManager.getAppId();
                    String bussinessVersionName = appContextManager.getBussinessVersionName();
                    String serverDeviceId = TeaAgent.getServerDeviceId();
                    Intrinsics.checkNotNullExpressionValue(serverDeviceId, "getServerDeviceId(...)");
                    String currentRegionCode = RegionHelper.getCurrentRegionCode();
                    Intrinsics.checkNotNullExpressionValue(currentRegionCode, "getCurrentRegionCode(...)");
                    Map map = null;
                    Object[] objArr = 0;
                    GeckoConfig geckoConfig = new GeckoConfig(appId, geckoAccessKey, "offlineX", bussinessVersionName, serverDeviceId, currentRegionCode, true);
                    iForestConfigServiceLIZJ.getGeckoHost();
                    ForestConfig forestConfig = new ForestConfig("gecko.zijieapi.com", geckoConfig, map, 4, objArr == true ? 1 : 0);
                    Context applicationContext = appContextManager.getApplicationContext();
                    forest = null;
                    if ((applicationContext instanceof Application) && (application = (Application) applicationContext) != null) {
                        forest = new Forest(application, forestConfig);
                        LIZIZ = forest;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.p.too3.res28.for30", "gorinfor5cli", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        MobUtils.LIZ(MobUtils.FailCode.INIT, thM1869exceptionOrNullimpl.getMessage());
                    }
                }
            }
            return forest;
        }
        return LIZIZ;
    }
}
