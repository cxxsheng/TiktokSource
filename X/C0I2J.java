package X;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.snapboost.ClassList;
import com.bytedance.common.profilesdk.snapboost.SnapBoost;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.extensions.ISnapBoostClassesProvider;
import com.ss.android.ugc.aweme.experiment.CameraRecordSnapBoostExperiment;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.services.IExternalService;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0I2J, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I2J {
    public static void LIZ() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        LIZIZ();
        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
        ALog.i("SnapBoost", "SnapBoostTask_optSearch reflect took " + jUptimeMillis2 + "ms");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("commit_took", jUptimeMillis2);
        C0I2K.LIZ(eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("operation_type", "reflect");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("aweme_performance_profile_editor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.legoImp.task.SnapBoostTask", "com.ss.android.ugc.aweme.legoImp.task.SnapBoostTask$Companion", "optClasses", "(Landroid/content/Context;)V", "0");
        if (((Boolean) CameraRecordSnapBoostExperiment.LIZ.getValue()).booleanValue()) {
            IExternalService.Companion.asyncSpi(null).execute(AFLambdaS365S0000000_12.get$arr$(467));
        }
    }

    public static void LIZIZ() {
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_discover_extensions_ISnapBoostClassesProvider = MonsterSingleTon.com_ss_android_ugc_aweme_discover_extensions_ISnapBoostClassesProvider(false);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_discover_extensions_ISnapBoostClassesProvider, "getServices(...)");
        Iterator it = setCom_ss_android_ugc_aweme_discover_extensions_ISnapBoostClassesProvider.iterator();
        while (it.hasNext()) {
            String strLIZ = ((ISnapBoostClassesProvider) it.next()).LIZ();
            if (strLIZ != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                ClassList.PreloadResult preloadResultTryPreloadClasses = SnapBoost.findClassList(strLIZ).tryPreloadClasses();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SnapBoostTask tryPreloadClasses Name:");
                sb.append(strLIZ);
                sb.append(" Dur:");
                sb.append(SystemClock.uptimeMillis() - jUptimeMillis);
                sb.append(" loadedCount:");
                sb.append(preloadResultTryPreloadClasses.getLoadedCount());
                sb.append(" notFoundCount:");
                sb.append(preloadResultTryPreloadClasses.getNotFoundCount());
                ALog.i("SnapBoost", StringBuilderCache.release(sb));
            }
        }
    }
}
