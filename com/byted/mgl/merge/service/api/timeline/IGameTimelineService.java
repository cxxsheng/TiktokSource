package com.byted.mgl.merge.service.api.timeline;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import kotlin.Pair;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface IGameTimelineService extends IBdpService {
    long getGameRunningTime(LifecycleOwner lifecycleOwner);

    boolean isColdBoot(LifecycleOwner lifecycleOwner);

    Pair<Boolean, Boolean> isFpAndTTIReady(String str);

    void sendPerformanceToIDE(LifecycleOwner lifecycleOwner, JSONObject jSONObject);
}
