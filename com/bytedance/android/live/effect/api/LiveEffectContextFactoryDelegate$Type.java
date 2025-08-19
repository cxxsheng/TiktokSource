package com.bytedance.android.live.effect.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class LiveEffectContextFactoryDelegate$Type implements ILiveEffectContextFactoryType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveEffectContextFactoryDelegate$Type[] $VALUES;
    public static final LiveEffectContextFactoryDelegate$Type DEFAULT;
    public static final LiveEffectContextFactoryDelegate$Type DIGIT_AVATAR;
    public static final LiveEffectContextFactoryDelegate$Type GIFT;
    public static final LiveEffectContextFactoryDelegate$Type LINK;
    public static final LiveEffectContextFactoryDelegate$Type VR;
    public final String dbName;
    public final String spName;

    public static EnumEntries<LiveEffectContextFactoryDelegate$Type> getEntries() {
        return $ENTRIES;
    }

    public final String getDbName() {
        return this.dbName;
    }

    public final String getSpName() {
        return this.spName;
    }

    public static LiveEffectContextFactoryDelegate$Type[] values() {
        return (LiveEffectContextFactoryDelegate$Type[]) $VALUES.clone();
    }

    static {
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = new LiveEffectContextFactoryDelegate$Type("DEFAULT", 0, "live_composer.db", null);
        DEFAULT = liveEffectContextFactoryDelegate$Type;
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type2 = new LiveEffectContextFactoryDelegate$Type("LINK", 1, "live_composer_link.db", "tt_live_sdk_effect_link");
        LINK = liveEffectContextFactoryDelegate$Type2;
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type3 = new LiveEffectContextFactoryDelegate$Type("GIFT", 2, "live_composer_gift.db", "ttlive_sdk_effect_gift");
        GIFT = liveEffectContextFactoryDelegate$Type3;
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type4 = new LiveEffectContextFactoryDelegate$Type("DIGIT_AVATAR", 3, "live_composer_digit_avatar.db", "ttlive_sdk_effect_digit_avatar");
        DIGIT_AVATAR = liveEffectContextFactoryDelegate$Type4;
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type5 = new LiveEffectContextFactoryDelegate$Type("VR", 4, "live_composer_vr.db", null);
        VR = liveEffectContextFactoryDelegate$Type5;
        LiveEffectContextFactoryDelegate$Type[] liveEffectContextFactoryDelegate$TypeArr = {liveEffectContextFactoryDelegate$Type, liveEffectContextFactoryDelegate$Type2, liveEffectContextFactoryDelegate$Type3, liveEffectContextFactoryDelegate$Type4, liveEffectContextFactoryDelegate$Type5};
        $VALUES = liveEffectContextFactoryDelegate$TypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveEffectContextFactoryDelegate$TypeArr);
    }

    public static LiveEffectContextFactoryDelegate$Type valueOf(String str) {
        return (LiveEffectContextFactoryDelegate$Type) Enum.valueOf(LiveEffectContextFactoryDelegate$Type.class, str);
    }

    public LiveEffectContextFactoryDelegate$Type(String str, int i, String str2, String str3) {
        this.dbName = str2;
        this.spName = str3;
    }
}
