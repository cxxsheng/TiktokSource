package com.bytedance.android.ec.store.common.datachannel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ECShopStoreType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ECShopStoreType[] $VALUES;
    public static final ECShopStoreType STORE;
    public static final ECShopStoreType WINDOW;
    public final String des;
    public final String sceneId;

    public static EnumEntries<ECShopStoreType> getEntries() {
        return $ENTRIES;
    }

    public final String getDes() {
        return this.des;
    }

    public final String getSceneId() {
        return this.sceneId;
    }

    public static ECShopStoreType[] values() {
        return (ECShopStoreType[]) $VALUES.clone();
    }

    static {
        ECShopStoreType eCShopStoreType = new ECShopStoreType("STORE", 0, "shop", "1003");
        STORE = eCShopStoreType;
        ECShopStoreType eCShopStoreType2 = new ECShopStoreType("WINDOW", 1, "window", "1004");
        WINDOW = eCShopStoreType2;
        ECShopStoreType[] eCShopStoreTypeArr = {eCShopStoreType, eCShopStoreType2};
        $VALUES = eCShopStoreTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eCShopStoreTypeArr);
    }

    public static ECShopStoreType valueOf(String str) {
        return (ECShopStoreType) Enum.valueOf(ECShopStoreType.class, str);
    }

    public ECShopStoreType(String str, int i, String str2, String str3) {
        this.des = str2;
        this.sceneId = str3;
    }
}
