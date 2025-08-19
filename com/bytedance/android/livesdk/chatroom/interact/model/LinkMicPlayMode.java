package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C310760Bzz;
import com.bytedance.android.live.liveinteract.api.IMiddlewareBaseInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.LIVE_MULTI_SCENE_PLAY_MODE_FROM_ENTER_INFO;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Pair;

/* loaded from: classes52.dex */
public class LinkMicPlayMode {
    public static boolean isKtvComponentPlayMode(int i) {
        return i == 8 || i == 9 || i == 10;
    }

    @Deprecated(message = "replace by CPositionContext.getContext().isCPositionOpen.value")
    public static boolean haveCPositionPlayModeVideo(List<Integer> list) {
        return ((IMiddlewareBaseInteractService) ServiceManager.getService(IMiddlewareBaseInteractService.class)).isCPositionOpen();
    }

    public static boolean hasAudioSubtitlePlayMode(List<Long> list) {
        if (list != null && list.contains(32L)) {
            return true;
        }
        return false;
    }

    public static boolean hasCPositionPlayMode(List<Long> list) {
        if (list != null && list.contains(13L)) {
            return true;
        }
        return false;
    }

    public static boolean hasCPositionPlayModeWithInt(List<Integer> list) {
        if (list != null && list.contains(13)) {
            return true;
        }
        return false;
    }

    public static boolean hasSelfDisciplinePlayMode(List<Long> list) {
        if (list != null && list.contains(17L)) {
            return true;
        }
        return false;
    }

    public static boolean hasTeamFightPlayMode(List<Long> list) {
        if (list != null && list.contains(7L)) {
            return true;
        }
        return false;
    }

    public static boolean hasThemedCompetitionPlayMode(List<Long> list) {
        if (list != null && list.contains(22L)) {
            return true;
        }
        return false;
    }

    public static boolean haveDynamicLayoutPlayMode(List<Integer> list) {
        if (list != null && list.contains(4)) {
            return true;
        }
        return false;
    }

    public static boolean haveDynamicLayoutPlayModeLong(List<Long> list) {
        if (list != null && list.contains(4L)) {
            return true;
        }
        return false;
    }

    public static boolean haveKtvChallengePlayMode(List<Integer> list) {
        if (list != null && list.contains(6)) {
            return true;
        }
        return false;
    }

    public static boolean haveStarWishPlayModeByLong(List<Long> list) {
        if (list != null && list.contains(34L)) {
            return true;
        }
        return false;
    }

    public static Pair<Boolean, Long> consumeEnterInfoConfig(int i) {
        C310760Bzz c310760Bzz;
        LIVE_MULTI_SCENE_PLAY_MODE_FROM_ENTER_INFO live_multi_scene_play_mode_from_enter_info = LIVE_MULTI_SCENE_PLAY_MODE_FROM_ENTER_INFO.INSTANCE;
        if (!live_multi_scene_play_mode_from_enter_info.getValue().LIZ) {
            return new Pair<>(Boolean.FALSE, 0L);
        }
        if (live_multi_scene_play_mode_from_enter_info.getValue().LIZIZ != null && (c310760Bzz = live_multi_scene_play_mode_from_enter_info.getValue().LIZIZ.get(Integer.valueOf(i))) != null) {
            return new Pair<>(Boolean.TRUE, Long.valueOf(c310760Bzz.LIZ));
        }
        return new Pair<>(Boolean.FALSE, 0L);
    }

    public static boolean isEqualOnVoice(IRoom iRoom) {
        int uiLayout;
        boolean z;
        if (iRoom == null) {
            return false;
        }
        if (iRoom.getLinkInitResult() == null) {
            if (iRoom.getLinkerDetail() == null) {
                uiLayout = 21;
            } else {
                uiLayout = iRoom.getLinkerDetail().getUiLayout();
            }
        } else {
            uiLayout = iRoom.getLinkInitResult().getUiLayout();
        }
        if (iRoom.getLinkInitResult() != null && iRoom.getLinkInitResult().isTeamFightShowing() && !iRoom.getLinkInitResult().isFlexibleTeamFight()) {
            z = true;
        } else {
            z = false;
        }
        if (iRoom.getLinkerDetail() != null && iRoom.getLinkerDetail().isTeamFightShowing()) {
            if (iRoom.getLinkerDetail().isFlexibleTeamFight()) {
                z = false;
            } else {
                z = true;
            }
        }
        if (uiLayout != 24 && (uiLayout != 22 || z)) {
            return false;
        }
        return true;
    }

    public static boolean needFetchEnterInfo(List<Long> list) {
        if (!LIVE_MULTI_SCENE_PLAY_MODE_FROM_ENTER_INFO.INSTANCE.getValue().LIZ || list == null) {
            return false;
        }
        Iterator<Long> it = list.iterator();
        while (it.hasNext()) {
            long jLongValue = it.next().longValue();
            LIVE_MULTI_SCENE_PLAY_MODE_FROM_ENTER_INFO live_multi_scene_play_mode_from_enter_info = LIVE_MULTI_SCENE_PLAY_MODE_FROM_ENTER_INFO.INSTANCE;
            if (live_multi_scene_play_mode_from_enter_info.getValue().LIZIZ != null && live_multi_scene_play_mode_from_enter_info.getValue().LIZIZ.containsKey(Integer.valueOf((int) jLongValue))) {
                return true;
            }
        }
        return false;
    }

    public static int toUILayout(int i, List<Long> list) {
        if (list != null && !list.isEmpty()) {
            if (list.contains(4L)) {
                if (i == 12) {
                    return 2;
                }
                return 7;
            }
            if (list.contains(13L)) {
                if (i == 12) {
                    return 3;
                }
                return 6;
            }
            if (list.contains(2L) && i != 12) {
                return 1;
            }
            if (list.contains(14L)) {
                return 4;
            }
            if (list.contains(16L)) {
                return 51;
            }
            return 0;
        }
        if (i == 12) {
            return 5;
        }
        if (i == 16) {
            return 51;
        }
        return 0;
    }
}
