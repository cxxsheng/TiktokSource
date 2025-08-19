package com.bytedance.android.live.liveinteract.interactivesong.logger;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class OpenSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OpenSource[] $VALUES;
    public static final OpenSource CONVENIENT_PAGE;
    public static final OpenSource INTERACTION_BUTTON;
    public final String value;

    public static EnumEntries<OpenSource> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static OpenSource[] values() {
        return (OpenSource[]) $VALUES.clone();
    }

    static {
        OpenSource openSource = new OpenSource("CONVENIENT_PAGE", 0, "convenient_page");
        CONVENIENT_PAGE = openSource;
        OpenSource openSource2 = new OpenSource("INTERACTION_BUTTON", 1, "interaction_button");
        INTERACTION_BUTTON = openSource2;
        OpenSource[] openSourceArr = {openSource, openSource2};
        $VALUES = openSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(openSourceArr);
    }

    public static OpenSource valueOf(String str) {
        return (OpenSource) Enum.valueOf(OpenSource.class, str);
    }

    public OpenSource(String str, int i, String str2) {
        this.value = str2;
    }
}
