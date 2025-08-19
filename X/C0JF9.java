package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JF9, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JF9 {
    public static final List<Function2<Integer, Boolean, Unit>> LIZ = new ArrayList();
    public static Function1<? super Boolean, Unit> LIZIZ;
    public static Function1<? super String, Unit> LIZJ;

    public static boolean LIZ(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        C0JJ3 hostClientUserInfo = ((UserInfoManager) appContext.getService(UserInfoManager.class)).getHostClientUserInfo();
        SharedPreferencesC490270J4k sharedPreferencesC490270J4kLIZJ = SharedPreferencesC490270J4k.LIZJ(appContext.getApplicationContext(), "sp_cloud_network_latency");
        if (sharedPreferencesC490270J4kLIZJ == null) {
            BdpLogger.d("CloudGameUIServiceImpl", "sp is null");
            return true;
        }
        String str = hostClientUserInfo.LJI;
        String appId = appContext.getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(appId);
        sb.append("_switch_state");
        return sharedPreferencesC490270J4kLIZJ.getBoolean(StringBuilderCache.release(sb), true);
    }
}
