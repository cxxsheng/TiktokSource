package com.bytedance.android.ec.hybrid.list.entity;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ECSectionOperationType implements Serializable {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ECSectionOperationType[] $VALUES;

    @SerializedName("3")
    public static final ECSectionOperationType APPEND_ITEM;

    @SerializedName("2")
    public static final ECSectionOperationType DELETE_SECTION;

    @SerializedName(ProfileManager.VERSION)
    public static final ECSectionOperationType INSERT_SECTION;

    @SerializedName("0")
    public static final ECSectionOperationType NONE;
    public final int type;

    public static EnumEntries<ECSectionOperationType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static ECSectionOperationType[] values() {
        return (ECSectionOperationType[]) $VALUES.clone();
    }

    static {
        ECSectionOperationType eCSectionOperationType = new ECSectionOperationType("NONE", 0, 0);
        NONE = eCSectionOperationType;
        ECSectionOperationType eCSectionOperationType2 = new ECSectionOperationType("INSERT_SECTION", 1, 1);
        INSERT_SECTION = eCSectionOperationType2;
        ECSectionOperationType eCSectionOperationType3 = new ECSectionOperationType("DELETE_SECTION", 2, 2);
        DELETE_SECTION = eCSectionOperationType3;
        ECSectionOperationType eCSectionOperationType4 = new ECSectionOperationType("APPEND_ITEM", 3, 3);
        APPEND_ITEM = eCSectionOperationType4;
        ECSectionOperationType[] eCSectionOperationTypeArr = {eCSectionOperationType, eCSectionOperationType2, eCSectionOperationType3, eCSectionOperationType4};
        $VALUES = eCSectionOperationTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eCSectionOperationTypeArr);
    }

    public static ECSectionOperationType valueOf(String str) {
        return (ECSectionOperationType) Enum.valueOf(ECSectionOperationType.class, str);
    }

    public ECSectionOperationType(String str, int i) {
        this(str, i, 0);
    }

    public ECSectionOperationType(String str, int i, int i2) {
        this.type = i2;
    }
}
