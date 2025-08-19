package com.bytedance.android.livesdk.comp;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class EnumComponent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EnumComponent[] $VALUES;
    public static final EnumComponent PREVIEW_ANCHOR_COVER;
    public static final EnumComponent PREVIEW_ANCHOR_LOCATION;
    public static final EnumComponent PREVIEW_ANCHOR_TITLE;
    public static final EnumComponent PREVIEW_ANCHOR_VISIBLE_SCOPE;
    public static final EnumComponent PREVIEW_START_LIVE_BUTTON;
    public static final EnumComponent PREVIEW_START_LIVE_CATEGORY;
    public static final EnumComponent PREVIEW_START_LIVE_CATEGORY_GAME;
    public static final EnumComponent PREVIEW_TOP_INFO_AREA;
    public static final EnumComponent PREVIEW_TOP_TYPE_COMPANION;
    public static final EnumComponent PREVIEW_TOP_TYPE_TAB;
    public static final EnumComponent PREVIEW_VIP_IM;
    public static final EnumComponent PREVIEW_VIP_IM_COMPANION;
    public final String key;

    public static EnumEntries<EnumComponent> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public static EnumComponent[] values() {
        return (EnumComponent[]) $VALUES.clone();
    }

    static {
        EnumComponent enumComponent = new EnumComponent("PREVIEW_TOP_TYPE_TAB", 0, "preview_type_tab");
        PREVIEW_TOP_TYPE_TAB = enumComponent;
        EnumComponent enumComponent2 = new EnumComponent("PREVIEW_TOP_TYPE_COMPANION", 1, "preview_type_tab_companion");
        PREVIEW_TOP_TYPE_COMPANION = enumComponent2;
        EnumComponent enumComponent3 = new EnumComponent("PREVIEW_VIP_IM", 2, "preview_vip_im");
        PREVIEW_VIP_IM = enumComponent3;
        EnumComponent enumComponent4 = new EnumComponent("PREVIEW_VIP_IM_COMPANION", 3, "preview_vip_im_companion");
        PREVIEW_VIP_IM_COMPANION = enumComponent4;
        EnumComponent enumComponent5 = new EnumComponent("PREVIEW_TOP_INFO_AREA", 4, "preview_top_info_area");
        PREVIEW_TOP_INFO_AREA = enumComponent5;
        EnumComponent enumComponent6 = new EnumComponent("PREVIEW_ANCHOR_COVER", 5, "preview_anchor_cover");
        PREVIEW_ANCHOR_COVER = enumComponent6;
        EnumComponent enumComponent7 = new EnumComponent("PREVIEW_ANCHOR_TITLE", 6, "preview_anchor_title");
        PREVIEW_ANCHOR_TITLE = enumComponent7;
        EnumComponent enumComponent8 = new EnumComponent("PREVIEW_ANCHOR_VISIBLE_SCOPE", 7, "preview_anchor_visible_scope");
        PREVIEW_ANCHOR_VISIBLE_SCOPE = enumComponent8;
        EnumComponent enumComponent9 = new EnumComponent("PREVIEW_ANCHOR_LOCATION", 8, "preview_anchor_location");
        PREVIEW_ANCHOR_LOCATION = enumComponent9;
        EnumComponent enumComponent10 = new EnumComponent("PREVIEW_START_LIVE_CATEGORY", 9, "preview_start_live_category");
        PREVIEW_START_LIVE_CATEGORY = enumComponent10;
        EnumComponent enumComponent11 = new EnumComponent("PREVIEW_START_LIVE_CATEGORY_GAME", 10, "preview_start_live_category_game");
        PREVIEW_START_LIVE_CATEGORY_GAME = enumComponent11;
        EnumComponent enumComponent12 = new EnumComponent("PREVIEW_START_LIVE_BUTTON", 11, "preview_start_live_button");
        PREVIEW_START_LIVE_BUTTON = enumComponent12;
        EnumComponent[] enumComponentArr = {enumComponent, enumComponent2, enumComponent3, enumComponent4, enumComponent5, enumComponent6, enumComponent7, enumComponent8, enumComponent9, enumComponent10, enumComponent11, enumComponent12};
        $VALUES = enumComponentArr;
        $ENTRIES = EnumEntriesKt.enumEntries(enumComponentArr);
    }

    public static EnumComponent valueOf(String str) {
        return (EnumComponent) Enum.valueOf(EnumComponent.class, str);
    }

    public EnumComponent(String str, int i, String str2) {
        this.key = str2;
    }
}
