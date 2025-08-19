package com.bytedance.android.live.liveinteract.linkcast;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class LinkScreenCastProfile {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LinkScreenCastProfile[] $VALUES;
    public static final LinkScreenCastProfile SCREEN_CAST_PROFILE_15FPS;
    public static final LinkScreenCastProfile SCREEN_CAST_PROFILE_30FPS;
    public static final LinkScreenCastProfile SCREEN_CAST_PROFILE_UNKNOWN;

    public static EnumEntries<LinkScreenCastProfile> getEntries() {
        return $ENTRIES;
    }

    public static LinkScreenCastProfile[] values() {
        return (LinkScreenCastProfile[]) $VALUES.clone();
    }

    static {
        LinkScreenCastProfile linkScreenCastProfile = new LinkScreenCastProfile("SCREEN_CAST_PROFILE_UNKNOWN", 0);
        SCREEN_CAST_PROFILE_UNKNOWN = linkScreenCastProfile;
        LinkScreenCastProfile linkScreenCastProfile2 = new LinkScreenCastProfile("SCREEN_CAST_PROFILE_15FPS", 1);
        SCREEN_CAST_PROFILE_15FPS = linkScreenCastProfile2;
        LinkScreenCastProfile linkScreenCastProfile3 = new LinkScreenCastProfile("SCREEN_CAST_PROFILE_30FPS", 2);
        SCREEN_CAST_PROFILE_30FPS = linkScreenCastProfile3;
        LinkScreenCastProfile[] linkScreenCastProfileArr = {linkScreenCastProfile, linkScreenCastProfile2, linkScreenCastProfile3};
        $VALUES = linkScreenCastProfileArr;
        $ENTRIES = EnumEntriesKt.enumEntries(linkScreenCastProfileArr);
    }

    public static LinkScreenCastProfile valueOf(String str) {
        return (LinkScreenCastProfile) Enum.valueOf(LinkScreenCastProfile.class, str);
    }

    public LinkScreenCastProfile(String str, int i) {
    }
}
