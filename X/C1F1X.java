package X;

import com.bytedance.android.ec.yata.chain.trigger.PipDataNode;

/* renamed from: X.1F1X, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F1X {
    public static PipDataNode LIZIZ(PipDataNode pipDataNode) {
        if (pipDataNode == null) {
            return null;
        }
        if (pipDataNode.getNext() == null) {
            return pipDataNode;
        }
        return LIZIZ(pipDataNode.getNext());
    }

    public static void LIZ(PipDataNode pipDataNode, PipDataNode pipDataNode2) {
        if (pipDataNode == null) {
            return;
        }
        if (pipDataNode.getNext() == null) {
            pipDataNode.setNext(pipDataNode2);
            pipDataNode2.setPrevious(pipDataNode);
        } else {
            LIZ(pipDataNode.getNext(), pipDataNode2);
        }
    }
}
