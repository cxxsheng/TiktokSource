package com.bytedance.android.live.openplatform.api.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class MountedMiniAppSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MountedMiniAppSource[] $VALUES;
    public static final MountedMiniAppSource ConnectionPanel;
    public static final MountedMiniAppSource ExplainCard;
    public static final MountedMiniAppSource ExplainCardButton;
    public static final MountedMiniAppSource ShelfPageCard;
    public static final MountedMiniAppSource ShelfPageCardActionButton;
    public static final MountedMiniAppSource ShelfPageLinkCast;
    public static final MountedMiniAppSource ShelfPageMicroApp;
    public static final MountedMiniAppSource ToolbarDirectMicroApp;

    public static EnumEntries<MountedMiniAppSource> getEntries() {
        return $ENTRIES;
    }

    public static MountedMiniAppSource[] values() {
        return (MountedMiniAppSource[]) $VALUES.clone();
    }

    static {
        MountedMiniAppSource mountedMiniAppSource = new MountedMiniAppSource("ConnectionPanel", 0);
        ConnectionPanel = mountedMiniAppSource;
        MountedMiniAppSource mountedMiniAppSource2 = new MountedMiniAppSource("ExplainCard", 1);
        ExplainCard = mountedMiniAppSource2;
        MountedMiniAppSource mountedMiniAppSource3 = new MountedMiniAppSource("ExplainCardButton", 2);
        ExplainCardButton = mountedMiniAppSource3;
        MountedMiniAppSource mountedMiniAppSource4 = new MountedMiniAppSource("ToolbarDirectMicroApp", 3);
        ToolbarDirectMicroApp = mountedMiniAppSource4;
        MountedMiniAppSource mountedMiniAppSource5 = new MountedMiniAppSource("ShelfPageMicroApp", 4);
        ShelfPageMicroApp = mountedMiniAppSource5;
        MountedMiniAppSource mountedMiniAppSource6 = new MountedMiniAppSource("ShelfPageCard", 5);
        ShelfPageCard = mountedMiniAppSource6;
        MountedMiniAppSource mountedMiniAppSource7 = new MountedMiniAppSource("ShelfPageCardActionButton", 6);
        ShelfPageCardActionButton = mountedMiniAppSource7;
        MountedMiniAppSource mountedMiniAppSource8 = new MountedMiniAppSource("ShelfPageLinkCast", 7);
        ShelfPageLinkCast = mountedMiniAppSource8;
        MountedMiniAppSource[] mountedMiniAppSourceArr = {mountedMiniAppSource, mountedMiniAppSource2, mountedMiniAppSource3, mountedMiniAppSource4, mountedMiniAppSource5, mountedMiniAppSource6, mountedMiniAppSource7, mountedMiniAppSource8};
        $VALUES = mountedMiniAppSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mountedMiniAppSourceArr);
    }

    public static MountedMiniAppSource valueOf(String str) {
        return (MountedMiniAppSource) Enum.valueOf(MountedMiniAppSource.class, str);
    }

    public MountedMiniAppSource(String str, int i) {
    }
}
