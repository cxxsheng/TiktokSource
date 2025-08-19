package com.aweme.im.platform.host.business.push;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class Scene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Scene[] $VALUES;
    public static final Scene ChatInputBox;
    public static final Scene VideoReplyInputBox;

    public static EnumEntries<Scene> getEntries() {
        return $ENTRIES;
    }

    public static Scene[] values() {
        return (Scene[]) $VALUES.clone();
    }

    static {
        Scene scene = new Scene("ChatInputBox", 0);
        ChatInputBox = scene;
        Scene scene2 = new Scene("VideoReplyInputBox", 1);
        VideoReplyInputBox = scene2;
        Scene[] sceneArr = {scene, scene2};
        $VALUES = sceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sceneArr);
    }

    public static Scene valueOf(String str) {
        return (Scene) Enum.valueOf(Scene.class, str);
    }

    public Scene(String str, int i) {
    }
}
