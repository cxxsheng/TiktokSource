package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.follow.monitor.MonitorCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13xf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class RunnableC20222013xf implements Runnable {
    public static final RunnableC20222013xf a = new RunnableC20222013xf();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        if (!MonitorCache.LIZLLL) {
            String string = C435001ft.LIZ("follow_monitor_cache").getString("follow_fetch_data", "");
            Type type = new TypeToken<LinkedHashMap<String, C20219313xE>>() { // from class: X.13xi
            }.getType();
            MonitorCache monitorCache = MonitorCache.LIZ;
            Object objFromJson = GsonProtectorUtils.fromJson(GsonUtil.getGson(), string, type);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            LinkedHashMap<String, C20219313xE> linkedHashMap = (LinkedHashMap) objFromJson;
            monitorCache.getClass();
            Intrinsics.checkNotNullParameter(linkedHashMap, "<set-?>");
            MonitorCache.LIZJ = linkedHashMap;
            MonitorCache.LIZLLL = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadDataToCache curUserId=");
            sb.append(AccountProxyService.userService().getCurUserId());
            sb.append(", cache.size=");
            sb.append(MonitorCache.LIZJ.size());
            sb.append(", cache=");
            sb.append(MonitorCache.LIZJ);
            CrashlyticsWrapper.log("FollowMonitor", StringBuilderCache.release(sb));
        }
    }
}
