package androidx.compose.ui.modifier;

import X.AbstractC372080Ebb;
import X.C0FK2;
import X.C0FK7;
import X.C0FK8;
import X.C0FKA;
import X.C392820FLp;
import X.InterfaceC372140Ebh;
import X.InterfaceC392510FKk;
import androidx.compose.ui.node.BackwardsCompatNode;
import androidx.compose.ui.node.LayoutNode;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS839S0100000_8;

/* loaded from: classes54.dex */
public final class ModifierLocalManager {
    public final C0FK8 LIZ;
    public final C392820FLp<BackwardsCompatNode> LIZIZ = new C392820FLp<>(new BackwardsCompatNode[16]);
    public final C392820FLp<AbstractC372080Ebb<?>> LIZJ = new C392820FLp<>(new AbstractC372080Ebb[16]);
    public final C392820FLp<LayoutNode> LIZLLL = new C392820FLp<>(new LayoutNode[16]);
    public final C392820FLp<AbstractC372080Ebb<?>> LJ = new C392820FLp<>(new AbstractC372080Ebb[16]);
    public boolean LJFF;

    public final void LIZ() {
        if (!this.LJFF) {
            this.LJFF = true;
            this.LIZ.LJI(new ALambdaS839S0100000_8(this, 45));
        }
    }

    public ModifierLocalManager(C0FK8 c0fk8) {
        this.LIZ = c0fk8;
    }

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
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [X.0FK7] */
    public static void LIZIZ(C0FK7 c0fk7, AbstractC372080Ebb abstractC372080Ebb, Set set) {
        C0FK7 c0fk72 = c0fk7.a;
        if (c0fk72.f1548m) {
            C392820FLp c392820FLp = new C392820FLp(new C0FK7[16]);
            C0FK7 c0fk73 = c0fk72.f;
            if (c0fk73 == null) {
                C0FK2.LIZ(c392820FLp, c0fk72);
            } else {
                c392820FLp.LIZIZ(c0fk73);
            }
            while (c392820FLp.LJIIJ()) {
                C0FK7 c0fk74 = (C0FK7) c392820FLp.LJIIL(c392820FLp.c - 1);
                if ((c0fk74.d & 32) != 0) {
                    C0FK7 c0fk75 = c0fk74;
                    do {
                        if ((c0fk75.c & 32) != 0) {
                            C0FKA c0fkaLIZJ = c0fk75;
                            ?? c392820FLp2 = 0;
                            do {
                                if (c0fkaLIZJ instanceof InterfaceC372140Ebh) {
                                    InterfaceC372140Ebh interfaceC372140Ebh = (InterfaceC372140Ebh) c0fkaLIZJ;
                                    if (interfaceC372140Ebh instanceof BackwardsCompatNode) {
                                        BackwardsCompatNode backwardsCompatNode = (BackwardsCompatNode) interfaceC372140Ebh;
                                        if ((backwardsCompatNode.n instanceof InterfaceC392510FKk) && backwardsCompatNode.q.contains(abstractC372080Ebb)) {
                                            ((HashSet) set).add(interfaceC372140Ebh);
                                        }
                                    }
                                    if (!(!interfaceC372140Ebh.LJIJJLI().LIZ(abstractC372080Ebb))) {
                                        break;
                                    }
                                } else if ((c0fkaLIZJ.c & 32) != 0 && (c0fkaLIZJ instanceof C0FKA)) {
                                    C0FK7 c0fk76 = c0fkaLIZJ.o;
                                    int i = 0;
                                    c392820FLp2 = c392820FLp2;
                                    c0fkaLIZJ = c0fkaLIZJ;
                                    while (c0fk76 != null) {
                                        if ((c0fk76.c & 32) != 0) {
                                            i++;
                                            c392820FLp2 = c392820FLp2;
                                            if (i == 1) {
                                                c0fkaLIZJ = c0fk76;
                                            } else {
                                                if (c392820FLp2 == 0) {
                                                    c392820FLp2 = new C392820FLp(new C0FK7[16]);
                                                }
                                                if (c0fkaLIZJ != 0) {
                                                    c392820FLp2.LIZIZ(c0fkaLIZJ);
                                                    c0fkaLIZJ = 0;
                                                }
                                                c392820FLp2.LIZIZ(c0fk76);
                                            }
                                        }
                                        c0fk76 = c0fk76.f;
                                        c392820FLp2 = c392820FLp2;
                                        c0fkaLIZJ = c0fkaLIZJ;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                c0fkaLIZJ = C0FK2.LIZJ(c392820FLp2);
                            } while (c0fkaLIZJ != 0);
                        }
                        c0fk75 = c0fk75.f;
                    } while (c0fk75 != null);
                }
                C0FK2.LIZ(c392820FLp, c0fk74);
            }
            return;
        }
        "visitSubtreeIf called on an unattached node".toString();
        throw new IllegalStateException("visitSubtreeIf called on an unattached node");
    }
}
