package com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink;

import X.C0PCI;
import X.C0PCJ;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class MultiLinkHybGuestLinkGetAction implements C0PCI {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MultiLinkHybGuestLinkGetAction[] $VALUES;
    public static final MultiLinkHybGuestLinkGetAction CheckChannel;
    public static final C0PCJ Companion;
    public static final MultiLinkHybGuestLinkGetAction GetLinkState;
    public final String actionType;

    public static EnumEntries<MultiLinkHybGuestLinkGetAction> getEntries() {
        return $ENTRIES;
    }

    public final String getActionType() {
        return this.actionType;
    }

    public static MultiLinkHybGuestLinkGetAction[] values() {
        return (MultiLinkHybGuestLinkGetAction[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0PCJ] */
    static {
        MultiLinkHybGuestLinkGetAction multiLinkHybGuestLinkGetAction = new MultiLinkHybGuestLinkGetAction("CheckChannel", 0, "check_channel");
        CheckChannel = multiLinkHybGuestLinkGetAction;
        MultiLinkHybGuestLinkGetAction multiLinkHybGuestLinkGetAction2 = new MultiLinkHybGuestLinkGetAction("GetLinkState", 1, "get_link_state");
        GetLinkState = multiLinkHybGuestLinkGetAction2;
        MultiLinkHybGuestLinkGetAction[] multiLinkHybGuestLinkGetActionArr = {multiLinkHybGuestLinkGetAction, multiLinkHybGuestLinkGetAction2};
        $VALUES = multiLinkHybGuestLinkGetActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(multiLinkHybGuestLinkGetActionArr);
        Companion = new Object() { // from class: X.0PCJ
        };
    }

    public static MultiLinkHybGuestLinkGetAction valueOf(String str) {
        return (MultiLinkHybGuestLinkGetAction) Enum.valueOf(MultiLinkHybGuestLinkGetAction.class, str);
    }

    public MultiLinkHybGuestLinkGetAction(String str, int i, String str2) {
        this.actionType = str2;
    }
}
