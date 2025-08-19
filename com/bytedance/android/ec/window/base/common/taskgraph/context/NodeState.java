package com.bytedance.android.ec.window.base.common.taskgraph.context;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class NodeState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NodeState[] $VALUES;
    public static final NodeState DONE;
    public static final NodeState ERROR;
    public static final NodeState IDLE;
    public static final NodeState RUNNING;

    public static EnumEntries<NodeState> getEntries() {
        return $ENTRIES;
    }

    public static NodeState[] values() {
        return (NodeState[]) $VALUES.clone();
    }

    static {
        NodeState nodeState = new NodeState("IDLE", 0);
        IDLE = nodeState;
        NodeState nodeState2 = new NodeState("RUNNING", 1);
        RUNNING = nodeState2;
        NodeState nodeState3 = new NodeState("DONE", 2);
        DONE = nodeState3;
        NodeState nodeState4 = new NodeState("ERROR", 3);
        ERROR = nodeState4;
        NodeState[] nodeStateArr = {nodeState, nodeState2, nodeState3, nodeState4};
        $VALUES = nodeStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nodeStateArr);
    }

    public static NodeState valueOf(String str) {
        return (NodeState) Enum.valueOf(NodeState.class, str);
    }

    public NodeState(String str, int i) {
    }
}
