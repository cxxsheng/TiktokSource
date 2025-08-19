package com.bytedance.android.blender.base.core.render;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes46.dex */
public final class LoadPattern {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadPattern[] $VALUES;
    public static final LoadPattern LOAD_AFTER_ALL_PREFETCH_END;
    public static final LoadPattern LOAD_AFTER_FIRST_PREFETCH_END;
    public static final LoadPattern LOAD_AFTER_TEMPLATE_BUNDLE;
    public static final LoadPattern LOAD_AFTER_TEMPLATE_BUNDLE_AND_BOTH_API_COMPLETE;
    public static final LoadPattern LOAD_BEFORE_PREFETCH_END;
    public static final LoadPattern LOAD_DIRECTLY;
    public final String value;

    public static EnumEntries<LoadPattern> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static LoadPattern[] values() {
        return (LoadPattern[]) $VALUES.clone();
    }

    static {
        LoadPattern loadPattern = new LoadPattern("LOAD_BEFORE_PREFETCH_END", 0, "0");
        LOAD_BEFORE_PREFETCH_END = loadPattern;
        LoadPattern loadPattern2 = new LoadPattern("LOAD_AFTER_ALL_PREFETCH_END", 1, ProfileManager.VERSION);
        LOAD_AFTER_ALL_PREFETCH_END = loadPattern2;
        LoadPattern loadPattern3 = new LoadPattern("LOAD_AFTER_FIRST_PREFETCH_END", 2, "2");
        LOAD_AFTER_FIRST_PREFETCH_END = loadPattern3;
        LoadPattern loadPattern4 = new LoadPattern("LOAD_AFTER_TEMPLATE_BUNDLE_AND_BOTH_API_COMPLETE", 3, "3");
        LOAD_AFTER_TEMPLATE_BUNDLE_AND_BOTH_API_COMPLETE = loadPattern4;
        LoadPattern loadPattern5 = new LoadPattern("LOAD_DIRECTLY", 4, "4");
        LOAD_DIRECTLY = loadPattern5;
        LoadPattern loadPattern6 = new LoadPattern("LOAD_AFTER_TEMPLATE_BUNDLE", 5, "5");
        LOAD_AFTER_TEMPLATE_BUNDLE = loadPattern6;
        LoadPattern[] loadPatternArr = {loadPattern, loadPattern2, loadPattern3, loadPattern4, loadPattern5, loadPattern6};
        $VALUES = loadPatternArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loadPatternArr);
    }

    public static LoadPattern valueOf(String str) {
        return (LoadPattern) Enum.valueOf(LoadPattern.class, str);
    }

    public LoadPattern(String str, int i, String str2) {
        this.value = str2;
    }
}
