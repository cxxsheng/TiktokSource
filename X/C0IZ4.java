package X;

import androidx.lifecycle.LifecycleOwner;
import com.byted.mgl.merge.service.api.timeline.IGameTimelineService;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0IZ4, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IZ4 implements IGameTimelineService {
    @Override // com.byted.mgl.merge.service.api.timeline.IGameTimelineService
    public final long getGameRunningTime(LifecycleOwner lifecycleOwner) {
        if (lifecycleOwner instanceof BdpAppContext) {
            return System.currentTimeMillis() - ((GameTimeline) ((BdpAppContext) lifecycleOwner).getService(GameTimeline.class)).appStartTime;
        }
        return -1L;
    }

    @Override // com.byted.mgl.merge.service.api.timeline.IGameTimelineService
    public final boolean isColdBoot(LifecycleOwner lifecycleOwner) {
        if (lifecycleOwner instanceof BdpAppContext) {
            return ((GameTimeline) ((BdpAppContext) lifecycleOwner).getService(GameTimeline.class)).isColdBoot;
        }
        return false;
    }

    @Override // com.byted.mgl.merge.service.api.timeline.IGameTimelineService
    public final Pair<Boolean, Boolean> isFpAndTTIReady(String appId) {
        boolean z;
        Intrinsics.checkNotNullParameter(appId, "appId");
        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(appId);
        if (appContextByAppId != null) {
            GameTimeline gameTimeline = (GameTimeline) appContextByAppId.getService(GameTimeline.class);
            boolean z2 = true;
            if (gameTimeline.appFpTime > 0) {
                z = true;
            } else {
                z = false;
            }
            if (gameTimeline.appTtiTime <= 0) {
                z2 = false;
            }
            Pair<Boolean, Boolean> pair = TuplesKt.to(Boolean.valueOf(z), Boolean.valueOf(z2));
            if (pair != null) {
                return pair;
            }
        }
        Boolean bool = Boolean.FALSE;
        return TuplesKt.to(bool, bool);
    }

    @Override // com.byted.mgl.merge.service.api.timeline.IGameTimelineService
    public final void sendPerformanceToIDE(LifecycleOwner lifecycleOwner, JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (lifecycleOwner instanceof BdpAppContext) {
            ((GameTimeline) ((BdpAppContext) lifecycleOwner).getService(GameTimeline.class)).sendGamePerformanceToIDE(data);
        }
    }
}
