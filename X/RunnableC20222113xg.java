package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.follow.monitor.MonitorCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.13xg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class RunnableC20222113xg implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a = false;

    @Override // java.lang.Runnable
    public final void run() {
        MonitorCache.RemoveOldestMap removeOldestMap = new MonitorCache.RemoveOldestMap(MonitorCache.LIZIZ);
        MonitorCache.LIZ.getClass();
        for (Map.Entry<String, C20219313xE> entry : MonitorCache.LIZJ.entrySet()) {
            if (entry.getValue().LIZJ) {
                removeOldestMap.put(entry.getKey(), entry.getValue());
            }
        }
        MonitorCache.LIZ.getClass();
        MonitorCache.LIZJ = removeOldestMap;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveDataToDisk needClean=");
        sb.append(this.a);
        sb.append(", curUserId=");
        sb.append(AccountProxyService.userService().getCurUserId());
        sb.append(", cache.size=");
        sb.append(MonitorCache.LIZJ.size());
        sb.append(", cache=");
        sb.append(MonitorCache.LIZJ);
        CrashlyticsWrapper.log("FollowMonitor", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("saveDataToDisk max save count=");
        sb2.append(MonitorCache.LIZIZ);
        CrashlyticsWrapper.log("FollowMonitor", StringBuilderCache.release(sb2));
        C435001ft.LIZ("follow_monitor_cache").storeString("follow_fetch_data", GsonProtectorUtils.toJson(GsonUtil.getGson(), MonitorCache.LIZJ, new TypeToken<LinkedHashMap<String, C20219313xE>>() { // from class: X.13xj
        }.getType()));
        if (this.a) {
            MonitorCache.LIZJ = new LinkedHashMap<>();
        }
        MonitorCache.LIZLLL = false;
    }
}
