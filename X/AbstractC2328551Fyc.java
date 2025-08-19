package X;

import org.commonmark.node.Node;

/* renamed from: X.1Fyc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public abstract class AbstractC2328551Fyc extends Node {
    @Override // org.commonmark.node.Node
    public final Node LIZIZ() {
        return this.LIZ;
    }

    @Override // org.commonmark.node.Node
    public final void LIZLLL(Node node) {
        if (node instanceof AbstractC2328551Fyc) {
            this.LIZ = node;
            return;
        }
        throw new IllegalArgumentException("Parent of block must also be block (can not be inline)");
    }
}
