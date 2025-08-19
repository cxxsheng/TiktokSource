package com.bytedance.android.live.revenue.platform.network.api.dsl;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ContentType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ContentType[] $VALUES;
    public static final ContentType APPLICATION_JSON;
    public static final ContentType FORM_URL_ENCODED;

    public static EnumEntries<ContentType> getEntries() {
        return $ENTRIES;
    }

    public static ContentType[] values() {
        return (ContentType[]) $VALUES.clone();
    }

    static {
        ContentType contentType = new ContentType("APPLICATION_JSON", 0);
        APPLICATION_JSON = contentType;
        ContentType contentType2 = new ContentType("FORM_URL_ENCODED", 1);
        FORM_URL_ENCODED = contentType2;
        ContentType[] contentTypeArr = {contentType, contentType2};
        $VALUES = contentTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(contentTypeArr);
    }

    public static ContentType valueOf(String str) {
        return (ContentType) Enum.valueOf(ContentType.class, str);
    }

    public ContentType(String str, int i) {
    }
}
