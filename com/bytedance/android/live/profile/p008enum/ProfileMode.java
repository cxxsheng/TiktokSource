package com.bytedance.android.live.profile.p008enum;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class ProfileMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ProfileMode[] $VALUES;
    public static final ProfileMode NEVER;
    public static final ProfileMode NONE;
    public static final ProfileMode USER_BEFORE;
    public static final ProfileMode USER_CURRENT;

    public static EnumEntries<ProfileMode> getEntries() {
        return $ENTRIES;
    }

    public static ProfileMode[] values() {
        return (ProfileMode[]) $VALUES.clone();
    }

    static {
        ProfileMode profileMode = new ProfileMode("NEVER", 0);
        NEVER = profileMode;
        ProfileMode profileMode2 = new ProfileMode("NONE", 1);
        NONE = profileMode2;
        ProfileMode profileMode3 = new ProfileMode("USER_BEFORE", 2);
        USER_BEFORE = profileMode3;
        ProfileMode profileMode4 = new ProfileMode("USER_CURRENT", 3);
        USER_CURRENT = profileMode4;
        ProfileMode[] profileModeArr = {profileMode, profileMode2, profileMode3, profileMode4};
        $VALUES = profileModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(profileModeArr);
    }

    public static ProfileMode valueOf(String str) {
        return (ProfileMode) Enum.valueOf(ProfileMode.class, str);
    }

    public ProfileMode(String str, int i) {
    }
}
