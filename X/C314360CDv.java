package X;

import com.bytedance.android.live.liveinteract.plantform.spatial.SpatialAudioStrategyManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CDv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C314360CDv {
    public final synchronized SpatialAudioStrategyManager LIZ() {
        SpatialAudioStrategyManager spatialAudioStrategyManager;
        if (SpatialAudioStrategyManager.LIZJ == null) {
            SpatialAudioStrategyManager.LIZJ = new SpatialAudioStrategyManager();
        }
        spatialAudioStrategyManager = SpatialAudioStrategyManager.LIZJ;
        Intrinsics.checkNotNull(spatialAudioStrategyManager);
        return spatialAudioStrategyManager;
    }
}
