package X;

import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.feed.LiveDrawerFeedCategoryFragment;
import com.bytedance.android.livesdk.feed.dislike.DislikeApi;
import com.bytedance.android.livesdk.feed.tab.repository.newtab.NewTabRepository;
import com.bytedance.android.livesdkapi.feed.LiveRoomListDataSource;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BEf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C288980BEf {
    public final LiveDrawerFeedCategoryFragment LIZ;
    public final C0BEM LIZIZ;
    public final InterfaceC2284511ENi LIZJ;
    public final NewTabRepository LIZLLL;
    public final LiveRoomListDataSource LJ;
    public final C0B2W LJFF;

    public C288980BEf(LiveDrawerFeedCategoryFragment feedLiveFragment, C0BEM feedLiveParams) {
        Intrinsics.checkNotNullParameter(feedLiveFragment, "feedLiveFragment");
        Intrinsics.checkNotNullParameter(feedLiveParams, "feedLiveParams");
        this.LIZ = feedLiveFragment;
        this.LIZIZ = feedLiveParams;
        this.LJFF = new C0B2W((DislikeApi) LiveClient.get().getService(DislikeApi.class));
        C773800UGx.LIZ.getClass();
        this.LIZJ = C773800UGx.LIZ();
        boolean z = C289490BGe.LIZLLL;
        this.LIZLLL = C0B4J.LIZ();
        this.LJ = LiveRoomListDataSource.LIZIZ;
        this.LIZ = feedLiveFragment;
    }
}
