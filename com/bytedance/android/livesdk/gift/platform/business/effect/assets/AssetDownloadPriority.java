package com.bytedance.android.livesdk.gift.platform.business.effect.assets;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class AssetDownloadPriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AssetDownloadPriority[] $VALUES;
    public static final AssetDownloadPriority ANCHOR_MOCK;
    public static final AssetDownloadPriority JSB_PLAY;
    public static final AssetDownloadPriority LOCAL;
    public static final AssetDownloadPriority NORMAL;
    public static final AssetDownloadPriority OPEN_DIY_PAGE;
    public static final AssetDownloadPriority OTHER_SEND;
    public final int priority;

    public static EnumEntries<AssetDownloadPriority> getEntries() {
        return $ENTRIES;
    }

    public final int getPriority() {
        return this.priority;
    }

    public static AssetDownloadPriority[] values() {
        return (AssetDownloadPriority[]) $VALUES.clone();
    }

    static {
        AssetDownloadPriority assetDownloadPriority = new AssetDownloadPriority("NORMAL", 0, 1);
        NORMAL = assetDownloadPriority;
        AssetDownloadPriority assetDownloadPriority2 = new AssetDownloadPriority("OTHER_SEND", 1, 2);
        OTHER_SEND = assetDownloadPriority2;
        AssetDownloadPriority assetDownloadPriority3 = new AssetDownloadPriority("JSB_PLAY", 2, 3);
        JSB_PLAY = assetDownloadPriority3;
        AssetDownloadPriority assetDownloadPriority4 = new AssetDownloadPriority("LOCAL", 3, 4);
        LOCAL = assetDownloadPriority4;
        AssetDownloadPriority assetDownloadPriority5 = new AssetDownloadPriority("OPEN_DIY_PAGE", 4, 5);
        OPEN_DIY_PAGE = assetDownloadPriority5;
        AssetDownloadPriority assetDownloadPriority6 = new AssetDownloadPriority("ANCHOR_MOCK", 5, 100);
        ANCHOR_MOCK = assetDownloadPriority6;
        AssetDownloadPriority[] assetDownloadPriorityArr = {assetDownloadPriority, assetDownloadPriority2, assetDownloadPriority3, assetDownloadPriority4, assetDownloadPriority5, assetDownloadPriority6};
        $VALUES = assetDownloadPriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(assetDownloadPriorityArr);
    }

    public static AssetDownloadPriority valueOf(String str) {
        return (AssetDownloadPriority) Enum.valueOf(AssetDownloadPriority.class, str);
    }

    public AssetDownloadPriority(String str, int i, int i2) {
        this.priority = i2;
    }
}
