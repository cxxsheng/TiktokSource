package com.bytedance.android.live.revlink.impl.multianchor.pk.team;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class TeamStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TeamStatus[] $VALUES;
    public static final TeamStatus LEFT;
    public static final TeamStatus RIGHT;

    public static EnumEntries<TeamStatus> getEntries() {
        return $ENTRIES;
    }

    public static TeamStatus[] values() {
        return (TeamStatus[]) $VALUES.clone();
    }

    static {
        TeamStatus teamStatus = new TeamStatus("LEFT", 0);
        LEFT = teamStatus;
        TeamStatus teamStatus2 = new TeamStatus("RIGHT", 1);
        RIGHT = teamStatus2;
        TeamStatus[] teamStatusArr = {teamStatus, teamStatus2};
        $VALUES = teamStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(teamStatusArr);
    }

    public static TeamStatus valueOf(String str) {
        return (TeamStatus) Enum.valueOf(TeamStatus.class, str);
    }

    public TeamStatus(String str, int i) {
    }
}
