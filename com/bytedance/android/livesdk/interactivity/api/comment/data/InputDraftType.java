package com.bytedance.android.livesdk.interactivity.api.comment.data;

import X.C1576650r1Q;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentFlowContext;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentScene;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class InputDraftType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InputDraftType[] $VALUES;
    public static final InputDraftType Channel;
    public static final C1576650r1Q Companion;
    public static final InputDraftType Default;

    public static EnumEntries<InputDraftType> getEntries() {
        return $ENTRIES;
    }

    public static InputDraftType[] values() {
        return (InputDraftType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0r1Q] */
    static {
        InputDraftType inputDraftType = new InputDraftType("Default", 0);
        Default = inputDraftType;
        InputDraftType inputDraftType2 = new InputDraftType("Channel", 1);
        Channel = inputDraftType2;
        InputDraftType[] inputDraftTypeArr = {inputDraftType, inputDraftType2};
        $VALUES = inputDraftTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(inputDraftTypeArr);
        Companion = new Object() { // from class: X.0r1Q
        };
    }

    @JvmStatic
    public static final long getSceneId(CommentFlowContext commentFlowContext) {
        Companion.getClass();
        if (commentFlowContext != null) {
            return commentFlowContext.LIZ;
        }
        return 0L;
    }

    public static InputDraftType valueOf(String str) {
        return (InputDraftType) Enum.valueOf(InputDraftType.class, str);
    }

    @JvmStatic
    public static final InputDraftType getType(CommentFlowContext commentFlowContext) {
        Companion.getClass();
        if (commentFlowContext != null && commentFlowContext.LJ == CommentScene.ChatChannel) {
            return Channel;
        }
        return Default;
    }

    public InputDraftType(String str, int i) {
    }
}
