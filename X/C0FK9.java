package X;

import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;

/* renamed from: X.0FK9, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FK9 {
    public final C392820FLp<LayoutNode> LIZ = new C392820FLp<>(new LayoutNode[16]);
    public LayoutNode[] LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [X.0FLp] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [X.0FK7] */
    public static void LIZ(LayoutNode layoutNode) {
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.y;
        int i = 0;
        if (layoutNodeLayoutDelegate.LIZJ == LayoutNode.LayoutState.Idle && !layoutNodeLayoutDelegate.LJ && !layoutNodeLayoutDelegate.LIZLLL && !layoutNode.E && layoutNode.LJJIJL()) {
            C0FK7 c0fk7 = layoutNode.x.LJ;
            if ((c0fk7.d & 256) != 0) {
                do {
                    if ((c0fk7.c & 256) != 0) {
                        C0FKA c0fkaLIZJ = c0fk7;
                        ?? c392820FLp = 0;
                        do {
                            if (c0fkaLIZJ instanceof InterfaceC372910Ecw) {
                                InterfaceC372910Ecw interfaceC372910Ecw = (InterfaceC372910Ecw) c0fkaLIZJ;
                                interfaceC372910Ecw.LJJIIZ(C0FK2.LIZLLL(interfaceC372910Ecw, 256));
                            } else if ((c0fkaLIZJ.c & 256) != 0 && (c0fkaLIZJ instanceof C0FKA)) {
                                C0FK7 c0fk72 = c0fkaLIZJ.o;
                                int i2 = 0;
                                c392820FLp = c392820FLp;
                                c0fkaLIZJ = c0fkaLIZJ;
                                while (c0fk72 != null) {
                                    if ((c0fk72.c & 256) != 0) {
                                        i2++;
                                        c392820FLp = c392820FLp;
                                        if (i2 == 1) {
                                            c0fkaLIZJ = c0fk72;
                                        } else {
                                            if (c392820FLp == 0) {
                                                c392820FLp = new C392820FLp(new C0FK7[16]);
                                            }
                                            if (c0fkaLIZJ != 0) {
                                                c392820FLp.LIZIZ(c0fkaLIZJ);
                                                c0fkaLIZJ = 0;
                                            }
                                            c392820FLp.LIZIZ(c0fk72);
                                        }
                                    }
                                    c0fk72 = c0fk72.f;
                                    c392820FLp = c392820FLp;
                                    c0fkaLIZJ = c0fkaLIZJ;
                                }
                                if (i2 == 1) {
                                }
                            }
                            c0fkaLIZJ = C0FK2.LIZJ(c392820FLp);
                        } while (c0fkaLIZJ != 0);
                    }
                    if ((c0fk7.d & 256) == 0) {
                        break;
                    } else {
                        c0fk7 = c0fk7.f;
                    }
                } while (c0fk7 != null);
            }
        }
        layoutNode.D = false;
        C392820FLp<LayoutNode> c392820FLpLJJIII = layoutNode.LJJIII();
        int i3 = c392820FLpLJJIII.c;
        if (i3 > 0) {
            LayoutNode[] layoutNodeArr = c392820FLpLJJIII.a;
            do {
                LIZ(layoutNodeArr[i]);
                i++;
            } while (i < i3);
        }
    }
}
