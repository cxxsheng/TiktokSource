package X;

import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext;

/* renamed from: X.0l4U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1347910l4U {
    public static final boolean LIZ(VideoItemParams videoItemParams) {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedViewPagerContext feedViewPagerContext;
        if (videoItemParams == null || (interfaceC1659530tB6 = videoItemParams.mFeedContext) == null || (feedViewPagerContext = interfaceC1659530tB6.feedViewPagerContext()) == null || feedViewPagerContext.LJIIIIZZ() != videoItemParams.LJIJ()) {
            return false;
        }
        return true;
    }
}
