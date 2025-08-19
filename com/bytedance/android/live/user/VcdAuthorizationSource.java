package com.bytedance.android.live.user;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class VcdAuthorizationSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VcdAuthorizationSource[] $VALUES;
    public static final VcdAuthorizationSource LINK_IN_ROOM;
    public static final VcdAuthorizationSource LOTTERY_CREATE;
    public static final VcdAuthorizationSource LOTTERY_PARTICIPATE;
    public static final VcdAuthorizationSource LUCKY_BOX_RUSH;
    public static final VcdAuthorizationSource LUCKY_BOX_SEND;
    public static final VcdAuthorizationSource ROOM_CREATE;
    public final String source;

    public static EnumEntries<VcdAuthorizationSource> getEntries() {
        return $ENTRIES;
    }

    public final String getSource() {
        return this.source;
    }

    public static VcdAuthorizationSource[] values() {
        return (VcdAuthorizationSource[]) $VALUES.clone();
    }

    static {
        VcdAuthorizationSource vcdAuthorizationSource = new VcdAuthorizationSource("ROOM_CREATE", 0, "room_create");
        ROOM_CREATE = vcdAuthorizationSource;
        VcdAuthorizationSource vcdAuthorizationSource2 = new VcdAuthorizationSource("LUCKY_BOX_SEND", 1, "lucky_box_send");
        LUCKY_BOX_SEND = vcdAuthorizationSource2;
        VcdAuthorizationSource vcdAuthorizationSource3 = new VcdAuthorizationSource("LUCKY_BOX_RUSH", 2, "lucky_box_rush");
        LUCKY_BOX_RUSH = vcdAuthorizationSource3;
        VcdAuthorizationSource vcdAuthorizationSource4 = new VcdAuthorizationSource("LINK_IN_ROOM", 3, "linkmic_audience");
        LINK_IN_ROOM = vcdAuthorizationSource4;
        VcdAuthorizationSource vcdAuthorizationSource5 = new VcdAuthorizationSource("LOTTERY_CREATE", 4, "lottery_create");
        LOTTERY_CREATE = vcdAuthorizationSource5;
        VcdAuthorizationSource vcdAuthorizationSource6 = new VcdAuthorizationSource("LOTTERY_PARTICIPATE", 5, "lottery_participate");
        LOTTERY_PARTICIPATE = vcdAuthorizationSource6;
        VcdAuthorizationSource[] vcdAuthorizationSourceArr = {vcdAuthorizationSource, vcdAuthorizationSource2, vcdAuthorizationSource3, vcdAuthorizationSource4, vcdAuthorizationSource5, vcdAuthorizationSource6};
        $VALUES = vcdAuthorizationSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(vcdAuthorizationSourceArr);
    }

    public static VcdAuthorizationSource valueOf(String str) {
        return (VcdAuthorizationSource) Enum.valueOf(VcdAuthorizationSource.class, str);
    }

    public VcdAuthorizationSource(String str, int i, String str2) {
        this.source = str2;
    }
}
