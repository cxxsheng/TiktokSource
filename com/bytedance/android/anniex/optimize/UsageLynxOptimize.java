package com.bytedance.android.anniex.optimize;

import X.C789480UrH;
import X.C789530UrM;
import X.C789580UrR;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.scene.handler.idle.TaskType;
import com.bytedance.android.anniex.scene.settings.SwitchCenter;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxViewBuilder;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class UsageLynxOptimize {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Type inference failed for: r3v0, types: [T, java.lang.Object] */
    public static void LIZIZ(List filteredUrls) {
        Intrinsics.checkNotNullParameter(filteredUrls, "filteredUrls");
        if (((Boolean) SwitchCenter.LJJ.getValue()).booleanValue()) {
            for (?? r3 : filteredUrls) {
                C789480UrH c789480UrH = new C789480UrH();
                c789480UrH.LIZJ = 100;
                c789480UrH.LJ = 0L;
                c789480UrH.LJFF = false;
                c789480UrH.LJI = r3;
                c789480UrH.LIZIZ = "preload_task_by_usage";
                c789480UrH.LJ = ((Number) SwitchCenter.LJJIJIIJI.getValue()).longValue();
                AFLambdaS377S0000000_19 r = AFLambdaS377S0000000_19.get$arr$(0);
                Intrinsics.checkNotNullParameter(r, "r");
                c789480UrH.LJII = r;
                C789530UrM.LIZ.LIZ(c789480UrH.LIZ(TaskType.NEXT_THRESHOLD_PREDICT));
            }
        }
    }

    public static void LIZ(LynxViewBuilderParams builderParams, LynxViewBuilder builder, String targetUrl) {
        String strLIZ;
        String str;
        Intrinsics.checkNotNullParameter(builderParams, "builderParams");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(targetUrl, "targetUrl");
        if (!((Boolean) SwitchCenter.LJIL.getValue()).booleanValue()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("config code cache targetUrl: ");
        sb.append(targetUrl);
        String strRelease = StringBuilderCache.release(sb);
        hybridLogger.getClass();
        HybridLogger.LIZIZ("UrlUsageTracker", strRelease, null, null);
        if ((!builderParams.LJIJI || (str = builderParams.LJIJJ) == null || str.length() == 0) && (strLIZ = C789580UrR.LIZ().LIZ(targetUrl)) != null) {
            builder.setEnableUserBytecode(true);
            builder.setBytecodeSourceUrl(strLIZ);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("enable code cache：");
            sb2.append(targetUrl);
            sb2.append(", cost:");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
            hybridLogger.i("UrlUsageTracker", StringBuilderCache.release(sb2), null, null);
        }
    }
}
