package X;

import com.minigame.merge.miniapp.ad.manager.VideoInspireManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wyl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1805640wyl {
    public final synchronized VideoInspireManager LIZ() {
        VideoInspireManager videoInspireManager;
        if (VideoInspireManager.LJIIJ == null) {
            VideoInspireManager.LJIIJ = new VideoInspireManager();
        }
        videoInspireManager = VideoInspireManager.LJIIJ;
        Intrinsics.checkNotNull(videoInspireManager);
        return videoInspireManager;
    }
}
