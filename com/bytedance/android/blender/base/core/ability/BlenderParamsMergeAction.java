package com.bytedance.android.blender.base.core.ability;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class BlenderParamsMergeAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BlenderParamsMergeAction[] $VALUES;
    public static final BlenderParamsMergeAction APPEND;
    public static final BlenderParamsMergeAction DELETE;
    public static final BlenderParamsMergeAction REPLACE;
    public final String value;

    public static EnumEntries<BlenderParamsMergeAction> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static BlenderParamsMergeAction[] values() {
        return (BlenderParamsMergeAction[]) $VALUES.clone();
    }

    static {
        BlenderParamsMergeAction blenderParamsMergeAction = new BlenderParamsMergeAction("DELETE", 0, "delete");
        DELETE = blenderParamsMergeAction;
        BlenderParamsMergeAction blenderParamsMergeAction2 = new BlenderParamsMergeAction("APPEND", 1, "append");
        APPEND = blenderParamsMergeAction2;
        BlenderParamsMergeAction blenderParamsMergeAction3 = new BlenderParamsMergeAction("REPLACE", 2, "replace");
        REPLACE = blenderParamsMergeAction3;
        BlenderParamsMergeAction[] blenderParamsMergeActionArr = {blenderParamsMergeAction, blenderParamsMergeAction2, blenderParamsMergeAction3};
        $VALUES = blenderParamsMergeActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(blenderParamsMergeActionArr);
    }

    public static BlenderParamsMergeAction valueOf(String str) {
        return (BlenderParamsMergeAction) Enum.valueOf(BlenderParamsMergeAction.class, str);
    }

    public BlenderParamsMergeAction(String str, int i, String str2) {
        this.value = str2;
    }
}
