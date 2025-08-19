package com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink;

import X.C0PCI;
import X.C0PCK;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class MultiLinkHybMainLinkGetAction implements C0PCI {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MultiLinkHybMainLinkGetAction[] $VALUES;
    public static final C0PCK Companion = new Object() { // from class: X.0PCK
    };
    public final String actionType;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0PCK] */
    static {
        MultiLinkHybMainLinkGetAction[] multiLinkHybMainLinkGetActionArr = new MultiLinkHybMainLinkGetAction[0];
        $VALUES = multiLinkHybMainLinkGetActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(multiLinkHybMainLinkGetActionArr);
    }

    public static EnumEntries<MultiLinkHybMainLinkGetAction> getEntries() {
        return $ENTRIES;
    }

    public final String getActionType() {
        return this.actionType;
    }

    public static MultiLinkHybMainLinkGetAction[] values() {
        return (MultiLinkHybMainLinkGetAction[]) $VALUES.clone();
    }

    public static MultiLinkHybMainLinkGetAction valueOf(String str) {
        return (MultiLinkHybMainLinkGetAction) Enum.valueOf(MultiLinkHybMainLinkGetAction.class, str);
    }
}
