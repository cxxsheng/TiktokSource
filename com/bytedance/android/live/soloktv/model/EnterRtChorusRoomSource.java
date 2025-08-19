package com.bytedance.android.live.soloktv.model;

import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class EnterRtChorusRoomSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EnterRtChorusRoomSource[] $VALUES;
    public static final EnterRtChorusRoomSource ANCHOR_KSONG;
    public static final EnterRtChorusRoomSource CHORUS_PAGE;
    public static final EnterRtChorusRoomSource SOLO_KTV_PAGE;
    public final Pair<String, String> pair;

    public static EnumEntries<EnterRtChorusRoomSource> getEntries() {
        return $ENTRIES;
    }

    public final Pair<String, String> getPair() {
        return this.pair;
    }

    public static EnterRtChorusRoomSource[] values() {
        return (EnterRtChorusRoomSource[]) $VALUES.clone();
    }

    static {
        EnterRtChorusRoomSource enterRtChorusRoomSource = new EnterRtChorusRoomSource(new Pair("chorus_page", "chorus_room_list"), "CHORUS_PAGE", 0);
        CHORUS_PAGE = enterRtChorusRoomSource;
        EnterRtChorusRoomSource enterRtChorusRoomSource2 = new EnterRtChorusRoomSource(new Pair("solo_ktv_page", "single_song"), "SOLO_KTV_PAGE", 1);
        SOLO_KTV_PAGE = enterRtChorusRoomSource2;
        EnterRtChorusRoomSource enterRtChorusRoomSource3 = new EnterRtChorusRoomSource(new Pair("anchor_ksong", "ksong_request_song"), "ANCHOR_KSONG", 2);
        ANCHOR_KSONG = enterRtChorusRoomSource3;
        EnterRtChorusRoomSource[] enterRtChorusRoomSourceArr = {enterRtChorusRoomSource, enterRtChorusRoomSource2, enterRtChorusRoomSource3};
        $VALUES = enterRtChorusRoomSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(enterRtChorusRoomSourceArr);
    }

    public static EnterRtChorusRoomSource valueOf(String str) {
        return (EnterRtChorusRoomSource) Enum.valueOf(EnterRtChorusRoomSource.class, str);
    }

    public EnterRtChorusRoomSource(Pair pair, String str, int i) {
        this.pair = pair;
    }
}
