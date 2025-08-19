package com.bytedance.android.live.revlink.impl.pk.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ToolBarPic {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ToolBarPic[] $VALUES;
    public static final ToolBarPic NONE;
    public static final ToolBarPic PK_CLOSE_BROADCAST;
    public static final ToolBarPic PK_CLOSE_BROADCAST_OLD;

    public static EnumEntries<ToolBarPic> getEntries() {
        return $ENTRIES;
    }

    public static ToolBarPic[] values() {
        return (ToolBarPic[]) $VALUES.clone();
    }

    static {
        ToolBarPic toolBarPic = new ToolBarPic("NONE", 0);
        NONE = toolBarPic;
        ToolBarPic toolBarPic2 = new ToolBarPic("PK_CLOSE_BROADCAST_OLD", 1);
        PK_CLOSE_BROADCAST_OLD = toolBarPic2;
        ToolBarPic toolBarPic3 = new ToolBarPic("PK_CLOSE_BROADCAST", 2);
        PK_CLOSE_BROADCAST = toolBarPic3;
        ToolBarPic[] toolBarPicArr = {toolBarPic, toolBarPic2, toolBarPic3};
        $VALUES = toolBarPicArr;
        $ENTRIES = EnumEntriesKt.enumEntries(toolBarPicArr);
    }

    public static ToolBarPic valueOf(String str) {
        return (ToolBarPic) Enum.valueOf(ToolBarPic.class, str);
    }

    public ToolBarPic(String str, int i) {
    }
}
