package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeDimension;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeScene;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeSceneLevel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.EnumMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rt3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1609900rt3 {
    public static final Map<DegradeScene, DegradeSceneLevel> LIZIZ = new EnumMap(DegradeScene.class);
    public final Map<DegradeScene, DegradeSceneLevel> LIZ = new EnumMap(DegradeScene.class);

    public final boolean LIZ() {
        DegradeSceneLevel degradeSceneLevelLIZIZ = LIZIZ(DegradeScene.PERFORMANCE_FRAME);
        if (degradeSceneLevelLIZIZ != DegradeSceneLevel.Default.NONE && degradeSceneLevelLIZIZ != DegradeSceneLevel.PerformanceFrame.ANCHOR_OVERHEAT) {
            return true;
        }
        return false;
    }

    public final DegradeSceneLevel LIZIZ(DegradeScene degradeScene) {
        Intrinsics.checkNotNullParameter(degradeScene, "degradeScene");
        DegradeSceneLevel degradeSceneLevel = (DegradeSceneLevel) ((EnumMap) this.LIZ).get(degradeScene);
        if (degradeSceneLevel == null) {
            DegradeSceneLevel degradeSceneLevel2 = (DegradeSceneLevel) ((EnumMap) LIZIZ).get(degradeScene);
            if (degradeSceneLevel2 == null) {
                return DegradeSceneLevel.Default.NONE;
            }
            return degradeSceneLevel2;
        }
        return degradeSceneLevel;
    }

    public final void LIZJ(C1609910rt4 request) {
        Map<DegradeScene, DegradeSceneLevel> map;
        Intrinsics.checkNotNullParameter(request, "request");
        if (request.LIZJ == DegradeDimension.GLOBAL) {
            map = LIZIZ;
        } else {
            map = this.LIZ;
        }
        DegradeSceneLevel oldLevel = map.get(request.LIZ);
        if (oldLevel == null) {
            oldLevel = DegradeSceneLevel.Default.NONE;
        }
        DegradeSceneLevel degradeSceneLevel = request.LIZIZ;
        if (degradeSceneLevel == DegradeSceneLevel.Default.NONE) {
            map.remove(request.LIZ);
        } else {
            map.put(request.LIZ, degradeSceneLevel);
        }
        Intrinsics.checkNotNullParameter(oldLevel, "oldLevel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("degrade status update. type: ");
        sb.append(request.LIZ.name());
        sb.append(", old level: ");
        sb.append(oldLevel.logName());
        sb.append(", new level: ");
        sb.append(request.LIZIZ.logName());
        sb.append(", dimension: ");
        sb.append(request.LIZJ.name());
        ALogger.i("InteractivityDegradeLogger", StringBuilderCache.release(sb));
    }
}
