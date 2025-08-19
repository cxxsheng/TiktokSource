package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.playlet.commonfeed.RTSFeedPlayletAutoPlayContextImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uGA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1701110uGA {
    public InterfaceC1659530tB6 LIZ;
    public InterfaceC1701200uGJ LIZIZ;

    public final int LIZ() {
        return LJ().feedDataContext().getCurrentPosition();
    }

    public final Aweme LIZIZ() {
        return LJ().feedDataContext().getCurrentItem();
    }

    public final InterfaceC1659530tB6 LJ() {
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.LIZ;
        if (interfaceC1659530tB6 != null) {
            return interfaceC1659530tB6;
        }
        Intrinsics.throwUninitializedPropertyAccessException("feedContext");
        return null;
    }

    public final InterfaceC1701200uGJ LJFF() {
        InterfaceC1701200uGJ interfaceC1701200uGJ = this.LIZIZ;
        if (interfaceC1701200uGJ != null) {
            return interfaceC1701200uGJ;
        }
        Intrinsics.throwUninitializedPropertyAccessException("impl");
        return null;
    }

    public final String LIZLLL() {
        String eventType;
        FeedParam paramP = LJ().getParamP();
        if (paramP == null || (eventType = paramP.getEventType()) == null) {
            return "";
        }
        return eventType;
    }

    public final Integer LIZJ() {
        Aweme awemeLIZIZ = LIZIZ();
        if (awemeLIZIZ != null && awemeLIZIZ.getVideo() != null) {
            Video video = awemeLIZIZ.getVideo();
            Intrinsics.checkNotNull(video);
            Integer numValueOf = Integer.valueOf(video.getDuration());
            if (numValueOf != null) {
                return numValueOf;
            }
        }
        return Integer.valueOf((int) LJ().feedPlayerContext().LJIIJ().getDuration());
    }

    public final void LJI(Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        LJFF().LIZJ(aweme, enterFrom);
    }

    public C1701110uGA(InterfaceC1659530tB6 feedContext, RTSFeedPlayletAutoPlayContextImpl impl) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.LIZ = feedContext;
        this.LIZIZ = impl;
    }
}
