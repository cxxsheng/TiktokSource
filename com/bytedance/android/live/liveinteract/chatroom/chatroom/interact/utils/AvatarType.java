package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class AvatarType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AvatarType[] $VALUES;
    public static final AvatarType AVATAR_LARGE;
    public static final AvatarType AVATAR_MEDIUM;
    public static final AvatarType AVATAR_THUMB;
    public final int value;

    public static EnumEntries<AvatarType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AvatarType[] values() {
        return (AvatarType[]) $VALUES.clone();
    }

    static {
        AvatarType avatarType = new AvatarType("AVATAR_THUMB", 0, 1);
        AVATAR_THUMB = avatarType;
        AvatarType avatarType2 = new AvatarType("AVATAR_MEDIUM", 1, 2);
        AVATAR_MEDIUM = avatarType2;
        AvatarType avatarType3 = new AvatarType("AVATAR_LARGE", 2, 3);
        AVATAR_LARGE = avatarType3;
        AvatarType[] avatarTypeArr = {avatarType, avatarType2, avatarType3};
        $VALUES = avatarTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(avatarTypeArr);
    }

    public static AvatarType valueOf(String str) {
        return (AvatarType) Enum.valueOf(AvatarType.class, str);
    }

    public AvatarType(String str, int i, int i2) {
        this.value = i2;
    }
}
