package com.bytedance.android.livesdk.chatroom.ui;

import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class AudienceResolutionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AudienceResolutionType[] $VALUES;
    public static final AudienceResolutionType auto;
    public static final AudienceResolutionType normal;

    public static EnumEntries<AudienceResolutionType> getEntries() {
        return $ENTRIES;
    }

    public static AudienceResolutionType[] values() {
        return (AudienceResolutionType[]) $VALUES.clone();
    }

    static {
        AudienceResolutionType audienceResolutionType = new AudienceResolutionType(LiveAudienceAvatarConfig.DEFAULT, 0);
        normal = audienceResolutionType;
        AudienceResolutionType audienceResolutionType2 = new AudienceResolutionType("auto", 1);
        auto = audienceResolutionType2;
        AudienceResolutionType[] audienceResolutionTypeArr = {audienceResolutionType, audienceResolutionType2};
        $VALUES = audienceResolutionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(audienceResolutionTypeArr);
    }

    public static AudienceResolutionType valueOf(String str) {
        return (AudienceResolutionType) Enum.valueOf(AudienceResolutionType.class, str);
    }

    public AudienceResolutionType(String str, int i) {
    }
}
