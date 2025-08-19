package X;

import android.app.Application;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.ForestConfig;
import com.bytedance.forest.model.GeckoConfig;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.TeaAgent;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zWE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1903270zWE {
    public static final C1903270zWE LIZ = new C1903270zWE();

    public final void LIZ(C1903260zWD request, C1903230zWA listener) {
        Forest forest;
        Application application;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1903290zWG c1903290zWG = C1903290zWG.LIZ;
        if (C1903290zWG.LIZIZ == null) {
            synchronized (c1903290zWG) {
                try {
                    String strLIZ = C1532150pre.LJ.LIZ();
                    Intrinsics.checkNotNullExpressionValue(strLIZ, "getGeckoAccessKey(...)");
                    AppContextManager appContextManager = AppContextManager.INSTANCE;
                    long appId = appContextManager.getAppId();
                    String bussinessVersionName = appContextManager.getBussinessVersionName();
                    String serverDeviceId = TeaAgent.getServerDeviceId();
                    Intrinsics.checkNotNullExpressionValue(serverDeviceId, "getServerDeviceId(...)");
                    GeckoConfig geckoConfig = new GeckoConfig(appId, strLIZ, "offlineX", bussinessVersionName, serverDeviceId, "cn", true);
                    String str = C1532120prb.LIZ;
                    ForestConfig forestConfig = new ForestConfig("gecko.zijieapi.com", geckoConfig, null, 4, null);
                    Context applicationContext = appContextManager.getApplicationContext();
                    if ((applicationContext instanceof Application) && (application = (Application) applicationContext) != null) {
                        forest = new Forest(application, forestConfig);
                        C1903290zWG.LIZIZ = forest;
                    } else {
                        forest = null;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.aic.ge.for66", "gorinfor5cli", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        C765390TtW c765390TtW = C765390TtW.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("init forest fail: ");
                        sb.append(thM1869exceptionOrNullimpl.getMessage());
                        C1G59.LJIILIIL(c765390TtW, StringBuilderCache.release(sb));
                    }
                }
            }
        } else {
            forest = C1903290zWG.LIZIZ;
        }
        if (forest == null) {
            listener.onFailed("forest is null");
            return;
        }
        String str2 = request.LIZLLL;
        RequestParams requestParams = new RequestParams(null, 1, null);
        requestParams.setChannel(request.LIZIZ);
        requestParams.setBundle(request.LIZJ);
        forest.fetchResourceAsync(str2, requestParams, new ALambdaS921S0100000_37((InterfaceC1903220zW9) listener, 316));
    }
}
