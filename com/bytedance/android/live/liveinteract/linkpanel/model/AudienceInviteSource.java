package com.bytedance.android.live.liveinteract.linkpanel.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class AudienceInviteSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AudienceInviteSource[] $VALUES;
    public static final AudienceInviteSource GAME_PANNEL;
    public static final AudienceInviteSource JoinRealTimeChorus;
    public static final AudienceInviteSource NONE;
    public static final AudienceInviteSource ORIGIN;
    public static final AudienceInviteSource PUBLIC_AREA_COMMENT;
    public static final AudienceInviteSource REALTIME_CHORUS;
    public static final AudienceInviteSource USER_SEARCH;
    public final int value;

    public static EnumEntries<AudienceInviteSource> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AudienceInviteSource[] values() {
        return (AudienceInviteSource[]) $VALUES.clone();
    }

    static {
        AudienceInviteSource audienceInviteSource = new AudienceInviteSource("NONE", 0, 0);
        NONE = audienceInviteSource;
        AudienceInviteSource audienceInviteSource2 = new AudienceInviteSource("ORIGIN", 1, 1);
        ORIGIN = audienceInviteSource2;
        AudienceInviteSource audienceInviteSource3 = new AudienceInviteSource("GAME_PANNEL", 2, 2);
        GAME_PANNEL = audienceInviteSource3;
        AudienceInviteSource audienceInviteSource4 = new AudienceInviteSource("PUBLIC_AREA_COMMENT", 3, 3);
        PUBLIC_AREA_COMMENT = audienceInviteSource4;
        AudienceInviteSource audienceInviteSource5 = new AudienceInviteSource("USER_SEARCH", 4, 4);
        USER_SEARCH = audienceInviteSource5;
        AudienceInviteSource audienceInviteSource6 = new AudienceInviteSource("REALTIME_CHORUS", 5, 5);
        REALTIME_CHORUS = audienceInviteSource6;
        AudienceInviteSource audienceInviteSource7 = new AudienceInviteSource("JoinRealTimeChorus", 6, 6);
        JoinRealTimeChorus = audienceInviteSource7;
        AudienceInviteSource[] audienceInviteSourceArr = {audienceInviteSource, audienceInviteSource2, audienceInviteSource3, audienceInviteSource4, audienceInviteSource5, audienceInviteSource6, audienceInviteSource7};
        $VALUES = audienceInviteSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(audienceInviteSourceArr);
    }

    public static AudienceInviteSource valueOf(String str) {
        return (AudienceInviteSource) Enum.valueOf(AudienceInviteSource.class, str);
    }

    public AudienceInviteSource(String str, int i, int i2) {
        this.value = i2;
    }
}
