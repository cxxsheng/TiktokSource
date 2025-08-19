package com.bytedance.android.live.revlink.link.biz.doublecomponent;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class LinkState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LinkState[] $VALUES;
    public static final LinkState CONNECTION_SUCCEED;
    public static final LinkState DISABLED;
    public static final LinkState FINISH;
    public static final LinkState FINISH_FAILED;
    public static final LinkState FINISH_SUCCEED;
    public static final LinkState SELF_JOIN;
    public static final LinkState SELF_JOIN_SUCCEED;
    public static final LinkState TURN_OFF_ENGINE;
    public static final LinkState TURN_OFF_ENGINE_SUCCEED;
    public static final LinkState TURN_ON_ENGINE;
    public static final LinkState TURN_ON_ENGINE_SUCCEED;
    public static final LinkState UNLOADED;

    public static EnumEntries<LinkState> getEntries() {
        return $ENTRIES;
    }

    public static LinkState[] values() {
        return (LinkState[]) $VALUES.clone();
    }

    static {
        LinkState linkState = new LinkState("DISABLED", 0);
        DISABLED = linkState;
        LinkState linkState2 = new LinkState("SELF_JOIN", 1);
        SELF_JOIN = linkState2;
        LinkState linkState3 = new LinkState("SELF_JOIN_SUCCEED", 2);
        SELF_JOIN_SUCCEED = linkState3;
        LinkState linkState4 = new LinkState("TURN_ON_ENGINE", 3);
        TURN_ON_ENGINE = linkState4;
        LinkState linkState5 = new LinkState("TURN_ON_ENGINE_SUCCEED", 4);
        TURN_ON_ENGINE_SUCCEED = linkState5;
        LinkState linkState6 = new LinkState("CONNECTION_SUCCEED", 5);
        CONNECTION_SUCCEED = linkState6;
        LinkState linkState7 = new LinkState("FINISH", 6);
        FINISH = linkState7;
        LinkState linkState8 = new LinkState("FINISH_SUCCEED", 7);
        FINISH_SUCCEED = linkState8;
        LinkState linkState9 = new LinkState("FINISH_FAILED", 8);
        FINISH_FAILED = linkState9;
        LinkState linkState10 = new LinkState("TURN_OFF_ENGINE", 9);
        TURN_OFF_ENGINE = linkState10;
        LinkState linkState11 = new LinkState("TURN_OFF_ENGINE_SUCCEED", 10);
        TURN_OFF_ENGINE_SUCCEED = linkState11;
        LinkState linkState12 = new LinkState("UNLOADED", 11);
        UNLOADED = linkState12;
        LinkState[] linkStateArr = {linkState, linkState2, linkState3, linkState4, linkState5, linkState6, linkState7, linkState8, linkState9, linkState10, linkState11, linkState12};
        $VALUES = linkStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(linkStateArr);
    }

    public static LinkState valueOf(String str) {
        return (LinkState) Enum.valueOf(LinkState.class, str);
    }

    public LinkState(String str, int i) {
    }
}
