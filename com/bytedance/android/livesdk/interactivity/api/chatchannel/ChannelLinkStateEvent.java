package com.bytedance.android.livesdk.interactivity.api.chatchannel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class ChannelLinkStateEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ChannelLinkStateEvent[] $VALUES;
    public static final ChannelLinkStateEvent AudioSwitchOff;
    public static final ChannelLinkStateEvent AudioSwitchOpen;
    public static final ChannelLinkStateEvent ExitChannel;
    public static final ChannelLinkStateEvent ExitRoom;
    public static final ChannelLinkStateEvent LandscapeDialogHide;
    public static final ChannelLinkStateEvent LandscapeDialogShow;
    public static final ChannelLinkStateEvent RoomEnd;
    public static final ChannelLinkStateEvent RtcExtInfoUpdate;
    public static final ChannelLinkStateEvent SwitchToEmpty;
    public static final ChannelLinkStateEvent SwitchToOtherChannel;
    public static final ChannelLinkStateEvent SwitchToOtherTab;
    public static final ChannelLinkStateEvent SwitchToPublic;
    public static final ChannelLinkStateEvent SwitchToThisChannel;
    public static final ChannelLinkStateEvent SwitchToThisTab;
    public static final ChannelLinkStateEvent ToBackground;
    public static final ChannelLinkStateEvent ToForeground;

    public static EnumEntries<ChannelLinkStateEvent> getEntries() {
        return $ENTRIES;
    }

    public static ChannelLinkStateEvent[] values() {
        return (ChannelLinkStateEvent[]) $VALUES.clone();
    }

    static {
        ChannelLinkStateEvent channelLinkStateEvent = new ChannelLinkStateEvent("SwitchToThisChannel", 0);
        SwitchToThisChannel = channelLinkStateEvent;
        ChannelLinkStateEvent channelLinkStateEvent2 = new ChannelLinkStateEvent("SwitchToOtherChannel", 1);
        SwitchToOtherChannel = channelLinkStateEvent2;
        ChannelLinkStateEvent channelLinkStateEvent3 = new ChannelLinkStateEvent("SwitchToPublic", 2);
        SwitchToPublic = channelLinkStateEvent3;
        ChannelLinkStateEvent channelLinkStateEvent4 = new ChannelLinkStateEvent("SwitchToEmpty", 3);
        SwitchToEmpty = channelLinkStateEvent4;
        ChannelLinkStateEvent channelLinkStateEvent5 = new ChannelLinkStateEvent("SwitchToThisTab", 4);
        SwitchToThisTab = channelLinkStateEvent5;
        ChannelLinkStateEvent channelLinkStateEvent6 = new ChannelLinkStateEvent("SwitchToOtherTab", 5);
        SwitchToOtherTab = channelLinkStateEvent6;
        ChannelLinkStateEvent channelLinkStateEvent7 = new ChannelLinkStateEvent("LandscapeDialogShow", 6);
        LandscapeDialogShow = channelLinkStateEvent7;
        ChannelLinkStateEvent channelLinkStateEvent8 = new ChannelLinkStateEvent("LandscapeDialogHide", 7);
        LandscapeDialogHide = channelLinkStateEvent8;
        ChannelLinkStateEvent channelLinkStateEvent9 = new ChannelLinkStateEvent("AudioSwitchOpen", 8);
        AudioSwitchOpen = channelLinkStateEvent9;
        ChannelLinkStateEvent channelLinkStateEvent10 = new ChannelLinkStateEvent("AudioSwitchOff", 9);
        AudioSwitchOff = channelLinkStateEvent10;
        ChannelLinkStateEvent channelLinkStateEvent11 = new ChannelLinkStateEvent("RtcExtInfoUpdate", 10);
        RtcExtInfoUpdate = channelLinkStateEvent11;
        ChannelLinkStateEvent channelLinkStateEvent12 = new ChannelLinkStateEvent("ToForeground", 11);
        ToForeground = channelLinkStateEvent12;
        ChannelLinkStateEvent channelLinkStateEvent13 = new ChannelLinkStateEvent("ToBackground", 12);
        ToBackground = channelLinkStateEvent13;
        ChannelLinkStateEvent channelLinkStateEvent14 = new ChannelLinkStateEvent("ExitChannel", 13);
        ExitChannel = channelLinkStateEvent14;
        ChannelLinkStateEvent channelLinkStateEvent15 = new ChannelLinkStateEvent("ExitRoom", 14);
        ExitRoom = channelLinkStateEvent15;
        ChannelLinkStateEvent channelLinkStateEvent16 = new ChannelLinkStateEvent("RoomEnd", 15);
        RoomEnd = channelLinkStateEvent16;
        ChannelLinkStateEvent[] channelLinkStateEventArr = {channelLinkStateEvent, channelLinkStateEvent2, channelLinkStateEvent3, channelLinkStateEvent4, channelLinkStateEvent5, channelLinkStateEvent6, channelLinkStateEvent7, channelLinkStateEvent8, channelLinkStateEvent9, channelLinkStateEvent10, channelLinkStateEvent11, channelLinkStateEvent12, channelLinkStateEvent13, channelLinkStateEvent14, channelLinkStateEvent15, channelLinkStateEvent16};
        $VALUES = channelLinkStateEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(channelLinkStateEventArr);
    }

    public static ChannelLinkStateEvent valueOf(String str) {
        return (ChannelLinkStateEvent) Enum.valueOf(ChannelLinkStateEvent.class, str);
    }

    public ChannelLinkStateEvent(String str, int i) {
    }
}
