package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;

/* renamed from: X.037m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8339037m {
    public static final boolean LIZ(VideoItemParams videoItemParams) {
        Integer numValueOf;
        String eventType;
        Integer numValueOf2;
        Aweme aweme = null;
        if (videoItemParams != null) {
            numValueOf = Integer.valueOf(videoItemParams.LJI());
            eventType = videoItemParams.getEventType();
            numValueOf2 = Integer.valueOf(videoItemParams.getPageType());
            aweme = videoItemParams.getAweme();
        } else {
            numValueOf = null;
            eventType = null;
            numValueOf2 = null;
        }
        return C19452010wl.LIZIZ.LIZLLL().LJII(numValueOf, eventType, aweme, numValueOf2);
    }
}
