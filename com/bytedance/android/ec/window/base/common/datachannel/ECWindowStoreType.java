package com.bytedance.android.ec.window.base.common.datachannel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ECWindowStoreType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ECWindowStoreType[] $VALUES;
    public static final ECWindowStoreType STORE;
    public static final ECWindowStoreType WINDOW;
    public final String des;
    public final String sceneId;

    public static EnumEntries<ECWindowStoreType> getEntries() {
        return $ENTRIES;
    }

    public final String getDes() {
        return this.des;
    }

    public final String getSceneId() {
        return this.sceneId;
    }

    public static ECWindowStoreType[] values() {
        return (ECWindowStoreType[]) $VALUES.clone();
    }

    static {
        ECWindowStoreType eCWindowStoreType = new ECWindowStoreType("STORE", 0, "shop", "1003");
        STORE = eCWindowStoreType;
        ECWindowStoreType eCWindowStoreType2 = new ECWindowStoreType("WINDOW", 1, "window", "1004");
        WINDOW = eCWindowStoreType2;
        ECWindowStoreType[] eCWindowStoreTypeArr = {eCWindowStoreType, eCWindowStoreType2};
        $VALUES = eCWindowStoreTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eCWindowStoreTypeArr);
    }

    public static ECWindowStoreType valueOf(String str) {
        return (ECWindowStoreType) Enum.valueOf(ECWindowStoreType.class, str);
    }

    public ECWindowStoreType(String str, int i, String str2, String str3) {
        this.des = str2;
        this.sceneId = str3;
    }
}
