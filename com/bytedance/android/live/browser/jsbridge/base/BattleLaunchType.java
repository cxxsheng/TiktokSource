package com.bytedance.android.live.browser.jsbridge.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class BattleLaunchType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BattleLaunchType[] $VALUES;
    public static final BattleLaunchType BizEnd;
    public static final BattleLaunchType BizInvite;
    public static final BattleLaunchType Invite;
    public static final BattleLaunchType Open;
    public static final BattleLaunchType Reply;
    public static final BattleLaunchType SwitchAndOpen;
    public final int type;

    public static EnumEntries<BattleLaunchType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static BattleLaunchType[] values() {
        return (BattleLaunchType[]) $VALUES.clone();
    }

    static {
        BattleLaunchType battleLaunchType = new BattleLaunchType("Invite", 0, 1);
        Invite = battleLaunchType;
        BattleLaunchType battleLaunchType2 = new BattleLaunchType("Reply", 1, 2);
        Reply = battleLaunchType2;
        BattleLaunchType battleLaunchType3 = new BattleLaunchType("Open", 2, 3);
        Open = battleLaunchType3;
        BattleLaunchType battleLaunchType4 = new BattleLaunchType("SwitchAndOpen", 3, 4);
        SwitchAndOpen = battleLaunchType4;
        BattleLaunchType battleLaunchType5 = new BattleLaunchType("BizInvite", 4, 5);
        BizInvite = battleLaunchType5;
        BattleLaunchType battleLaunchType6 = new BattleLaunchType("BizEnd", 5, 6);
        BizEnd = battleLaunchType6;
        BattleLaunchType[] battleLaunchTypeArr = {battleLaunchType, battleLaunchType2, battleLaunchType3, battleLaunchType4, battleLaunchType5, battleLaunchType6};
        $VALUES = battleLaunchTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(battleLaunchTypeArr);
    }

    public static BattleLaunchType valueOf(String str) {
        return (BattleLaunchType) Enum.valueOf(BattleLaunchType.class, str);
    }

    public BattleLaunchType(String str, int i, int i2) {
        this.type = i2;
    }
}
