package com.bytedance.android.live.revlink.impl.multianchor.dialog.transfer.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class PlayerStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayerStatus[] $VALUES;
    public static final PlayerStatus ERROR_CODE_BOTTOM_BG_BELOW_RENDER;
    public static final PlayerStatus ERROR_CODE_BOTTOM_BG_ROOT_DIFF;
    public static final PlayerStatus ERROR_CODE_LAYOUT_PARAM_INVISIBLE;
    public static final PlayerStatus ERROR_CODE_LAYOUT_PARAM_MISMATCH;
    public static final PlayerStatus ERROR_CODE_NO_ERROR;
    public static final PlayerStatus ERROR_CODE_RENDER_SEI_DIFF;
    public static final PlayerStatus ERROR_CODE_TOP_BG_BELOW_RENDER;
    public static final PlayerStatus ERROR_CODE_TOP_BG_ROOT_DIFF;
    public final int code;
    public final String description;

    public static EnumEntries<PlayerStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getDescription() {
        return this.description;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.description;
    }

    public static PlayerStatus[] values() {
        return (PlayerStatus[]) $VALUES.clone();
    }

    static {
        PlayerStatus playerStatus = new PlayerStatus("ERROR_CODE_NO_ERROR", 0, 0, "multiPlayerNoError");
        ERROR_CODE_NO_ERROR = playerStatus;
        PlayerStatus playerStatus2 = new PlayerStatus("ERROR_CODE_LAYOUT_PARAM_MISMATCH", 1, 1, "multiPlayerLayoutParamMismatch");
        ERROR_CODE_LAYOUT_PARAM_MISMATCH = playerStatus2;
        PlayerStatus playerStatus3 = new PlayerStatus("ERROR_CODE_LAYOUT_PARAM_INVISIBLE", 2, 2, "multiPlayerLayoutParamInvisible");
        ERROR_CODE_LAYOUT_PARAM_INVISIBLE = playerStatus3;
        PlayerStatus playerStatus4 = new PlayerStatus("ERROR_CODE_TOP_BG_ROOT_DIFF", 3, 3, "multiPlayerTopBgRootDiff");
        ERROR_CODE_TOP_BG_ROOT_DIFF = playerStatus4;
        PlayerStatus playerStatus5 = new PlayerStatus("ERROR_CODE_BOTTOM_BG_ROOT_DIFF", 4, 4, "multiPlayerBottomBgRootDiff");
        ERROR_CODE_BOTTOM_BG_ROOT_DIFF = playerStatus5;
        PlayerStatus playerStatus6 = new PlayerStatus("ERROR_CODE_TOP_BG_BELOW_RENDER", 5, 5, "multiPlayerTopBgBelowRender");
        ERROR_CODE_TOP_BG_BELOW_RENDER = playerStatus6;
        PlayerStatus playerStatus7 = new PlayerStatus("ERROR_CODE_BOTTOM_BG_BELOW_RENDER", 6, 6, "multiPlayerBottomBgBelowRender");
        ERROR_CODE_BOTTOM_BG_BELOW_RENDER = playerStatus7;
        PlayerStatus playerStatus8 = new PlayerStatus("ERROR_CODE_RENDER_SEI_DIFF", 7, 7, "multiPlayerRenderSeiDiff");
        ERROR_CODE_RENDER_SEI_DIFF = playerStatus8;
        PlayerStatus[] playerStatusArr = {playerStatus, playerStatus2, playerStatus3, playerStatus4, playerStatus5, playerStatus6, playerStatus7, playerStatus8};
        $VALUES = playerStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playerStatusArr);
    }

    public static PlayerStatus valueOf(String str) {
        return (PlayerStatus) Enum.valueOf(PlayerStatus.class, str);
    }

    public PlayerStatus(String str, int i, int i2, String str2) {
        this.code = i2;
        this.description = str2;
    }
}
