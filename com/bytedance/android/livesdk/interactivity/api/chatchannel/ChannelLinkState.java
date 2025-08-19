package com.bytedance.android.livesdk.interactivity.api.chatchannel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class ChannelLinkState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ChannelLinkState[] $VALUES;
    public static final ChannelLinkState Idle;
    public static final ChannelLinkState Resumed;
    public static final ChannelLinkState Started;

    public static EnumEntries<ChannelLinkState> getEntries() {
        return $ENTRIES;
    }

    public static ChannelLinkState[] values() {
        return (ChannelLinkState[]) $VALUES.clone();
    }

    static {
        ChannelLinkState channelLinkState = new ChannelLinkState("Idle", 0);
        Idle = channelLinkState;
        ChannelLinkState channelLinkState2 = new ChannelLinkState("Started", 1);
        Started = channelLinkState2;
        ChannelLinkState channelLinkState3 = new ChannelLinkState("Resumed", 2);
        Resumed = channelLinkState3;
        ChannelLinkState[] channelLinkStateArr = {channelLinkState, channelLinkState2, channelLinkState3};
        $VALUES = channelLinkStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(channelLinkStateArr);
    }

    public static ChannelLinkState valueOf(String str) {
        return (ChannelLinkState) Enum.valueOf(ChannelLinkState.class, str);
    }

    public ChannelLinkState(String str, int i) {
    }
}
