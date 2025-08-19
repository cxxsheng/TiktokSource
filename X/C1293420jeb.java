package X;

import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.LiveFeedRefreshBackfillDataConfig;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.live.RoomFeedCellStruct;
import com.ss.android.ugc.aweme.live.api.LivePartialRefreshApi;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jeb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1293420jeb {
    public static final LivePartialRefreshApi LIZ = (LivePartialRefreshApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(LivePartialRefreshApi.class);
    public static final LiveFeedRefreshBackfillDataConfig LIZIZ;

    static {
        boolean z = C903890ZRg.LIZ;
        LIZIZ = (LiveFeedRefreshBackfillDataConfig) C903890ZRg.LIZ(new LiveFeedRefreshBackfillDataConfig(), "live_feed_refresh_backfill_data_config");
    }

    public static void LIZLLL(FeedItemList feedItemList) {
        String imprId;
        Intrinsics.checkNotNullParameter(feedItemList, "feedItemList");
        String requestId = feedItemList.getRequestId();
        if (requestId != null && requestId.length() > 0) {
            imprId = feedItemList.getRequestId();
        } else {
            LogPbBean logPb = feedItemList.getLogPb();
            if (logPb == null || (imprId = logPb.getImprId()) == null) {
                imprId = "";
            }
        }
        feedItemList.setRequestId(imprId);
        List<Aweme> items = feedItemList.getItems();
        if (items != null) {
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                ((Aweme) it.next()).setRequestId(imprId);
            }
        }
    }

    public static void LIZ(Aweme aweme, Aweme aweme2, String str) {
        Integer numValueOf;
        Map<String, Boolean> mapLIZ;
        ILiveService liveService;
        C0ZTJ strategyOuterService;
        RoomFeedCellStruct roomFeedCellStruct;
        IRoom iRoom;
        Room room;
        IRoom iRoom2;
        IRoom iRoom3;
        String itemExplicitInfo;
        Map<String, Boolean> mapLIZ2;
        if (aweme != null && aweme2 != null) {
            LiveFeedRefreshBackfillDataConfig liveFeedRefreshBackfillDataConfig = LIZIZ;
            String itemExplicitInfo2 = null;
            if (liveFeedRefreshBackfillDataConfig != null && (numValueOf = Integer.valueOf(liveFeedRefreshBackfillDataConfig.LIZIZ())) != null) {
                if (numValueOf.intValue() == 1) {
                    if (liveFeedRefreshBackfillDataConfig == null || (mapLIZ2 = liveFeedRefreshBackfillDataConfig.LIZ()) == null || !Intrinsics.areEqual(mapLIZ2.get(str), Boolean.TRUE)) {
                        return;
                    }
                } else if (numValueOf.intValue() != 2 || liveFeedRefreshBackfillDataConfig == null || (mapLIZ = liveFeedRefreshBackfillDataConfig.LIZ()) == null || !Intrinsics.areEqual(mapLIZ.get(str), Boolean.TRUE) || (liveService = TTLiveService.getLiveService()) == null || (strategyOuterService = liveService.getStrategyOuterService()) == null || !((Boolean) strategyOuterService.LJFF("live_feed_refresh_backfill_data_factor", Boolean.FALSE, true, true)).booleanValue()) {
                    return;
                }
                aweme.setFeedFetchCount(aweme2.getFeedFetchCount());
                aweme.setPosition(aweme2.getPosition());
                aweme.awemePosition = aweme2.awemePosition;
                aweme.originAwemePosition = aweme2.originAwemePosition;
                RoomFeedCellStruct roomFeedCellStruct2 = aweme.getRoomFeedCellStruct();
                if ((roomFeedCellStruct2 == null || (iRoom3 = roomFeedCellStruct2.rawRoom) == null || (itemExplicitInfo = iRoom3.getItemExplicitInfo()) == null || !StringExtKt.isNotNullOrEmpty(itemExplicitInfo)) && (roomFeedCellStruct = aweme.getRoomFeedCellStruct()) != null && (iRoom = roomFeedCellStruct.rawRoom) != null && (room = AwemeUtilsKt.toRoom(iRoom)) != null) {
                    RoomFeedCellStruct roomFeedCellStruct3 = aweme2.getRoomFeedCellStruct();
                    if (roomFeedCellStruct3 != null && (iRoom2 = roomFeedCellStruct3.rawRoom) != null) {
                        itemExplicitInfo2 = iRoom2.getItemExplicitInfo();
                    }
                    room.itemExplicitInfo = itemExplicitInfo2;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static io.reactivex.Observable LIZIZ(java.lang.Integer r84, java.lang.String r85, java.lang.Integer r86, java.lang.String r87, java.lang.String r88) {
        /*
            Method dump skipped, instructions count: 681
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1293420jeb.LIZIZ(java.lang.Integer, java.lang.String, java.lang.Integer, java.lang.String, java.lang.String):io.reactivex.Observable");
    }
}
