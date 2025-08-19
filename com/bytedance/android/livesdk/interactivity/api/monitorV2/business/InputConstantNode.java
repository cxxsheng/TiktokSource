package com.bytedance.android.livesdk.interactivity.api.monitorV2.business;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class InputConstantNode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InputConstantNode[] $VALUES;
    public static final InputConstantNode InputLoadTime;
    public static final InputConstantNode InputPrepareViewTime;
    public static final InputConstantNode InputShowCostTime;
    public final String nodeName;

    public static EnumEntries<InputConstantNode> getEntries() {
        return $ENTRIES;
    }

    public final String getNodeName() {
        return this.nodeName;
    }

    public static InputConstantNode[] values() {
        return (InputConstantNode[]) $VALUES.clone();
    }

    static {
        InputConstantNode inputConstantNode = new InputConstantNode("InputLoadTime", 0, "input_load_cost_time");
        InputLoadTime = inputConstantNode;
        InputConstantNode inputConstantNode2 = new InputConstantNode("InputPrepareViewTime", 1, "input_prepare_view_cost_time");
        InputPrepareViewTime = inputConstantNode2;
        InputConstantNode inputConstantNode3 = new InputConstantNode("InputShowCostTime", 2, "input_show_cost_time");
        InputShowCostTime = inputConstantNode3;
        InputConstantNode[] inputConstantNodeArr = {inputConstantNode, inputConstantNode2, inputConstantNode3};
        $VALUES = inputConstantNodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(inputConstantNodeArr);
    }

    public static InputConstantNode valueOf(String str) {
        return (InputConstantNode) Enum.valueOf(InputConstantNode.class, str);
    }

    public InputConstantNode(String str, int i, String str2) {
        this.nodeName = str2;
    }
}
