package com.bytedance.android.gamecp.host_api.im;

import X.C0A82;
import X.C0A83;
import X.C2450609cD;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class LiveImType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveImType[] $VALUES;
    public final Class<? extends IMMessage> clz;
    public final String wsMethod;
    public static final LiveImType OPEN_GAME_CLOUD_GAMING_POD_MESSAGE = new LiveImType("OPEN_GAME_CLOUD_GAMING_POD_MESSAGE", 0, "WebcastCloudGamingPodMessage", CloudGamingPodMessage.class);
    public static final LiveImType TEAM_PLAY_INFO_MESSAGE = new LiveImType("TEAM_PLAY_INFO_MESSAGE", 1, "WebcastTeamPlayTeamInfoMessage", TeamPlayTeamInfoMessage.class);
    public static final LiveImType TEAM_PLAY_APPLY_LIST_CHANGE_MESSAGE = new LiveImType("TEAM_PLAY_APPLY_LIST_CHANGE_MESSAGE", 2, "WebcastTeamPlayApplyListChangeMessage", C0A82.class);
    public static final LiveImType TEAM_PLAY_X_GAME_CLOSE_MESSAGE = new LiveImType("TEAM_PLAY_X_GAME_CLOSE_MESSAGE", 3, "WebcastTeamPlayXGameCloseMessage", TeamPlayXGameCloseMessage.class);
    public static final LiveImType TEAM_PLAY_DEBUG_ENTRANCE_MESSAGE = new LiveImType("TEAM_PLAY_DEBUG_ENTRANCE_MESSAGE", 4, "WebcastPlayDebugEntranceMessage", PlayDebugEntranceMessage.class);
    public static final LiveImType INTERACTION_PLAY_OPEN_CLOUD_GAME_MESSAGE = new LiveImType("INTERACTION_PLAY_OPEN_CLOUD_GAME_MESSAGE", 5, "WebcastInteractionPlayOpenCloudGameMessage", InteractionPlayOpenCloudGameMessage.class);
    public static final LiveImType INTERACTION_PLAY_AUTH_MESSAGE = new LiveImType("INTERACTION_PLAY_AUTH_MESSAGE", 6, "WebcastInteractionPlayRealNameAuthMessage", InteractionPlayRealNameAuthMessage.class);
    public static final LiveImType INTERACTION_PLAY_TOAST_MESSAGE = new LiveImType("INTERACTION_PLAY_TOAST_MESSAGE", 7, "WebcastInteractionPlayToastMessage", InteractionPlayToastMessage.class);
    public static final LiveImType TEAM_PLAY_APPLY_PERMIT_MESSAGE = new LiveImType("TEAM_PLAY_APPLY_PERMIT_MESSAGE", 8, "WebcastTeamPlayApplyPermitMessage", TeamPlayApplyPermitMessage.class);
    public static final LiveImType INTERACTION_PLAY_BAN_MESSAGE = new LiveImType("INTERACTION_PLAY_BAN_MESSAGE", 9, "WebcastInteractionPlayBanMessage", InteractionPlayBanMessage.class);
    public static final LiveImType TEAM_PLAY_INTERACTIVE_BAR_MESSAGE = new LiveImType("TEAM_PLAY_INTERACTIVE_BAR_MESSAGE", 10, "WebcastTeamPlayInteractiveBarMessage", C0A83.class);
    public static final LiveImType TEAM_PLAY_NEW_APPLY_MESSAGE = new LiveImType("TEAM_PLAY_NEW_APPLY_MESSAGE", 11, "WebcastTeamPlayNewApplyMessage", C2450609cD.class);

    public static final /* synthetic */ LiveImType[] $values() {
        return new LiveImType[]{OPEN_GAME_CLOUD_GAMING_POD_MESSAGE, TEAM_PLAY_INFO_MESSAGE, TEAM_PLAY_APPLY_LIST_CHANGE_MESSAGE, TEAM_PLAY_X_GAME_CLOSE_MESSAGE, TEAM_PLAY_DEBUG_ENTRANCE_MESSAGE, INTERACTION_PLAY_OPEN_CLOUD_GAME_MESSAGE, INTERACTION_PLAY_AUTH_MESSAGE, INTERACTION_PLAY_TOAST_MESSAGE, TEAM_PLAY_APPLY_PERMIT_MESSAGE, INTERACTION_PLAY_BAN_MESSAGE, TEAM_PLAY_INTERACTIVE_BAR_MESSAGE, TEAM_PLAY_NEW_APPLY_MESSAGE};
    }

    public static EnumEntries<LiveImType> getEntries() {
        return $ENTRIES;
    }

    public final Class<? extends IMMessage> getClz() {
        return this.clz;
    }

    public final String getWsMethod() {
        return this.wsMethod;
    }

    public static LiveImType[] values() {
        return (LiveImType[]) $VALUES.clone();
    }

    static {
        LiveImType[] liveImTypeArr$values = $values();
        $VALUES = liveImTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(liveImTypeArr$values);
    }

    public static LiveImType valueOf(String str) {
        return (LiveImType) Enum.valueOf(LiveImType.class, str);
    }

    public LiveImType(String str, int i, String str2, Class cls) {
        this.wsMethod = str2;
        this.clz = cls;
    }
}
