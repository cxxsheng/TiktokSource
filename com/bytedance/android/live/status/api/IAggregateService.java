package com.bytedance.android.live.status.api;

import com.bytedance.android.live.base.IService;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public interface IAggregateService extends IService {
    String getPlayerStatsLog(String str);

    JSONObject getPlayerStatsLog();
}
