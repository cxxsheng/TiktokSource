package X;

import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livehostapi.business.depend.rerank.ILiveReRankCommonDelegate;
import com.bytedance.android.livehostapi.business.depend.rerank.WebcastReRankConstants;
import com.bytedance.android.livesdk.live.rerank.LiveInnerReRankUtils;
import com.bytedance.android.livesdkapi.depend.model.live.LinkMicBattleSetting;
import com.bytedance.android.livesdkapi.depend.model.live.LinkerDetail;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomLifeGrouponInfo;
import com.bytedance.android.livesdkapi.depend.model.live.RoomLinkInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0Ar1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C279720Ar1 implements ILiveReRankCommonDelegate {
    @Override // com.bytedance.android.livehostapi.business.depend.rerank.ILiveReRankCommonDelegate
    public final int getHideFeedCount() {
        return LiveInnerReRankUtils.LIZJ();
    }

    @Override // com.bytedance.android.livehostapi.business.depend.rerank.ILiveReRankCommonDelegate
    public final int getCustomFeedCount() {
        if (!LiveInnerReRankUtils.LIZIZ()) {
            return -1;
        }
        return LiveInnerReRankUtils.LIZ.LIZ();
    }

    @Override // com.bytedance.android.livehostapi.business.depend.rerank.ILiveReRankCommonDelegate
    public final int getLiveRoomType(FeedItem feedItem) {
        Long permissionStatus;
        C0C2R c0c2r;
        LinkerDetail linkerDetail;
        List<Long> list;
        RoomLinkInfo linkMicInfo;
        LinkMicBattleSetting linkMicBattleSetting;
        C279410AqW c279410AqW = LiveInnerReRankUtils.LIZ;
        if (!LiveInnerReRankUtils.LIZIZ()) {
            return WebcastReRankConstants.INSTANCE.getROOM_TYPE_DEFAULT();
        }
        if (feedItem == null) {
            return WebcastReRankConstants.INSTANCE.getROOM_TYPE_DEFAULT();
        }
        Room room = feedItem.getRoom();
        if (room != null) {
            if ((room.linkMap.containsKey(ProfileManager.VERSION) && (linkMicInfo = room.getLinkMicInfo()) != null && (linkMicBattleSetting = linkMicInfo.battleSetting) != null && linkMicBattleSetting.finished == 0) || (room.linkMap.containsKey("7") && (linkerDetail = room.linkerDetail) != null && (list = linkerDetail.playModes) != null && list.contains(3L))) {
                return WebcastReRankConstants.INSTANCE.getROOM_TYPE_IS_PK();
            }
            if (!room.linkMap.containsKey("7") && !room.linkMap.containsKey("4") && !room.linkMap.containsKey("5") && !room.linkMap.containsKey("8") && !room.linkMap.containsKey(GeckoXAdapter.DEFAULT_BUCKET_ID) && !room.linkMap.containsKey("16")) {
                if (room.isGameCPRoom()) {
                    return WebcastReRankConstants.INSTANCE.getROOM_TYPE_IS_GAME_PROM();
                }
                List<C0C2R> roomStamps = room.getRoomStamps();
                if (roomStamps != null && (c0c2r = (C0C2R) CollectionsKt___CollectionsKt.getOrNull(roomStamps, 0)) != null && c0c2r.LJ() == 4 && (room.getStatus() == 0 || room.getStatus() == 1)) {
                    return WebcastReRankConstants.INSTANCE.getROOM_TYPE_IS_MINI_PROG();
                }
                RoomLifeGrouponInfo roomLifeGrouponInfo = room.lifeGrouponInfo;
                if (roomLifeGrouponInfo != null && (permissionStatus = roomLifeGrouponInfo.getPermissionStatus()) != null && permissionStatus.longValue() == 1) {
                    return WebcastReRankConstants.INSTANCE.getROOM_TYPE_IS_CARD_ROOM();
                }
            } else {
                return WebcastReRankConstants.INSTANCE.getROOM_TYPE_IS_MIC();
            }
        }
        return WebcastReRankConstants.INSTANCE.getROOM_TYPE_DEFAULT();
    }
}
