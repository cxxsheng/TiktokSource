package X;

import org.commonmark.node.Node;

/* renamed from: X.1FxV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2327861FxV<Target> extends Node {
    public final Target LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C2327861FxV(Node node) {
        this.LIZLLL = node;
    }

    @Override // org.commonmark.node.Node
    public final void LIZ(InterfaceC2328501FyX interfaceC2328501FyX) {
        InterfaceC2299621Et3 interfaceC2299621Et3;
        InterfaceC2299951Eta<Node> interfaceC2299951EtaLJIIIZ;
        if ((interfaceC2328501FyX instanceof InterfaceC2299621Et3) && (interfaceC2299951EtaLJIIIZ = (interfaceC2299621Et3 = (InterfaceC2299621Et3) interfaceC2328501FyX).LJIIIZ(this)) != null) {
            interfaceC2299951EtaLJIIIZ.LIZ(this, interfaceC2299621Et3);
            return;
        }
        Node firstChild = getFirstChild();
        while (firstChild != null) {
            Node node = firstChild.LIZIZ;
            firstChild.LIZ(interfaceC2328501FyX);
            firstChild = node;
        }
    }
}
