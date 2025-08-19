package com.bytedance.android.annie.resource;

import X.C1482780oa1;
import X.C1482800oa3;
import X.C1483740obZ;
import X.C1484260ocP;
import X.C1533060pt7;
import X.C1536950pzO;
import X.C1537550q0M;
import android.app.Application;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.ForestConfig;
import com.bytedance.forest.model.GeckoConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ForestLoader {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(41));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(42));
    public static volatile Forest LIZJ;

    public static Forest LIZ() {
        Object objCreateFailure;
        if (LIZJ == null) {
            try {
                String strLIZ = C1536950pzO.LIZ(null);
                C1482800oa3.LIZIZ().getClass();
                C1483740obZ c1483740obZ = C1482780oa1.LIZ;
                long j = c1483740obZ.LIZ;
                String strLIZJ = C1536950pzO.LIZJ();
                C1482800oa3.LIZIZ().getClass();
                String str = c1483740obZ.LIZLLL;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                GeckoConfig geckoConfig = new GeckoConfig(j, strLIZ, strLIZJ, str, C1536950pzO.LIZIZ(), "cn", false);
                String strLIZ2 = C1533060pt7.LIZ();
                C1482800oa3.LIZIZ().getClass();
                long j2 = c1483740obZ.LIZ;
                C1482800oa3.LIZIZ().getClass();
                String str3 = c1483740obZ.LIZLLL;
                if (str3 != null) {
                    str2 = str3;
                }
                GeckoConfig geckoConfig2 = new GeckoConfig(j2, strLIZ2, "offlineX", str2, C1536950pzO.LIZIZ(), "cn", true);
                Application applicationLIZ = C1482800oa3.LIZ();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(C1536950pzO.LIZ(null), geckoConfig);
                linkedHashMap.put(C1533060pt7.LIZ(), geckoConfig2);
                ForestConfig forestConfig = new ForestConfig("gecko.zijieapi.com", geckoConfig, linkedHashMap);
                Lazy lazy = LIZ;
                if (((C1537550q0M) lazy.getValue()).LIZIZ() > 0) {
                    forestConfig.LIZJ = ((C1537550q0M) lazy.getValue()).LIZIZ() * 1048576;
                }
                Lazy lazy2 = LIZIZ;
                Integer preloadMemSize = (Integer) lazy2.getValue();
                Intrinsics.checkNotNullExpressionValue(preloadMemSize, "preloadMemSize");
                if (preloadMemSize.intValue() > 0) {
                    forestConfig.LIZLLL = ((Integer) lazy2.getValue()).intValue() * 1048576;
                }
                forestConfig.setEnableNegotiation(true);
                LIZJ = new Forest(applicationLIZ, forestConfig);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann.res2.for30", "gorinfor5cli", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1484260ocP.LIZJ("ForestLoader", thM1869exceptionOrNullimpl, false);
            }
        }
        return LIZJ;
    }
}
