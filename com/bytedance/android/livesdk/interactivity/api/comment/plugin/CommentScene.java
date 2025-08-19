package com.bytedance.android.livesdk.interactivity.api.comment.plugin;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class CommentScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommentScene[] $VALUES;
    public static final CommentScene ChatChannel;
    public static final CommentScene PublicScreen;
    public static final CommentScene SecretChat;

    public static EnumEntries<CommentScene> getEntries() {
        return $ENTRIES;
    }

    public static CommentScene[] values() {
        return (CommentScene[]) $VALUES.clone();
    }

    static {
        CommentScene commentScene = new CommentScene("PublicScreen", 0);
        PublicScreen = commentScene;
        CommentScene commentScene2 = new CommentScene("ChatChannel", 1);
        ChatChannel = commentScene2;
        CommentScene commentScene3 = new CommentScene("SecretChat", 2);
        SecretChat = commentScene3;
        CommentScene[] commentSceneArr = {commentScene, commentScene2, commentScene3};
        $VALUES = commentSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commentSceneArr);
    }

    public static CommentScene valueOf(String str) {
        return (CommentScene) Enum.valueOf(CommentScene.class, str);
    }

    public CommentScene(String str, int i) {
    }
}
