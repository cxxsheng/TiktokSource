package com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class LinkmicSysKickOutSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LinkmicSysKickOutSource[] $VALUES;
    public static final LinkmicSysKickOutSource LinkmicKickOutSource_ByAudit;
    public static final LinkmicSysKickOutSource LinkmicKickOutSource_CheckAudienceFail;
    public static final LinkmicSysKickOutSource LinkmicKickOutSource_Normal;
    public static final LinkmicSysKickOutSource LinkmicKickOutSource_NotInLinker;
    public static final LinkmicSysKickOutSource LinkmicKickOutSource_NotInRtc;
    public static final LinkmicSysKickOutSource LinkmicKickOutSource_UserOutOfPing;
    public final int source;

    public static EnumEntries<LinkmicSysKickOutSource> getEntries() {
        return $ENTRIES;
    }

    public final int getSource() {
        return this.source;
    }

    public static LinkmicSysKickOutSource[] values() {
        return (LinkmicSysKickOutSource[]) $VALUES.clone();
    }

    static {
        LinkmicSysKickOutSource linkmicSysKickOutSource = new LinkmicSysKickOutSource("LinkmicKickOutSource_Normal", 0, 0);
        LinkmicKickOutSource_Normal = linkmicSysKickOutSource;
        LinkmicSysKickOutSource linkmicSysKickOutSource2 = new LinkmicSysKickOutSource("LinkmicKickOutSource_ByAudit", 1, 1);
        LinkmicKickOutSource_ByAudit = linkmicSysKickOutSource2;
        LinkmicSysKickOutSource linkmicSysKickOutSource3 = new LinkmicSysKickOutSource("LinkmicKickOutSource_NotInRtc", 2, 2);
        LinkmicKickOutSource_NotInRtc = linkmicSysKickOutSource3;
        LinkmicSysKickOutSource linkmicSysKickOutSource4 = new LinkmicSysKickOutSource("LinkmicKickOutSource_NotInLinker", 3, 3);
        LinkmicKickOutSource_NotInLinker = linkmicSysKickOutSource4;
        LinkmicSysKickOutSource linkmicSysKickOutSource5 = new LinkmicSysKickOutSource("LinkmicKickOutSource_UserOutOfPing", 4, 4);
        LinkmicKickOutSource_UserOutOfPing = linkmicSysKickOutSource5;
        LinkmicSysKickOutSource linkmicSysKickOutSource6 = new LinkmicSysKickOutSource("LinkmicKickOutSource_CheckAudienceFail", 5, 5);
        LinkmicKickOutSource_CheckAudienceFail = linkmicSysKickOutSource6;
        LinkmicSysKickOutSource[] linkmicSysKickOutSourceArr = {linkmicSysKickOutSource, linkmicSysKickOutSource2, linkmicSysKickOutSource3, linkmicSysKickOutSource4, linkmicSysKickOutSource5, linkmicSysKickOutSource6};
        $VALUES = linkmicSysKickOutSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(linkmicSysKickOutSourceArr);
    }

    public static LinkmicSysKickOutSource valueOf(String str) {
        return (LinkmicSysKickOutSource) Enum.valueOf(LinkmicSysKickOutSource.class, str);
    }

    public LinkmicSysKickOutSource(String str, int i, int i2) {
        this.source = i2;
    }
}
