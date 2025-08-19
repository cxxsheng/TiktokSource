package com.bytedance.android.live.liveinteract.plantform.dynamicframe.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class StageItemId {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StageItemId[] $VALUES;
    public static final StageItemId Enlarge_STAGE;
    public static final StageItemId ORDER_SING_STAGE;
    public static final StageItemId SUB_TITLE_STAGE;
    public final String value;

    public static EnumEntries<StageItemId> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static StageItemId[] values() {
        return (StageItemId[]) $VALUES.clone();
    }

    static {
        StageItemId stageItemId = new StageItemId("ORDER_SING_STAGE", 0, "orderSingStage");
        ORDER_SING_STAGE = stageItemId;
        StageItemId stageItemId2 = new StageItemId("SUB_TITLE_STAGE", 1, "subtitleStage");
        SUB_TITLE_STAGE = stageItemId2;
        StageItemId stageItemId3 = new StageItemId("Enlarge_STAGE", 2, "enlargeStage");
        Enlarge_STAGE = stageItemId3;
        StageItemId[] stageItemIdArr = {stageItemId, stageItemId2, stageItemId3};
        $VALUES = stageItemIdArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stageItemIdArr);
    }

    public static StageItemId valueOf(String str) {
        return (StageItemId) Enum.valueOf(StageItemId.class, str);
    }

    public StageItemId(String str, int i, String str2) {
        this.value = str2;
    }
}
