package com.bytedance.android.live.effect.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class RenderTriggerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RenderTriggerType[] $VALUES;
    public static final RenderTriggerType Recover;
    public static final RenderTriggerType SelectByOthers;
    public static final RenderTriggerType SelectByUser;
    public static final RenderTriggerType UnSelectByOthers;
    public static final RenderTriggerType UnSelectByUser;
    public final int code;

    public static EnumEntries<RenderTriggerType> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static RenderTriggerType[] values() {
        return (RenderTriggerType[]) $VALUES.clone();
    }

    static {
        RenderTriggerType renderTriggerType = new RenderTriggerType("SelectByUser", 0, 0);
        SelectByUser = renderTriggerType;
        RenderTriggerType renderTriggerType2 = new RenderTriggerType("UnSelectByUser", 1, 1);
        UnSelectByUser = renderTriggerType2;
        RenderTriggerType renderTriggerType3 = new RenderTriggerType("SelectByOthers", 2, 2);
        SelectByOthers = renderTriggerType3;
        RenderTriggerType renderTriggerType4 = new RenderTriggerType("UnSelectByOthers", 3, 3);
        UnSelectByOthers = renderTriggerType4;
        RenderTriggerType renderTriggerType5 = new RenderTriggerType("Recover", 4, 4);
        Recover = renderTriggerType5;
        RenderTriggerType[] renderTriggerTypeArr = {renderTriggerType, renderTriggerType2, renderTriggerType3, renderTriggerType4, renderTriggerType5};
        $VALUES = renderTriggerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(renderTriggerTypeArr);
    }

    public static RenderTriggerType valueOf(String str) {
        return (RenderTriggerType) Enum.valueOf(RenderTriggerType.class, str);
    }

    public RenderTriggerType(String str, int i, int i2) {
        this.code = i2;
    }
}
