package X;

import com.bytedance.bdp.app.interactgame.biz.debug.InteractDebugLocalDataHelper;
import com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerService;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.util.ChannelUtil;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IYs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C472670IYs {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(MetaInfo metaInfo) {
        if (metaInfo != null && metaInfo.isLandScape) {
            return true;
        }
        if (ChannelUtil.isLocalTest()) {
            return Intrinsics.areEqual(InteractDebugLocalDataHelper.LIZ(InteractDebugLocalDataHelper.INSTANCE, "orientation"), "0");
        }
        return false;
    }

    @JvmStatic
    public static final Pair<Integer, Integer> LIZ(BdpAppContext appContext, int i, int i2) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (Intrinsics.areEqual(((InteractLaunchSchedulerService) appContext.getService(InteractLaunchSchedulerService.class)).getLaunchType(), "view")) {
            return new Pair<>(Integer.valueOf(i), Integer.valueOf(i2));
        }
        MetaInfo metaInfo = appContext.getAppInfo().getMetaInfo();
        if (metaInfo != null && metaInfo.isLandScape && i2 > i) {
            return new Pair<>(Integer.valueOf(i2), Integer.valueOf(i));
        }
        return new Pair<>(Integer.valueOf(i), Integer.valueOf(i2));
    }
}
