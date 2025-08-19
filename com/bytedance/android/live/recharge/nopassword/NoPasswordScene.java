package com.bytedance.android.live.recharge.nopassword;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class NoPasswordScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NoPasswordScene[] $VALUES;
    public static final NoPasswordScene SCENE_FANS_CLUB_JOIN;
    public static final NoPasswordScene SCENE_FANS_CLUB_SEND_GIFT;
    public static final NoPasswordScene SCENE_PK;
    public static final NoPasswordScene SCENE_UNKNOWN;
    public final String value;

    public static EnumEntries<NoPasswordScene> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static NoPasswordScene[] values() {
        return (NoPasswordScene[]) $VALUES.clone();
    }

    static {
        NoPasswordScene noPasswordScene = new NoPasswordScene("SCENE_UNKNOWN", 0, "unknown");
        SCENE_UNKNOWN = noPasswordScene;
        NoPasswordScene noPasswordScene2 = new NoPasswordScene("SCENE_PK", 1, "pk");
        SCENE_PK = noPasswordScene2;
        NoPasswordScene noPasswordScene3 = new NoPasswordScene("SCENE_FANS_CLUB_JOIN", 2, "fansclub");
        SCENE_FANS_CLUB_JOIN = noPasswordScene3;
        NoPasswordScene noPasswordScene4 = new NoPasswordScene("SCENE_FANS_CLUB_SEND_GIFT", 3, "fansclub_send_gift");
        SCENE_FANS_CLUB_SEND_GIFT = noPasswordScene4;
        NoPasswordScene[] noPasswordSceneArr = {noPasswordScene, noPasswordScene2, noPasswordScene3, noPasswordScene4};
        $VALUES = noPasswordSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(noPasswordSceneArr);
    }

    public static NoPasswordScene valueOf(String str) {
        return (NoPasswordScene) Enum.valueOf(NoPasswordScene.class, str);
    }

    public NoPasswordScene(String str, int i, String str2) {
        this.value = str2;
    }
}
