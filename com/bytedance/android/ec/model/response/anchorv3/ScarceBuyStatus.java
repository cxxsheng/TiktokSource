package com.bytedance.android.ec.model.response.anchorv3;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class ScarceBuyStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScarceBuyStatus[] $VALUES;
    public final int status;
    public static final ScarceBuyStatus NOT_INVOLVED = new ScarceBuyStatus("NOT_INVOLVED", 0, 1);
    public static final ScarceBuyStatus TASK_ONGOING = new ScarceBuyStatus("TASK_ONGOING", 1, 2);
    public static final ScarceBuyStatus TASK_FINISHED = new ScarceBuyStatus("TASK_FINISHED", 2, 3);
    public static final ScarceBuyStatus LOTTERY_WON = new ScarceBuyStatus("LOTTERY_WON", 3, 4);
    public static final ScarceBuyStatus NON_REMAINING_QUALIFICATION = new ScarceBuyStatus("NON_REMAINING_QUALIFICATION", 4, 5);
    public static final ScarceBuyStatus NOT_QUALIFIED = new ScarceBuyStatus("NOT_QUALIFIED", 5, 6);

    public static final /* synthetic */ ScarceBuyStatus[] $values() {
        return new ScarceBuyStatus[]{NOT_INVOLVED, TASK_ONGOING, TASK_FINISHED, LOTTERY_WON, NON_REMAINING_QUALIFICATION, NOT_QUALIFIED};
    }

    public static EnumEntries<ScarceBuyStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static ScarceBuyStatus[] values() {
        return (ScarceBuyStatus[]) $VALUES.clone();
    }

    static {
        ScarceBuyStatus[] scarceBuyStatusArr$values = $values();
        $VALUES = scarceBuyStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(scarceBuyStatusArr$values);
    }

    public static ScarceBuyStatus valueOf(String str) {
        return (ScarceBuyStatus) Enum.valueOf(ScarceBuyStatus.class, str);
    }

    public ScarceBuyStatus(String str, int i, int i2) {
        this.status = i2;
    }
}
