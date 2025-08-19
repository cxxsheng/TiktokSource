package X;

import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;

/* renamed from: X.16BC, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16BC implements InterfaceC1914730zoi {
    public final VideoItemParams LIZ;

    @Override // X.InterfaceC1914730zoi
    public final boolean LIZ() {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        VideoItemParams videoItemParams = this.LIZ;
        if (videoItemParams == null || (interfaceC1659530tB6 = videoItemParams.mFeedContext) == null || (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) == null) {
            return false;
        }
        return feedPlayerContext.LJIJJLI(videoItemParams.getAweme());
    }

    @Override // X.InterfaceC1914730zoi
    public final void LIZIZ() {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        VideoItemParams videoItemParams = this.LIZ;
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && interfaceC1659530tB6.feedPlayerContext().LJIJJLI(videoItemParams.getAweme())) {
            interfaceC1659530tB6.feedPlayerContext().LJJIJIL(videoItemParams.getAweme(), true);
        }
    }

    @Override // X.InterfaceC1914730zoi
    public final void LIZJ() {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        VideoItemParams videoItemParams = this.LIZ;
        if (videoItemParams == null || (interfaceC1659530tB6 = videoItemParams.mFeedContext) == null) {
            return;
        }
        FeedPlayerContext feedPlayerContext = interfaceC1659530tB6.feedPlayerContext();
        if (feedPlayerContext.LJIJI(videoItemParams.getAweme())) {
            feedPlayerContext.LJJIL(videoItemParams.getAweme());
        } else {
            if (!feedPlayerContext.LJIL(videoItemParams.getAweme())) {
                return;
            }
            feedPlayerContext.LJJIJL(videoItemParams.getAweme(), true, null);
        }
    }

    @Override // X.InterfaceC1914730zoi
    public final void LIZLLL() {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        VideoItemParams videoItemParams = this.LIZ;
        if (videoItemParams == null || (interfaceC1659530tB6 = videoItemParams.mFeedContext) == null) {
            return;
        }
        FeedPlayerContext feedPlayerContext = interfaceC1659530tB6.feedPlayerContext();
        if (feedPlayerContext.LJIJI(videoItemParams.getAweme())) {
            feedPlayerContext.LJJIL(videoItemParams.getAweme());
        } else if (feedPlayerContext.LJIL(videoItemParams.getAweme())) {
            feedPlayerContext.LJJIJL(videoItemParams.getAweme(), true, null);
        } else {
            if (feedPlayerContext.LJIJJLI(videoItemParams.getAweme())) {
                return;
            }
            feedPlayerContext.LJJIL(videoItemParams.getAweme());
        }
    }

    public C16BC(VideoItemParams videoItemParams) {
        this.LIZ = videoItemParams;
    }
}
