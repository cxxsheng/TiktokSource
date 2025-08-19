package com.bytedance.android.livesdk.interactivity.api.monitorV2.business;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class InputDescNode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InputDescNode[] $VALUES;
    public static final InputDescNode CommentInterceptReason;
    public static final InputDescNode LastSubTab;
    public static final InputDescNode SendInterceptReason;
    public final String descNodeName;

    public static EnumEntries<InputDescNode> getEntries() {
        return $ENTRIES;
    }

    public final String getDescNodeName() {
        return this.descNodeName;
    }

    public static InputDescNode[] values() {
        return (InputDescNode[]) $VALUES.clone();
    }

    static {
        InputDescNode inputDescNode = new InputDescNode("LastSubTab", 0, "last_tab");
        LastSubTab = inputDescNode;
        InputDescNode inputDescNode2 = new InputDescNode("CommentInterceptReason", 1, "comment_intercept");
        CommentInterceptReason = inputDescNode2;
        InputDescNode inputDescNode3 = new InputDescNode("SendInterceptReason", 2, "send_intercept");
        SendInterceptReason = inputDescNode3;
        InputDescNode[] inputDescNodeArr = {inputDescNode, inputDescNode2, inputDescNode3};
        $VALUES = inputDescNodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(inputDescNodeArr);
    }

    public static InputDescNode valueOf(String str) {
        return (InputDescNode) Enum.valueOf(InputDescNode.class, str);
    }

    public InputDescNode(String str, int i, String str2) {
        this.descNodeName = str2;
    }
}
