package X;

import androidx.compose.ui.node.NodeCoordinator;

/* renamed from: X.0F6k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C388870F6k {
    public static final C388870F6k LIZJ = new C388870F6k(null, null);
    public final InterfaceC372210Ebo LIZ;
    public final C391700FHh LIZIZ;

    public C388870F6k(InterfaceC372210Ebo interfaceC372210Ebo, C391700FHh c391700FHh) {
        this.LIZ = interfaceC372210Ebo;
        this.LIZIZ = c391700FHh;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.0Ebo] */
    public static C388870F6k LIZ(C388870F6k c388870F6k, NodeCoordinator nodeCoordinator, C391700FHh c391700FHh, int i) {
        NodeCoordinator nodeCoordinator2 = nodeCoordinator;
        if ((i & 1) != 0) {
            nodeCoordinator2 = c388870F6k.LIZ;
        }
        if ((i & 2) != 0) {
            c391700FHh = c388870F6k.LIZIZ;
        }
        c388870F6k.getClass();
        return new C388870F6k(nodeCoordinator2, c391700FHh);
    }
}
