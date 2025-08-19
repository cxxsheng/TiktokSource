package com.bytedance.android.live.openplatform.api.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class MountedMiniGameSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MountedMiniGameSource[] $VALUES;
    public static final MountedMiniGameSource Detail;
    public static final MountedMiniGameSource ExplainCard;
    public static final MountedMiniGameSource GameLiveBtn;
    public static final MountedMiniGameSource InteractPanel;
    public static final MountedMiniGameSource LiveRoomBussiness;
    public static final MountedMiniGameSource Lottery;
    public static final MountedMiniGameSource Toolbar;

    public static EnumEntries<MountedMiniGameSource> getEntries() {
        return $ENTRIES;
    }

    public static MountedMiniGameSource[] values() {
        return (MountedMiniGameSource[]) $VALUES.clone();
    }

    static {
        MountedMiniGameSource mountedMiniGameSource = new MountedMiniGameSource("Toolbar", 0);
        Toolbar = mountedMiniGameSource;
        MountedMiniGameSource mountedMiniGameSource2 = new MountedMiniGameSource("ExplainCard", 1);
        ExplainCard = mountedMiniGameSource2;
        MountedMiniGameSource mountedMiniGameSource3 = new MountedMiniGameSource("Detail", 2);
        Detail = mountedMiniGameSource3;
        MountedMiniGameSource mountedMiniGameSource4 = new MountedMiniGameSource("GameLiveBtn", 3);
        GameLiveBtn = mountedMiniGameSource4;
        MountedMiniGameSource mountedMiniGameSource5 = new MountedMiniGameSource("Lottery", 4);
        Lottery = mountedMiniGameSource5;
        MountedMiniGameSource mountedMiniGameSource6 = new MountedMiniGameSource("InteractPanel", 5);
        InteractPanel = mountedMiniGameSource6;
        MountedMiniGameSource mountedMiniGameSource7 = new MountedMiniGameSource("LiveRoomBussiness", 6);
        LiveRoomBussiness = mountedMiniGameSource7;
        MountedMiniGameSource[] mountedMiniGameSourceArr = {mountedMiniGameSource, mountedMiniGameSource2, mountedMiniGameSource3, mountedMiniGameSource4, mountedMiniGameSource5, mountedMiniGameSource6, mountedMiniGameSource7};
        $VALUES = mountedMiniGameSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mountedMiniGameSourceArr);
    }

    public static MountedMiniGameSource valueOf(String str) {
        return (MountedMiniGameSource) Enum.valueOf(MountedMiniGameSource.class, str);
    }

    public MountedMiniGameSource(String str, int i) {
    }
}
