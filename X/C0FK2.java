package X;

import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FK2, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FK2 {
    public static final C0FK7 LIZJ(C392820FLp<C0FK7> c392820FLp) {
        if (c392820FLp != null && !c392820FLp.LJIIIZ()) {
            return c392820FLp.LJIIL(c392820FLp.c - 1);
        }
        return null;
    }

    public static final LayoutNode LJ(InterfaceC390020FAv interfaceC390020FAv) {
        NodeCoordinator nodeCoordinator = interfaceC390020FAv.getNode().h;
        if (nodeCoordinator != null) {
            return nodeCoordinator.i;
        }
        "Cannot obtain node coordinator. Is the Modifier.Node attached?".toString();
        throw new IllegalStateException("Cannot obtain node coordinator. Is the Modifier.Node attached?");
    }

    public static final C0FK8 LJFF(InterfaceC390020FAv interfaceC390020FAv) {
        C0FK8 c0fk8 = LJ(interfaceC390020FAv).i;
        if (c0fk8 != null) {
            return c0fk8;
        }
        "This node does not have an owner.".toString();
        throw new IllegalStateException("This node does not have an owner.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final C0FI0 LIZIZ(C0FK7 c0fk7) {
        boolean z;
        if ((c0fk7.c & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return null;
        }
        if (c0fk7 instanceof C0FI0) {
            return (C0FI0) c0fk7;
        }
        if (c0fk7 instanceof C0FKA) {
            C0FK7 c0fk72 = ((C0FKA) c0fk7).o;
            while (c0fk72 != 0) {
                if (c0fk72 instanceof C0FI0) {
                    return (C0FI0) c0fk72;
                }
                if ((c0fk72 instanceof C0FKA) && (c0fk72.c & 2) != 0) {
                    c0fk72 = ((C0FKA) c0fk72).o;
                } else {
                    c0fk72 = c0fk72.f;
                }
            }
        }
        return null;
    }

    public static final void LIZ(C392820FLp<C0FK7> c392820FLp, C0FK7 c0fk7) {
        C392820FLp<LayoutNode> c392820FLpLJJIII = LJ(c0fk7).LJJIII();
        int i = c392820FLpLJJIII.c;
        if (i > 0) {
            int i2 = i - 1;
            LayoutNode[] layoutNodeArr = c392820FLpLJJIII.a;
            do {
                c392820FLp.LIZIZ(layoutNodeArr[i2].x.LJ);
                i2--;
            } while (i2 >= 0);
        }
    }

    public static final NodeCoordinator LIZLLL(InterfaceC390020FAv interfaceC390020FAv, int i) {
        NodeCoordinator nodeCoordinator = interfaceC390020FAv.getNode().h;
        Intrinsics.checkNotNull(nodeCoordinator);
        if (nodeCoordinator.LJLJLLL() == interfaceC390020FAv && C0FK3.LJII(i)) {
            NodeCoordinator nodeCoordinator2 = nodeCoordinator.j;
            Intrinsics.checkNotNull(nodeCoordinator2);
            return nodeCoordinator2;
        }
        return nodeCoordinator;
    }
}
