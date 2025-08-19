package com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink;

import X.C0PC2;
import X.C0PC6;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class MultiLinkHybGuestLinkChangeAction implements C0PC6 {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MultiLinkHybGuestLinkChangeAction[] $VALUES;
    public static final C0PC2 Companion;
    public static final MultiLinkHybGuestLinkChangeAction OnlookerEnterChannel;
    public static final MultiLinkHybGuestLinkChangeAction OnlookerLeaveChannel;
    public static final MultiLinkHybGuestLinkChangeAction OwnerFinishChannel;
    public static final MultiLinkHybGuestLinkChangeAction OwnerJoinChannel;
    public static final MultiLinkHybGuestLinkChangeAction ReleaseRtcEngine;
    public final String actionType;

    public static EnumEntries<MultiLinkHybGuestLinkChangeAction> getEntries() {
        return $ENTRIES;
    }

    public final String getActionType() {
        return this.actionType;
    }

    public static MultiLinkHybGuestLinkChangeAction[] values() {
        return (MultiLinkHybGuestLinkChangeAction[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0PC2] */
    static {
        MultiLinkHybGuestLinkChangeAction multiLinkHybGuestLinkChangeAction = new MultiLinkHybGuestLinkChangeAction("OwnerJoinChannel", 0, "owner_join_channel");
        OwnerJoinChannel = multiLinkHybGuestLinkChangeAction;
        MultiLinkHybGuestLinkChangeAction multiLinkHybGuestLinkChangeAction2 = new MultiLinkHybGuestLinkChangeAction("OnlookerEnterChannel", 1, "onlooker_enter_channel");
        OnlookerEnterChannel = multiLinkHybGuestLinkChangeAction2;
        MultiLinkHybGuestLinkChangeAction multiLinkHybGuestLinkChangeAction3 = new MultiLinkHybGuestLinkChangeAction("OwnerFinishChannel", 2, "owner_finish_channel");
        OwnerFinishChannel = multiLinkHybGuestLinkChangeAction3;
        MultiLinkHybGuestLinkChangeAction multiLinkHybGuestLinkChangeAction4 = new MultiLinkHybGuestLinkChangeAction("OnlookerLeaveChannel", 3, "onlooker_leave_channel");
        OnlookerLeaveChannel = multiLinkHybGuestLinkChangeAction4;
        MultiLinkHybGuestLinkChangeAction multiLinkHybGuestLinkChangeAction5 = new MultiLinkHybGuestLinkChangeAction("ReleaseRtcEngine", 4, "release_rtc_engine");
        ReleaseRtcEngine = multiLinkHybGuestLinkChangeAction5;
        MultiLinkHybGuestLinkChangeAction[] multiLinkHybGuestLinkChangeActionArr = {multiLinkHybGuestLinkChangeAction, multiLinkHybGuestLinkChangeAction2, multiLinkHybGuestLinkChangeAction3, multiLinkHybGuestLinkChangeAction4, multiLinkHybGuestLinkChangeAction5};
        $VALUES = multiLinkHybGuestLinkChangeActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(multiLinkHybGuestLinkChangeActionArr);
        Companion = new Object() { // from class: X.0PC2
        };
    }

    public static MultiLinkHybGuestLinkChangeAction valueOf(String str) {
        return (MultiLinkHybGuestLinkChangeAction) Enum.valueOf(MultiLinkHybGuestLinkChangeAction.class, str);
    }

    public MultiLinkHybGuestLinkChangeAction(String str, int i, String str2) {
        this.actionType = str2;
    }
}
