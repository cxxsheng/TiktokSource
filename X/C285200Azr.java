package X;

import android.text.TextUtils;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.customize.ILiveFeedDrawerTool;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.config.VS_ROOM_DRAWER_CONFIG;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.MatchDrawer;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSConfigDrawer;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;

/* renamed from: X.0Azr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C285200Azr {
    public static final List<String> LIZ = Arrays.asList("live_program_list*", "discover_page*", "live_merge*", "live_merge_activity*");
    public static final List<String> LIZIZ = Arrays.asList("home_team", "sjb_venue", "sjb_stars_subpage", "sjb_commentator_subpage", "sjb_imp_content_subpage", "smp_homepage");

    public static boolean LIZ() {
        ILiveFeedDrawerTool iLiveFeedDrawerTool = (ILiveFeedDrawerTool) ServiceManager.getService(ILiveFeedDrawerTool.class);
        if (iLiveFeedDrawerTool != null) {
            IMiddlewareRoomService iMiddlewareRoomService = (IMiddlewareRoomService) ServiceManager.getService(IMiddlewareRoomService.class);
            if (iMiddlewareRoomService == null) {
                return false;
            }
            C0B36 liveOntologyRecord = iMiddlewareRoomService.getLiveOntologyRecord();
            String enterFromMerge = liveOntologyRecord.getEnterFromMerge();
            String enterMethod = liveOntologyRecord.getEnterMethod();
            if (!new SettingKey<Boolean>() { // from class: X.0Azs
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue() || !iLiveFeedDrawerTool.canShowMoreEntrance(enterFromMerge, enterMethod) || TextUtils.isEmpty(iLiveFeedDrawerTool.getLiveFeedUrlDrawer(enterFromMerge))) {
                return false;
            }
            return true;
        }
        C0B36 liveOntologyRecord2 = ((IMiddlewareLiveService) ServiceManager.getService(IMiddlewareLiveService.class)).getLiveOntologyRecord();
        if (TextUtils.equals("live_program_list", liveOntologyRecord2.getEnterMethod()) || TextUtils.equals("discover_page", liveOntologyRecord2.getEnterFromMerge()) || TextUtils.equals("live_merge", liveOntologyRecord2.getEnterFromMerge()) || TextUtils.equals("live_merge_activity", liveOntologyRecord2.getEnterFromMerge()) || TextUtils.equals("covid19", liveOntologyRecord2.getEnterFromMerge())) {
            return true;
        }
        if ((TextUtils.equals("general_search", liveOntologyRecord2.getEnterFromMerge()) && TextUtils.equals("covid19", liveOntologyRecord2.getEnterMethod())) || LIZIZ.contains(liveOntologyRecord2.getEnterFromMerge())) {
            return true;
        }
        if (TextUtils.equals("homepage_follow", liveOntologyRecord2.getEnterFromMerge()) && TextUtils.equals("live_cell_cover", liveOntologyRecord2.getEnterMethod())) {
            return false;
        }
        MiddlewareRoomContext middlewareRoomContextLm1 = MiddlewareRoomContext.Lm1();
        if (middlewareRoomContextLm1 != null && middlewareRoomContextLm1.Tn1() && VS_ROOM_DRAWER_CONFIG.INSTANCE.getValue().getEnableMoreVideoAnywhere()) {
            liveOntologyRecord2.LIZLLL();
        }
        if (liveOntologyRecord2.LJI() == null) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(IRoom iRoom) {
        int iIntValue;
        VSConfigDrawer vSConfigDrawer;
        MatchDrawer matchDrawer;
        Integer displayMode;
        int iIntValue2;
        VSConfigDrawer vSConfigDrawer2;
        MatchDrawer matchDrawer2;
        Integer displayMode2;
        MiddlewareRoomContext middlewareRoomContextLm1 = MiddlewareRoomContext.Lm1();
        if (middlewareRoomContextLm1 != null && middlewareRoomContextLm1.isAnchor().getValue().booleanValue()) {
            return false;
        }
        if (middlewareRoomContextLm1 != null && middlewareRoomContextLm1.Tn1()) {
            if (middlewareRoomContextLm1.LJJJJZI().getValue().booleanValue()) {
                Integer[] numArr = {3, 1};
                EpisodeExtraInfo episodeExtraInfo = middlewareRoomContextLm1.getRoom().getValue().episodeExtra;
                if (episodeExtraInfo != null && (vSConfigDrawer2 = episodeExtraInfo.vsConfigDrawer) != null && (matchDrawer2 = vSConfigDrawer2.drawer) != null && (displayMode2 = matchDrawer2.getDisplayMode()) != null) {
                    iIntValue2 = displayMode2.intValue();
                } else {
                    iIntValue2 = 0;
                }
                if (!ArraysKt___ArraysKt.contains(numArr, Integer.valueOf(iIntValue2)) || !VS_ROOM_DRAWER_CONFIG.INSTANCE.getValue().getEnablePortraitEntrance()) {
                    return false;
                }
            } else {
                Integer[] numArr2 = {3, 2};
                EpisodeExtraInfo episodeExtraInfo2 = middlewareRoomContextLm1.getRoom().getValue().episodeExtra;
                if (episodeExtraInfo2 != null && (vSConfigDrawer = episodeExtraInfo2.vsConfigDrawer) != null && (matchDrawer = vSConfigDrawer.drawer) != null && (displayMode = matchDrawer.getDisplayMode()) != null) {
                    iIntValue = displayMode.intValue();
                } else {
                    iIntValue = 0;
                }
                if (!ArraysKt___ArraysKt.contains(numArr2, Integer.valueOf(iIntValue)) || !VS_ROOM_DRAWER_CONFIG.INSTANCE.getValue().getEnableLandscapeEntrance()) {
                    return false;
                }
            }
        }
        if (iRoom != null && iRoom.getRoomAuthStatus() != null) {
            if (!LIZ() || iRoom.getRoomAuthStatus().getMoreAnchorValue() == 2) {
                return false;
            }
            return true;
        }
        return LIZ();
    }
}
