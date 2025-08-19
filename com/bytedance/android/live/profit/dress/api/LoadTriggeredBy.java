package com.bytedance.android.live.profit.dress.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class LoadTriggeredBy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadTriggeredBy[] $VALUES;
    public static final LoadTriggeredBy EnterRoom;
    public static final LoadTriggeredBy Getting;
    public static final LoadTriggeredBy Message;
    public static final LoadTriggeredBy Other;
    public final int value;

    public static EnumEntries<LoadTriggeredBy> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static LoadTriggeredBy[] values() {
        return (LoadTriggeredBy[]) $VALUES.clone();
    }

    static {
        LoadTriggeredBy loadTriggeredBy = new LoadTriggeredBy("EnterRoom", 0, 0);
        EnterRoom = loadTriggeredBy;
        LoadTriggeredBy loadTriggeredBy2 = new LoadTriggeredBy("Message", 1, 1);
        Message = loadTriggeredBy2;
        LoadTriggeredBy loadTriggeredBy3 = new LoadTriggeredBy("Getting", 2, 2);
        Getting = loadTriggeredBy3;
        LoadTriggeredBy loadTriggeredBy4 = new LoadTriggeredBy("Other", 3, -1);
        Other = loadTriggeredBy4;
        LoadTriggeredBy[] loadTriggeredByArr = {loadTriggeredBy, loadTriggeredBy2, loadTriggeredBy3, loadTriggeredBy4};
        $VALUES = loadTriggeredByArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loadTriggeredByArr);
    }

    public static LoadTriggeredBy valueOf(String str) {
        return (LoadTriggeredBy) Enum.valueOf(LoadTriggeredBy.class, str);
    }

    public LoadTriggeredBy(String str, int i, int i2) {
        this.value = i2;
    }
}
