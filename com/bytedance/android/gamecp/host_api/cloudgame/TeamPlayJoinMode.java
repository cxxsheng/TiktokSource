package com.bytedance.android.gamecp.host_api.cloudgame;

import X.C19694211uj;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class TeamPlayJoinMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TeamPlayJoinMode[] $VALUES;
    public static final C19694211uj Companion;
    public static final TeamPlayJoinMode NORMAL_JOIN;
    public static final TeamPlayJoinMode PAY_JOIN;
    public final int type;

    public static EnumEntries<TeamPlayJoinMode> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static TeamPlayJoinMode[] values() {
        return (TeamPlayJoinMode[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.11uj] */
    static {
        TeamPlayJoinMode teamPlayJoinMode = new TeamPlayJoinMode("NORMAL_JOIN", 0, 0);
        NORMAL_JOIN = teamPlayJoinMode;
        TeamPlayJoinMode teamPlayJoinMode2 = new TeamPlayJoinMode("PAY_JOIN", 1, 1);
        PAY_JOIN = teamPlayJoinMode2;
        TeamPlayJoinMode[] teamPlayJoinModeArr = {teamPlayJoinMode, teamPlayJoinMode2};
        $VALUES = teamPlayJoinModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(teamPlayJoinModeArr);
        Companion = new Object() { // from class: X.11uj
        };
    }

    public static TeamPlayJoinMode valueOf(String str) {
        return (TeamPlayJoinMode) Enum.valueOf(TeamPlayJoinMode.class, str);
    }

    public TeamPlayJoinMode(String str, int i, int i2) {
        this.type = i2;
    }
}
