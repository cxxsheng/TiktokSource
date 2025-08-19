package X;

import com.ss.android.ugc.aweme.feed.avatar_entrance.FeedAvatarEntranceIdentify;
import com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceFactory;
import com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceService;
import com.ss.android.ugc.aweme.feed.avatar_entrance.impl.FeedAvatarEntranceImpl;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BMP, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BMP implements IFeedAvatarEntranceService {
    public static final C1BMP LIZIZ = new C1BMP();
    public final /* synthetic */ IFeedAvatarEntranceService LIZ = FeedAvatarEntranceImpl.LJII();

    @Override // com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceService
    public final void LIZ(FeedAvatarEntranceIdentify identify, C1BMV listener) {
        Intrinsics.checkNotNullParameter(identify, "identify");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LIZ(identify, listener);
    }

    @Override // com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceService
    public final boolean LIZIZ(FeedAvatarEntranceIdentify feedAvatarEntranceIdentify) {
        return this.LIZ.LIZIZ(feedAvatarEntranceIdentify);
    }

    @Override // com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceService
    public final IFeedAvatarEntranceFactory LIZJ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return this.LIZ.LIZJ(eventType);
    }

    @Override // com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceService
    public final FeedAvatarEntranceIdentify LIZLLL(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return this.LIZ.LIZLLL(videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceService
    public final void LJ(FeedAvatarEntranceIdentify identify, boolean z) {
        Intrinsics.checkNotNullParameter(identify, "identify");
        this.LIZ.LJ(identify, z);
    }

    @Override // com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceService
    public final IFeedAvatarEntranceFactory LJFF(FeedAvatarEntranceIdentify identify) {
        Intrinsics.checkNotNullParameter(identify, "identify");
        return this.LIZ.LJFF(identify);
    }

    @Override // com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceService
    public final void LJI(FeedAvatarEntranceIdentify identify, C1BMV listener) {
        Intrinsics.checkNotNullParameter(identify, "identify");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LJI(identify, listener);
    }
}
