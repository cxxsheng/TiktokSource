package com.bytedance.android.live.effect.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class LiveEffectContextFactoryType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveEffectContextFactoryType[] $VALUES;
    public static final LiveEffectContextFactoryType DEFAULT;
    public static final LiveEffectContextFactoryType DIGIT_AVATAR;
    public static final LiveEffectContextFactoryType GIFT;
    public static final LiveEffectContextFactoryType LINK;
    public static final LiveEffectContextFactoryType VR;
    public final String dbName;
    public final String spName;

    public static EnumEntries<LiveEffectContextFactoryType> getEntries() {
        return $ENTRIES;
    }

    public final String getDbName() {
        return this.dbName;
    }

    public final String getSpName() {
        return this.spName;
    }

    public static LiveEffectContextFactoryType[] values() {
        return (LiveEffectContextFactoryType[]) $VALUES.clone();
    }

    static {
        LiveEffectContextFactoryType liveEffectContextFactoryType = new LiveEffectContextFactoryType("DEFAULT", 0, "live_composer.db", null);
        DEFAULT = liveEffectContextFactoryType;
        LiveEffectContextFactoryType liveEffectContextFactoryType2 = new LiveEffectContextFactoryType("LINK", 1, "live_composer_link.db", "tt_live_sdk_effect_link");
        LINK = liveEffectContextFactoryType2;
        LiveEffectContextFactoryType liveEffectContextFactoryType3 = new LiveEffectContextFactoryType("GIFT", 2, "live_composer_gift.db", "ttlive_sdk_effect_gift");
        GIFT = liveEffectContextFactoryType3;
        LiveEffectContextFactoryType liveEffectContextFactoryType4 = new LiveEffectContextFactoryType("DIGIT_AVATAR", 3, "live_composer_digit_avatar.db", "ttlive_sdk_effect_digit_avatar");
        DIGIT_AVATAR = liveEffectContextFactoryType4;
        LiveEffectContextFactoryType liveEffectContextFactoryType5 = new LiveEffectContextFactoryType("VR", 4, "live_composer_vr.db", null);
        VR = liveEffectContextFactoryType5;
        LiveEffectContextFactoryType[] liveEffectContextFactoryTypeArr = {liveEffectContextFactoryType, liveEffectContextFactoryType2, liveEffectContextFactoryType3, liveEffectContextFactoryType4, liveEffectContextFactoryType5};
        $VALUES = liveEffectContextFactoryTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveEffectContextFactoryTypeArr);
    }

    public static LiveEffectContextFactoryType valueOf(String str) {
        return (LiveEffectContextFactoryType) Enum.valueOf(LiveEffectContextFactoryType.class, str);
    }

    public LiveEffectContextFactoryType(String str, int i, String str2, String str3) {
        this.dbName = str2;
        this.spName = str3;
    }
}
