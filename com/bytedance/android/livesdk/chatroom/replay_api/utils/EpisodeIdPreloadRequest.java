package com.bytedance.android.livesdk.chatroom.replay_api.utils;

import X.C1758610vku;
import X.C2307041FBz;
import com.bytedance.android.livesdk.chatroom.replay_api.model.ReplayVideoPositionInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class EpisodeIdPreloadRequest extends C2307041FBz {
    public final long LIZIZ;
    public final ReplayVideoPositionInfo LIZJ;
    public final String LIZLLL;

    /* JADX WARN: Illegal instructions before constructor call */
    public EpisodeIdPreloadRequest(long j, ReplayVideoPositionInfo replayVideoPositionInfo, String enterSource) {
        C1758610vku config = C1758610vku.LIZIZ;
        Intrinsics.checkNotNullParameter(enterSource, "enterSource");
        Intrinsics.checkNotNullParameter(config, "config");
        super(config);
        this.LIZIZ = j;
        this.LIZJ = replayVideoPositionInfo;
        this.LIZLLL = enterSource;
    }
}
