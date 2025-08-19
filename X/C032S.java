package X;

import com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.032S, reason: invalid class name */
/* loaded from: classes12.dex */
public abstract class C032S implements IExtendTrackExtension {
    public void LIZJ(String eventName, C03B7 params, C03AH contextGetter) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
    }

    public abstract void LIZLLL(String str, C03B7 c03b7, Aweme aweme, String str2, IFeedViewHolder iFeedViewHolder);

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final void LIZ(String eventName, C03B7 params, C03AH contextGetter) {
        Aweme aweme;
        String eventType;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        LIZJ(eventName, params, contextGetter);
        C928210a9Y c928210a9Y = (C928210a9Y) contextGetter.get(C928210a9Y.class);
        if (c928210a9Y == null || (aweme = c928210a9Y.LIZ.getAweme()) == null) {
            return;
        }
        VideoItemParams videoItemParams = c928210a9Y.LIZ.getVideoItemParams();
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        LIZLLL(eventName, params, aweme, eventType, c928210a9Y.LIZ);
    }
}
