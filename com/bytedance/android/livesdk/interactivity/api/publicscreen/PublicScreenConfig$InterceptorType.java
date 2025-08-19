package com.bytedance.android.livesdk.interactivity.api.publicscreen;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class PublicScreenConfig$InterceptorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PublicScreenConfig$InterceptorType[] $VALUES;
    public static final PublicScreenConfig$InterceptorType MentionChat;

    public static EnumEntries<PublicScreenConfig$InterceptorType> getEntries() {
        return $ENTRIES;
    }

    public static PublicScreenConfig$InterceptorType[] values() {
        return (PublicScreenConfig$InterceptorType[]) $VALUES.clone();
    }

    static {
        PublicScreenConfig$InterceptorType publicScreenConfig$InterceptorType = new PublicScreenConfig$InterceptorType();
        MentionChat = publicScreenConfig$InterceptorType;
        PublicScreenConfig$InterceptorType[] publicScreenConfig$InterceptorTypeArr = {publicScreenConfig$InterceptorType};
        $VALUES = publicScreenConfig$InterceptorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(publicScreenConfig$InterceptorTypeArr);
    }

    public static PublicScreenConfig$InterceptorType valueOf(String str) {
        return (PublicScreenConfig$InterceptorType) Enum.valueOf(PublicScreenConfig$InterceptorType.class, str);
    }
}
