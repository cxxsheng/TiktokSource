package com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class LayerBackgroundStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LayerBackgroundStatus[] $VALUES;
    public static final LayerBackgroundStatus Audio;
    public static final LayerBackgroundStatus Leave;
    public static final LayerBackgroundStatus Normal;

    public static EnumEntries<LayerBackgroundStatus> getEntries() {
        return $ENTRIES;
    }

    public static LayerBackgroundStatus[] values() {
        return (LayerBackgroundStatus[]) $VALUES.clone();
    }

    static {
        LayerBackgroundStatus layerBackgroundStatus = new LayerBackgroundStatus("Normal", 0);
        Normal = layerBackgroundStatus;
        LayerBackgroundStatus layerBackgroundStatus2 = new LayerBackgroundStatus("Audio", 1);
        Audio = layerBackgroundStatus2;
        LayerBackgroundStatus layerBackgroundStatus3 = new LayerBackgroundStatus("Leave", 2);
        Leave = layerBackgroundStatus3;
        LayerBackgroundStatus[] layerBackgroundStatusArr = {layerBackgroundStatus, layerBackgroundStatus2, layerBackgroundStatus3};
        $VALUES = layerBackgroundStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(layerBackgroundStatusArr);
    }

    public static LayerBackgroundStatus valueOf(String str) {
        return (LayerBackgroundStatus) Enum.valueOf(LayerBackgroundStatus.class, str);
    }

    public LayerBackgroundStatus(String str, int i) {
    }
}
