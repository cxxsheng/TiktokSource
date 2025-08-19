package X;

import com.benchmark.strategy.nativePort.ByteBenchFeatureCenterPort;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0RfU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C705730RfU {
    @JvmStatic
    public static final void LIZ(String poolName, Function0<C705740RfV> builder) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(poolName, "poolName");
        Intrinsics.checkNotNullParameter(builder, "builder");
        try {
            JSONObject jSONObject = builder.invoke().LIZ;
            if (C2268001Dj9.LJIJI.LIZIZ()) {
                ByteBenchFeatureCenterPort.LIZ(poolName, jSONObject);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.t.btc.btc1", "regfea", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ToolsLogUtil.e(C530450KkS.LIZIZ, "registerFeature failed", thM1869exceptionOrNullimpl);
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl, "");
        }
    }

    @JvmStatic
    public static final void LIZIZ(String poolName, String levelName) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(poolName, "poolName");
        Intrinsics.checkNotNullParameter(levelName, "levelName");
        try {
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(levelName);
            if (C2268001Dj9.LJIJI.LIZIZ()) {
                ByteBenchFeatureCenterPort.LIZIZ(poolName, listListOf);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.t.btc.btc1", "unregfea", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ToolsLogUtil.e(C530450KkS.LIZIZ, "unRegisterFeature failed", thM1869exceptionOrNullimpl);
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl, "");
        }
    }
}
