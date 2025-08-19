package com.byted.mgl.merge.service.api.aweme;

import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapphost.AppBrandLogger;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class BdpOpenSchemaTimelineManageService implements IBdpService {
    public static final Companion Companion = new Companion();
    public final Map<String, JSONObject> timelineDataMap = new LinkedHashMap();

    public static final class Companion {
    }

    public final JSONObject getTimelineData(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getTimelineData uuid:");
        sb.append(uuid);
        AppBrandLogger.i("BdpOpenSchemaTimelineManageService", StringBuilderCache.release(sb));
        return this.timelineDataMap.remove(uuid);
    }

    private final void doAddTimelineData(String str, String str2, long j) throws JSONException {
        if (this.timelineDataMap.containsKey(str)) {
            JSONObject jSONObject = this.timelineDataMap.get(str);
            Intrinsics.checkNotNull(jSONObject);
            JSONObject jSONObject2 = jSONObject;
            jSONObject2.put(str2, j);
            this.timelineDataMap.put(str, jSONObject2);
            return;
        }
        Map<String, JSONObject> map = this.timelineDataMap;
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(str2, j);
        map.put(str, jSONObject3);
    }

    public final void addTimelineData(String str, String uuid, String key, long j) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(key, "key");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addTimelineData uuid:");
        sb.append(uuid);
        sb.append(" key:");
        sb.append(key);
        sb.append(" timeStamp:");
        sb.append(j);
        AppBrandLogger.i("BdpOpenSchemaTimelineManageService", StringBuilderCache.release(sb));
        doAddTimelineData(uuid, key, j);
    }
}
