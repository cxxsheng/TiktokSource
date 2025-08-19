package com.bytedance.android.ec.window.base.common.taskgraph.context;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes47.dex */
public final class NodeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NodeType[] $VALUES;
    public static final NodeType COLLECTOR;
    public static final NodeType LINK;
    public static final NodeType NORMAL;
    public static final NodeType SINK;
    public static final NodeType SOURCE;

    public static EnumEntries<NodeType> getEntries() {
        return $ENTRIES;
    }

    public static NodeType[] values() {
        return (NodeType[]) $VALUES.clone();
    }

    static {
        NodeType nodeType = new NodeType("LINK", 0);
        LINK = nodeType;
        NodeType nodeType2 = new NodeType("COLLECTOR", 1);
        COLLECTOR = nodeType2;
        NodeType nodeType3 = new NodeType("SOURCE", 2);
        SOURCE = nodeType3;
        NodeType nodeType4 = new NodeType("NORMAL", 3);
        NORMAL = nodeType4;
        NodeType nodeType5 = new NodeType("SINK", 4);
        SINK = nodeType5;
        NodeType[] nodeTypeArr = {nodeType, nodeType2, nodeType3, nodeType4, nodeType5};
        $VALUES = nodeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nodeTypeArr);
    }

    public static NodeType valueOf(String str) {
        return (NodeType) Enum.valueOf(NodeType.class, str);
    }

    public NodeType(String str, int i) {
    }
}
