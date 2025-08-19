package com.bytedance.android.ec.yata.common.perf;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes53.dex */
public class YataRefreshPerfMonitor extends AbsPerfMonitor {
    @Override // com.bytedance.android.ec.yata.common.perf.AbsPerfMonitor
    public Map<String, Object> getOtherEventData() {
        return MapsKt__MapsKt.emptyMap();
    }

    public final void initSdkEnd() {
        AbsPerfMonitor.recodeEnd$default(this, YataPerfNode.LIZJ, 0L, 2, null);
    }

    public final void initSdkStart() {
        AbsPerfMonitor.recodeStart$default(this, YataPerfNode.LIZJ, 0L, 2, null);
    }

    @Override // com.bytedance.android.ec.yata.common.perf.AbsPerfMonitor
    public String getLogTag() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("YataPerfMonitor_Refresh_");
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    public YataRefreshPerfMonitor(long j, String str) {
        super(j, PerfTriggerSource.REFRESH);
        setScene(str);
    }
}
