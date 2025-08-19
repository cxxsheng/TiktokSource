package com.bytedance.android.ec.hybrid.list.entity;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ECItemOperationType implements Serializable {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ECItemOperationType[] $VALUES;

    @SerializedName("2")
    public static final ECItemOperationType DELETE;

    @SerializedName(ProfileManager.VERSION)
    public static final ECItemOperationType INSERT;

    @SerializedName("5")
    public static final ECItemOperationType INSERT_AFTER_POSITION;

    @SerializedName("0")
    public static final ECItemOperationType NONE;

    @SerializedName("4")
    public static final ECItemOperationType PATH_UPDATE;

    @SerializedName("3")
    public static final ECItemOperationType UPDATE;
    public final int type;

    public static EnumEntries<ECItemOperationType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static ECItemOperationType[] values() {
        return (ECItemOperationType[]) $VALUES.clone();
    }

    static {
        ECItemOperationType eCItemOperationType = new ECItemOperationType("NONE", 0, 0);
        NONE = eCItemOperationType;
        ECItemOperationType eCItemOperationType2 = new ECItemOperationType("INSERT", 1, 1);
        INSERT = eCItemOperationType2;
        ECItemOperationType eCItemOperationType3 = new ECItemOperationType("DELETE", 2, 2);
        DELETE = eCItemOperationType3;
        ECItemOperationType eCItemOperationType4 = new ECItemOperationType("UPDATE", 3, 3);
        UPDATE = eCItemOperationType4;
        ECItemOperationType eCItemOperationType5 = new ECItemOperationType("PATH_UPDATE", 4, 4);
        PATH_UPDATE = eCItemOperationType5;
        ECItemOperationType eCItemOperationType6 = new ECItemOperationType("INSERT_AFTER_POSITION", 5, 5);
        INSERT_AFTER_POSITION = eCItemOperationType6;
        ECItemOperationType[] eCItemOperationTypeArr = {eCItemOperationType, eCItemOperationType2, eCItemOperationType3, eCItemOperationType4, eCItemOperationType5, eCItemOperationType6};
        $VALUES = eCItemOperationTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eCItemOperationTypeArr);
    }

    public static ECItemOperationType valueOf(String str) {
        return (ECItemOperationType) Enum.valueOf(ECItemOperationType.class, str);
    }

    public ECItemOperationType(String str, int i) {
        this(str, i, 0);
    }

    public ECItemOperationType(String str, int i, int i2) {
        this.type = i2;
    }
}
