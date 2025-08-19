package com.bytedance.android.live.liveinteract.plantform.dynamicframe.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class MultiLinkPanelLifecycle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MultiLinkPanelLifecycle[] $VALUES;
    public static final MultiLinkPanelLifecycle HIDE;
    public static final MultiLinkPanelLifecycle SHOW;
    public static final MultiLinkPanelLifecycle UNKONWN;
    public static final MultiLinkPanelLifecycle UPDATE;

    public static EnumEntries<MultiLinkPanelLifecycle> getEntries() {
        return $ENTRIES;
    }

    public static MultiLinkPanelLifecycle[] values() {
        return (MultiLinkPanelLifecycle[]) $VALUES.clone();
    }

    static {
        MultiLinkPanelLifecycle multiLinkPanelLifecycle = new MultiLinkPanelLifecycle("UNKONWN", 0);
        UNKONWN = multiLinkPanelLifecycle;
        MultiLinkPanelLifecycle multiLinkPanelLifecycle2 = new MultiLinkPanelLifecycle("SHOW", 1);
        SHOW = multiLinkPanelLifecycle2;
        MultiLinkPanelLifecycle multiLinkPanelLifecycle3 = new MultiLinkPanelLifecycle("HIDE", 2);
        HIDE = multiLinkPanelLifecycle3;
        MultiLinkPanelLifecycle multiLinkPanelLifecycle4 = new MultiLinkPanelLifecycle("UPDATE", 3);
        UPDATE = multiLinkPanelLifecycle4;
        MultiLinkPanelLifecycle[] multiLinkPanelLifecycleArr = {multiLinkPanelLifecycle, multiLinkPanelLifecycle2, multiLinkPanelLifecycle3, multiLinkPanelLifecycle4};
        $VALUES = multiLinkPanelLifecycleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(multiLinkPanelLifecycleArr);
    }

    public static MultiLinkPanelLifecycle valueOf(String str) {
        return (MultiLinkPanelLifecycle) Enum.valueOf(MultiLinkPanelLifecycle.class, str);
    }

    public MultiLinkPanelLifecycle(String str, int i) {
    }
}
