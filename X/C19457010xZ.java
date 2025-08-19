package X;

import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10xZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19457010xZ {
    public static boolean LIZ(VideoItemParams videoItemParams) {
        String eventType;
        FeedParam feedParamLJJ;
        String from = null;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        if (!Intrinsics.areEqual(eventType, "follow_recent_update")) {
            if (videoItemParams != null && (feedParamLJJ = videoItemParams.LJJ()) != null) {
                from = feedParamLJJ.getFrom();
            }
            if (!Intrinsics.areEqual(from, "following_recent_update")) {
                return false;
            }
            return true;
        }
        return true;
    }
}
