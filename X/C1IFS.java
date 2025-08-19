package X;

import com.bytedance.android.gamecp.common.model.GetGameIntroduceCardResponse;
import com.bytedance.android.gamecp.common.model.banner.FeedBannerContainer__ProtoDecoder;
import com.bytedance.android.gamecp.common.model.banner.FeedBanner__ProtoDecoder;
import com.bytedance.android.gamecp.common.model.banner.RankRoundBanner__ProtoDecoder;
import com.bytedance.android.gamecp.common.model.feed.FeedExtra_LogPb__ProtoDecoder;
import com.bytedance.android.gamecp.common.model.feed.FeedExtra__ProtoDecoder;
import com.bytedance.android.gamecp.common.model.feed.FeedItem;
import com.bytedance.android.gamecp.common.model.feed.FeedItem__ProtoDecoder;
import com.bytedance.android.gamecp.common.model.live.RankUser__ProtoDecoder;
import com.bytedance.android.gamecp.common.model.live.Ranking__ProtoDecoder;
import com.bytedance.android.gamecp.common.model.live.RoomStats;
import com.bytedance.android.gamecp.common.model.live.RoomStats_UserComposition__ProtoDecoder;
import com.bytedance.android.gamecp.common.model.live.RoomStats__ProtoDecoder;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.1IFS, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IFS extends AbstractC21246917ya {
    public static final C09U7 LJ;
    public static final C1IFS LJFF = new C1IFS();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{C2384271IFa.class, C1IFY.class, FeedItem.class, C1IFU.class, C1IFR.class, RoomStats.class, C2384291IFc.class, C1IFL.class, C1IFJ.class, C1IFW.class, C2501309kO.class, C2529209ot.class, GetGameIntroduceCardResponse.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.api.feed.FeedExtra", "webcast.api.feed.FeedExtra.LogPb", "webcast.api.feed.FeedItem", "webcast.api.feed.RankRoundBanner.Item", "webcast.api.feed.RankRoundBanner.Item.Rank", "webcast.data.RoomStats", "webcast.data.RoomStats.UserCountComposition", "webcast.api.feed.Banner", "webcast.api.feed.Banner.Item", "webcast.api.feed.RankRoundBanner", "webcast.gamecp.api.AnchorActionUploadResponse.Data", "webcast.gamecp.api.GetPromotedGamesResponse.Data", "webcast.gamecp.api.GetGameIntroduceCardResponse.Data"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.09U7] */
    static {
        final int i = 0;
        LJ = new AbstractC21247017yb(i) { // from class: X.09U7
            @Override // X.AbstractC21247017yb
            public final AbstractC21246917ya LIZ() {
                return C1IFS.LJFF;
            }
        };
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        FeedExtra__ProtoDecoder.Companion.getClass();
        FeedExtra_LogPb__ProtoDecoder.Companion.getClass();
        FeedItem__ProtoDecoder.Companion.getClass();
        Ranking__ProtoDecoder.Companion.getClass();
        RankUser__ProtoDecoder.Companion.getClass();
        RoomStats__ProtoDecoder.Companion.getClass();
        RoomStats_UserComposition__ProtoDecoder.Companion.getClass();
        FeedBannerContainer__ProtoDecoder.Companion.getClass();
        FeedBanner__ProtoDecoder.Companion.getClass();
        RankRoundBanner__ProtoDecoder.Companion.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(C2384271IFa.class, FeedExtra__ProtoDecoder.META), TuplesKt.to(C1IFY.class, FeedExtra_LogPb__ProtoDecoder.META), TuplesKt.to(FeedItem.class, FeedItem__ProtoDecoder.META), TuplesKt.to(C1IFU.class, Ranking__ProtoDecoder.META), TuplesKt.to(C1IFR.class, RankUser__ProtoDecoder.META), TuplesKt.to(RoomStats.class, RoomStats__ProtoDecoder.META), TuplesKt.to(C2384291IFc.class, RoomStats_UserComposition__ProtoDecoder.META), TuplesKt.to(C1IFL.class, FeedBannerContainer__ProtoDecoder.META), TuplesKt.to(C1IFJ.class, FeedBanner__ProtoDecoder.META), TuplesKt.to(C1IFW.class, RankRoundBanner__ProtoDecoder.META), TuplesKt.to(C2501309kO.class, C2501309kO.b), TuplesKt.to(C2529209ot.class, C2529209ot.e), TuplesKt.to(GetGameIntroduceCardResponse.class, GetGameIntroduceCardResponse.g));
    }
}
