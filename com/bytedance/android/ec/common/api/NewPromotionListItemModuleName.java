package com.bytedance.android.ec.common.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class NewPromotionListItemModuleName {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NewPromotionListItemModuleName[] $VALUES;
    public static final NewPromotionListItemModuleName BOTTOM_AREA;
    public static final NewPromotionListItemModuleName EXPLAIN_PLAYBACK_OR_REQUEST_EXPLAIN_INFO;
    public static final NewPromotionListItemModuleName INFO_AREA;
    public final String moduleName;

    public static EnumEntries<NewPromotionListItemModuleName> getEntries() {
        return $ENTRIES;
    }

    public final String getModuleName() {
        return this.moduleName;
    }

    public static NewPromotionListItemModuleName[] values() {
        return (NewPromotionListItemModuleName[]) $VALUES.clone();
    }

    static {
        NewPromotionListItemModuleName newPromotionListItemModuleName = new NewPromotionListItemModuleName("INFO_AREA", 0, "InfoArea");
        INFO_AREA = newPromotionListItemModuleName;
        NewPromotionListItemModuleName newPromotionListItemModuleName2 = new NewPromotionListItemModuleName("BOTTOM_AREA", 1, "BottomArea");
        BOTTOM_AREA = newPromotionListItemModuleName2;
        NewPromotionListItemModuleName newPromotionListItemModuleName3 = new NewPromotionListItemModuleName("EXPLAIN_PLAYBACK_OR_REQUEST_EXPLAIN_INFO", 2, "ExplainPlaybackOrRequestExplainInfo");
        EXPLAIN_PLAYBACK_OR_REQUEST_EXPLAIN_INFO = newPromotionListItemModuleName3;
        NewPromotionListItemModuleName[] newPromotionListItemModuleNameArr = {newPromotionListItemModuleName, newPromotionListItemModuleName2, newPromotionListItemModuleName3};
        $VALUES = newPromotionListItemModuleNameArr;
        $ENTRIES = EnumEntriesKt.enumEntries(newPromotionListItemModuleNameArr);
    }

    public static NewPromotionListItemModuleName valueOf(String str) {
        return (NewPromotionListItemModuleName) Enum.valueOf(NewPromotionListItemModuleName.class, str);
    }

    public NewPromotionListItemModuleName(String str, int i, String str2) {
        this.moduleName = str2;
    }
}
