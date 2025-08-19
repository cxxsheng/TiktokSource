package com.bytedance.android.ec.store.repository.vo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class TagListScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TagListScene[] $VALUES;
    public static final TagListScene SHOP_HEADER_SECOND_LINE_TAG_LIST;
    public static final TagListScene SHOP_HEADRE_FIRST_LINE_TAG_LIST;
    public final String scene;

    public static EnumEntries<TagListScene> getEntries() {
        return $ENTRIES;
    }

    public final String getScene() {
        return this.scene;
    }

    public static TagListScene[] values() {
        return (TagListScene[]) $VALUES.clone();
    }

    static {
        TagListScene tagListScene = new TagListScene("SHOP_HEADRE_FIRST_LINE_TAG_LIST", 0, "shop_header_first_line_tag_list");
        SHOP_HEADRE_FIRST_LINE_TAG_LIST = tagListScene;
        TagListScene tagListScene2 = new TagListScene("SHOP_HEADER_SECOND_LINE_TAG_LIST", 1, "shop_header_second_line_tag_list");
        SHOP_HEADER_SECOND_LINE_TAG_LIST = tagListScene2;
        TagListScene[] tagListSceneArr = {tagListScene, tagListScene2};
        $VALUES = tagListSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tagListSceneArr);
    }

    public static TagListScene valueOf(String str) {
        return (TagListScene) Enum.valueOf(TagListScene.class, str);
    }

    public TagListScene(String str, int i, String str2) {
        this.scene = str2;
    }
}
