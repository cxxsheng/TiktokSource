package com.bytedance.android.ec.model.response;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActionType[] $VALUES;

    @SerializedName(ProfileManager.VERSION)
    public static final ActionType Biz;

    @SerializedName("3")
    public static final ActionType Dialog;

    @SerializedName("2")
    public static final ActionType DynamicRegion;

    @SerializedName("4")
    public static final ActionType Jump;

    @SerializedName("0")
    public static final ActionType NONE;

    public static EnumEntries<ActionType> getEntries() {
        return $ENTRIES;
    }

    public static ActionType[] values() {
        return (ActionType[]) $VALUES.clone();
    }

    static {
        ActionType actionType = new ActionType("NONE", 0);
        NONE = actionType;
        ActionType actionType2 = new ActionType("Biz", 1);
        Biz = actionType2;
        ActionType actionType3 = new ActionType("DynamicRegion", 2);
        DynamicRegion = actionType3;
        ActionType actionType4 = new ActionType("Dialog", 3);
        Dialog = actionType4;
        ActionType actionType5 = new ActionType("Jump", 4);
        Jump = actionType5;
        ActionType[] actionTypeArr = {actionType, actionType2, actionType3, actionType4, actionType5};
        $VALUES = actionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(actionTypeArr);
    }

    public static ActionType valueOf(String str) {
        return (ActionType) Enum.valueOf(ActionType.class, str);
    }

    public ActionType(String str, int i) {
    }
}
