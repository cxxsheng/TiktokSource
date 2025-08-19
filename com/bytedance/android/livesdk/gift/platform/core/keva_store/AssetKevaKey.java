package com.bytedance.android.livesdk.gift.platform.core.keva_store;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AssetKevaKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AssetKevaKey[] $VALUES;
    public static final AssetKevaKey RESOURCE_DELETE_WHITE_LIST;
    public static final AssetKevaKey RESOURCE_DOWNLOAD_BLACK_LIST;
    public static final AssetKevaKey RESOURCE_LRU_MD5_CACHE;
    public static final AssetKevaKey RESOURCE_USED_INFORMATION_RECORD;
    public final String key;

    public static EnumEntries<AssetKevaKey> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public static AssetKevaKey[] values() {
        return (AssetKevaKey[]) $VALUES.clone();
    }

    static {
        AssetKevaKey assetKevaKey = new AssetKevaKey("RESOURCE_DELETE_WHITE_LIST", 0, "live_asset_delete_white_list");
        RESOURCE_DELETE_WHITE_LIST = assetKevaKey;
        AssetKevaKey assetKevaKey2 = new AssetKevaKey("RESOURCE_DOWNLOAD_BLACK_LIST", 1, "live_asset_download_black_list");
        RESOURCE_DOWNLOAD_BLACK_LIST = assetKevaKey2;
        AssetKevaKey assetKevaKey3 = new AssetKevaKey("RESOURCE_USED_INFORMATION_RECORD", 2, "live_asset_used_information_record");
        RESOURCE_USED_INFORMATION_RECORD = assetKevaKey3;
        AssetKevaKey assetKevaKey4 = new AssetKevaKey("RESOURCE_LRU_MD5_CACHE", 3, "live_asset_lru_md5_cache");
        RESOURCE_LRU_MD5_CACHE = assetKevaKey4;
        AssetKevaKey[] assetKevaKeyArr = {assetKevaKey, assetKevaKey2, assetKevaKey3, assetKevaKey4};
        $VALUES = assetKevaKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(assetKevaKeyArr);
    }

    public static AssetKevaKey valueOf(String str) {
        return (AssetKevaKey) Enum.valueOf(AssetKevaKey.class, str);
    }

    public AssetKevaKey(String str, int i, String str2) {
        this.key = str2;
    }
}
