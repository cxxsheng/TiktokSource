package com.bytedance.android.live.soloktv.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class JumpScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ JumpScene[] $VALUES;
    public static final JumpScene KTV;
    public static final JumpScene Random;
    public static final JumpScene RoomCard;
    public static final JumpScene Unknown;
    public final int value;

    public static EnumEntries<JumpScene> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static JumpScene[] values() {
        return (JumpScene[]) $VALUES.clone();
    }

    static {
        JumpScene jumpScene = new JumpScene("Unknown", 0, 0);
        Unknown = jumpScene;
        JumpScene jumpScene2 = new JumpScene("KTV", 1, 1);
        KTV = jumpScene2;
        JumpScene jumpScene3 = new JumpScene("Random", 2, 2);
        Random = jumpScene3;
        JumpScene jumpScene4 = new JumpScene("RoomCard", 3, 3);
        RoomCard = jumpScene4;
        JumpScene[] jumpSceneArr = {jumpScene, jumpScene2, jumpScene3, jumpScene4};
        $VALUES = jumpSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(jumpSceneArr);
    }

    public static JumpScene valueOf(String str) {
        return (JumpScene) Enum.valueOf(JumpScene.class, str);
    }

    public JumpScene(String str, int i, int i2) {
        this.value = i2;
    }
}
