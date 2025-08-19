package X;

import com.bytedance.android.live.broadcastgame.opengame.cloudgame.model.LiveCloudGameSceneType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oNN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1474940oNN {
    public static LiveCloudGameSceneType LIZ(C1474920oNL c1474920oNL, boolean z) {
        Intrinsics.checkNotNullParameter(c1474920oNL, "<this>");
        for (LiveCloudGameSceneType liveCloudGameSceneType : LiveCloudGameSceneType.values()) {
            if (liveCloudGameSceneType.isUnLimited() == z) {
                return liveCloudGameSceneType;
            }
        }
        return LiveCloudGameSceneType.TIME_UNLIMITED;
    }
}
