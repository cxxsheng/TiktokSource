package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.ss.ugc.aweme.RecallReasonStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tvq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1688510tvq {
    public static final PullType LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        return (PullType) aweme.getOtherParam("ML_VIDEO_REFRESH_RECALL_CARD");
    }

    public static final long LIZ(Aweme aweme) {
        RecallReasonStruct recallReasonStruct;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        Long l = (Long) aweme.getOtherParam("ML_VIDEO_PROGRESS");
        if (l != null) {
            return l.longValue();
        }
        ChanFeedVideoStruct chanFeedVideoStruct = aweme.chanFeedVideo;
        if (chanFeedVideoStruct != null && (recallReasonStruct = chanFeedVideoStruct.recallReason) != null) {
            return recallReasonStruct.playProgress;
        }
        return 0L;
    }

    public static final void LIZJ(Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        aweme.putOtherParams("ML_VIDEO_DISLIKE", Boolean.valueOf(z));
    }

    public static final void LIZLLL(long j, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        aweme.putOtherParams("ML_VIDEO_PROGRESS", Long.valueOf(j));
    }
}
