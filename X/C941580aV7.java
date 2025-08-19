package X;

import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodeBasicInfo;
import com.ss.android.ugc.aweme.live.distribute.ReplayDistributePlayerConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aV7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C941580aV7 {
    public static final long LIZIZ(ReplayDistributePlayerConfig replayDistributePlayerConfig) {
        Intrinsics.checkNotNullParameter(replayDistributePlayerConfig, "<this>");
        return replayDistributePlayerConfig.getEpisode().id;
    }

    public static final Context LIZ(ReplayDistributePlayerConfig replayDistributePlayerConfig) {
        Intrinsics.checkNotNullParameter(replayDistributePlayerConfig, "<this>");
        Context context = replayDistributePlayerConfig.getContainer().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    public static final boolean LIZJ(ReplayDistributePlayerConfig replayDistributePlayerConfig) {
        Intrinsics.checkNotNullParameter(replayDistributePlayerConfig, "<this>");
        EpisodeBasicInfo episodeBasicInfo = replayDistributePlayerConfig.getEpisode().episodeBasicInfo;
        boolean z = false;
        if (episodeBasicInfo != null && episodeBasicInfo.isUgc()) {
            z = true;
        }
        return !z;
    }
}
