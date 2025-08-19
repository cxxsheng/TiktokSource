package X;

import androidx.compose.ui.node.NodeCoordinator;

/* renamed from: X.0FJv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C392360FJv {
    public static final C370530EXw LIZ(C392230FJi c392230FJi) {
        InterfaceC372210Ebo interfaceC372210EboLJIILLIIL = c392230FJi.LJIILLIIL();
        if (interfaceC372210EboLJIILLIIL != null) {
            return ((NodeCoordinator) interfaceC372210EboLJIILLIIL).LJJIIJ(c392230FJi, true);
        }
        long j = c392230FJi.c;
        return new C370530EXw(0.0f, 0.0f, (int) (j >> 32), C0F47.LIZIZ(j));
    }

    public static final InterfaceC372210Ebo LIZIZ(NodeCoordinator nodeCoordinator) {
        NodeCoordinator nodeCoordinator2;
        NodeCoordinator nodeCoordinator3;
        InterfaceC372210Ebo interfaceC372210EboLJIILLIIL = nodeCoordinator.LJIILLIIL();
        while (true) {
            nodeCoordinator2 = nodeCoordinator;
            nodeCoordinator = interfaceC372210EboLJIILLIIL;
            if (interfaceC372210EboLJIILLIIL == null) {
                break;
            }
            interfaceC372210EboLJIILLIIL = interfaceC372210EboLJIILLIIL.LJIILLIIL();
        }
        if ((nodeCoordinator2 instanceof NodeCoordinator) && (nodeCoordinator3 = nodeCoordinator2) != null) {
            NodeCoordinator nodeCoordinator4 = nodeCoordinator3.k;
            while (true) {
                NodeCoordinator nodeCoordinator5 = nodeCoordinator3;
                nodeCoordinator3 = nodeCoordinator4;
                if (nodeCoordinator4 != null) {
                    nodeCoordinator4 = nodeCoordinator4.k;
                } else {
                    return nodeCoordinator5;
                }
            }
        } else {
            return nodeCoordinator2;
        }
    }
}
