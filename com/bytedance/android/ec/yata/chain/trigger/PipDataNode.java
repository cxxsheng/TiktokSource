package com.bytedance.android.ec.yata.chain.trigger;

import X.C1F1X;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes47.dex */
public final class PipDataNode implements Serializable {
    public static final C1F1X Companion = new C1F1X();

    @SerializedName("data")
    public Object data;

    @SerializedName("key")
    public final String key;

    @SerializedName("next")
    public PipDataNode next;

    @SerializedName("previous")
    public PipDataNode previous;

    public final Object[] LIZ() {
        return new Object[]{this.key, this.data, this.previous, this.next};
    }

    public final PipDataNode copy(String str, Object obj, PipDataNode pipDataNode, PipDataNode pipDataNode2) {
        return new PipDataNode(str, obj, pipDataNode, pipDataNode2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PipDataNode) {
            return CheckNpe.checkEqual(((PipDataNode) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PipDataNode:%s,%s,%s,%s", LIZ());
    }

    public final Object getData() {
        return this.data;
    }

    public final String getKey() {
        return this.key;
    }

    public final PipDataNode getNext() {
        return this.next;
    }

    public final PipDataNode getPrevious() {
        return this.previous;
    }

    public PipDataNode() {
        this(null, null, null, null);
    }

    public final void setData(Object obj) {
        this.data = obj;
    }

    public final void setNext(PipDataNode pipDataNode) {
        this.next = pipDataNode;
    }

    public final void setPrevious(PipDataNode pipDataNode) {
        this.previous = pipDataNode;
    }

    public final PipDataNode getLatestNode(PipDataNode pipDataNode) {
        if (pipDataNode == null) {
            return null;
        }
        PipDataNode pipDataNode2 = pipDataNode.next;
        if (pipDataNode2 == null) {
            return pipDataNode;
        }
        return getLatestNode(pipDataNode2);
    }

    public final void append(PipDataNode pipDataNode, PipDataNode pipDataNode2) {
        if (pipDataNode == null) {
            return;
        }
        PipDataNode pipDataNode3 = pipDataNode.next;
        if (pipDataNode3 == null) {
            pipDataNode.next = pipDataNode2;
            pipDataNode2.previous = pipDataNode;
        } else {
            append(pipDataNode3, pipDataNode2);
        }
    }

    public PipDataNode(String str, Object obj, PipDataNode pipDataNode, PipDataNode pipDataNode2) {
        this.key = str;
        this.data = obj;
        this.previous = pipDataNode;
        this.next = pipDataNode2;
    }
}
