package X;

import androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FKP, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FKP {
    /* JADX WARN: Code restructure failed: missing block: B:48:0x009f, code lost:
    
        r5 = null;
     */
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
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [X.0FK7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T extends X.InterfaceC392490FKi> void LIZ(T r10, kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r11) {
        /*
            X.0FK7 r0 = r10.getNode()
            boolean r0 = r0.f1548m
            if (r0 == 0) goto La3
            X.0FK7 r0 = r10.getNode()
            X.0FK7 r5 = r0.e
            androidx.compose.ui.node.LayoutNode r4 = X.C0FK2.LJ(r10)
        L12:
            if (r4 == 0) goto La2
        L14:
            X.0FK5 r0 = r4.x
            X.0FK7 r0 = r0.LJ
            int r0 = r0.d
            r9 = 262144(0x40000, float:3.67342E-40)
            r0 = r0 & r9
            r8 = 0
            if (r0 == 0) goto L91
        L20:
            if (r5 == 0) goto L91
            int r0 = r5.c
            r0 = r0 & r9
            if (r0 == 0) goto L8e
            r6 = r5
            r3 = r8
        L29:
            boolean r0 = r6 instanceof X.InterfaceC392490FKi
            r7 = 1
            if (r0 == 0) goto L51
            X.0FKi r6 = (X.InterfaceC392490FKi) r6
            java.lang.Object r1 = r10.LJJJLZIJ()
            java.lang.Object r0 = r6.LJJJLZIJ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L84
            boolean r0 = X.C392540FKn.LIZ(r10, r6)
            if (r0 == 0) goto L84
            java.lang.Object r0 = r11.invoke(r6)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L84
            return
        L51:
            int r0 = r6.c
            r0 = r0 & r9
            if (r0 == 0) goto L84
            boolean r0 = r6 instanceof X.C0FKA
            if (r0 == 0) goto L84
            r0 = r6
            X.0FKA r0 = (X.C0FKA) r0
            X.0FK7 r2 = r0.o
            r1 = 0
        L60:
            if (r2 == 0) goto L89
            int r0 = r2.c
            r0 = r0 & r9
            if (r0 == 0) goto L6c
            int r1 = r1 + 1
            if (r1 != r7) goto L6f
            r6 = r2
        L6c:
            X.0FK7 r2 = r2.f
            goto L60
        L6f:
            if (r3 != 0) goto L7a
            X.0FLp r3 = new X.0FLp
            r0 = 16
            X.0FK7[] r0 = new X.C0FK7[r0]
            r3.<init>(r0)
        L7a:
            if (r6 == 0) goto L80
            r3.LIZIZ(r6)
            r6 = r8
        L80:
            r3.LIZIZ(r2)
            goto L6c
        L84:
            X.0FK7 r6 = X.C0FK2.LIZJ(r3)
            goto L8b
        L89:
            if (r1 != r7) goto L84
        L8b:
            if (r6 == 0) goto L8e
            goto L29
        L8e:
            X.0FK7 r5 = r5.e
            goto L20
        L91:
            androidx.compose.ui.node.LayoutNode r4 = r4.LJJI()
            if (r4 == 0) goto La2
            X.0FK5 r0 = r4.x
            if (r0 == 0) goto L9f
            X.0FJr r5 = r0.LIZLLL
            goto L14
        L9f:
            r5 = r8
            goto L12
        La2:
            return
        La3:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitAncestors called on an unattached node"
            r0.toString()
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0FKP.LIZ(X.0FKi, kotlin.jvm.functions.Function1):void");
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
    /* JADX WARN: Type inference failed for: r7v1, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r7v10, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r7v12, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v2, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r7v3, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public static final <T extends InterfaceC392490FKi> void LIZIZ(T t2, Function1<? super T, Boolean> function1) {
        if (t2.getNode().f1548m) {
            C392820FLp c392820FLp = new C392820FLp(new C0FK7[16]);
            C0FK7 c0fk7 = t2.getNode().f;
            if (c0fk7 == null) {
                C0FK2.LIZ(c392820FLp, t2.getNode());
            } else {
                c392820FLp.LIZIZ(c0fk7);
            }
            while (c392820FLp.LJIIJ()) {
                C0FKA c0fkaLIZJ = (C0FK7) c392820FLp.LJIIL(c392820FLp.c - 1);
                if ((c0fkaLIZJ.d & 262144) == 0) {
                    C0FK2.LIZ(c392820FLp, c0fkaLIZJ);
                } else {
                    while (true) {
                        if ((c0fkaLIZJ.c & 262144) != 0) {
                            ?? c392820FLp2 = 0;
                            do {
                                if (c0fkaLIZJ instanceof InterfaceC392490FKi) {
                                    InterfaceC392490FKi interfaceC392490FKi = (InterfaceC392490FKi) c0fkaLIZJ;
                                    if (Intrinsics.areEqual(t2.LJJJLZIJ(), interfaceC392490FKi.LJJJLZIJ()) && C392540FKn.LIZ(t2, interfaceC392490FKi) && !function1.invoke(interfaceC392490FKi).booleanValue()) {
                                        return;
                                    }
                                } else if ((c0fkaLIZJ.c & 262144) != 0 && (c0fkaLIZJ instanceof C0FKA)) {
                                    C0FK7 c0fk72 = c0fkaLIZJ.o;
                                    int i = 0;
                                    c392820FLp2 = c392820FLp2;
                                    c0fkaLIZJ = c0fkaLIZJ;
                                    while (c0fk72 != null) {
                                        if ((c0fk72.c & 262144) != 0) {
                                            i++;
                                            c392820FLp2 = c392820FLp2;
                                            if (i == 1) {
                                                c0fkaLIZJ = c0fk72;
                                            } else {
                                                if (c392820FLp2 == 0) {
                                                    c392820FLp2 = new C392820FLp(new C0FK7[16]);
                                                }
                                                if (c0fkaLIZJ != 0) {
                                                    c392820FLp2.LIZIZ(c0fkaLIZJ);
                                                    c0fkaLIZJ = 0;
                                                }
                                                c392820FLp2.LIZIZ(c0fk72);
                                            }
                                        }
                                        c0fk72 = c0fk72.f;
                                        c392820FLp2 = c392820FLp2;
                                        c0fkaLIZJ = c0fkaLIZJ;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                c0fkaLIZJ = C0FK2.LIZJ(c392820FLp2);
                            } while (c0fkaLIZJ != 0);
                        } else {
                            c0fkaLIZJ = c0fkaLIZJ.f;
                            if (c0fkaLIZJ != 0) {
                            }
                        }
                    }
                }
            }
            return;
        }
        "visitChildren called on an unattached node".toString();
        throw new IllegalStateException("visitChildren called on an unattached node");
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
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [X.0FK7] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [X.0FK7] */
    public static final <T extends InterfaceC392490FKi> void LIZJ(T t2, Function1<? super T, ? extends TraversableNode$Companion$TraverseDescendantsAction> function1) {
        TraversableNode$Companion$TraverseDescendantsAction traversableNode$Companion$TraverseDescendantsActionInvoke;
        if (t2.getNode().f1548m) {
            C392820FLp c392820FLp = new C392820FLp(new C0FK7[16]);
            C0FK7 c0fk7 = t2.getNode().f;
            if (c0fk7 == null) {
                C0FK2.LIZ(c392820FLp, t2.getNode());
            } else {
                c392820FLp.LIZIZ(c0fk7);
            }
            while (c392820FLp.LJIIJ()) {
                C0FK7 c0fk72 = (C0FK7) c392820FLp.LJIIL(c392820FLp.c - 1);
                if ((c0fk72.d & 262144) != 0) {
                    C0FK7 c0fk73 = c0fk72;
                    do {
                        if ((c0fk73.c & 262144) != 0) {
                            C0FKA c0fkaLIZJ = c0fk73;
                            ?? c392820FLp2 = 0;
                            do {
                                if (c0fkaLIZJ instanceof InterfaceC392490FKi) {
                                    InterfaceC392490FKi interfaceC392490FKi = (InterfaceC392490FKi) c0fkaLIZJ;
                                    if (Intrinsics.areEqual(t2.LJJJLZIJ(), interfaceC392490FKi.LJJJLZIJ()) && C392540FKn.LIZ(t2, interfaceC392490FKi)) {
                                        traversableNode$Companion$TraverseDescendantsActionInvoke = function1.invoke(interfaceC392490FKi);
                                    } else {
                                        traversableNode$Companion$TraverseDescendantsActionInvoke = TraversableNode$Companion$TraverseDescendantsAction.ContinueTraversal;
                                    }
                                    if (traversableNode$Companion$TraverseDescendantsActionInvoke == TraversableNode$Companion$TraverseDescendantsAction.CancelTraversal) {
                                        return;
                                    }
                                    if (traversableNode$Companion$TraverseDescendantsActionInvoke == TraversableNode$Companion$TraverseDescendantsAction.SkipSubtreeAndContinueTraversal) {
                                        break;
                                    }
                                } else if ((c0fkaLIZJ.c & 262144) != 0 && (c0fkaLIZJ instanceof C0FKA)) {
                                    C0FK7 c0fk74 = c0fkaLIZJ.o;
                                    int i = 0;
                                    c392820FLp2 = c392820FLp2;
                                    c0fkaLIZJ = c0fkaLIZJ;
                                    while (c0fk74 != null) {
                                        if ((c0fk74.c & 262144) != 0) {
                                            i++;
                                            c392820FLp2 = c392820FLp2;
                                            if (i == 1) {
                                                c0fkaLIZJ = c0fk74;
                                            } else {
                                                if (c392820FLp2 == 0) {
                                                    c392820FLp2 = new C392820FLp(new C0FK7[16]);
                                                }
                                                if (c0fkaLIZJ != 0) {
                                                    c392820FLp2.LIZIZ(c0fkaLIZJ);
                                                    c0fkaLIZJ = 0;
                                                }
                                                c392820FLp2.LIZIZ(c0fk74);
                                            }
                                        }
                                        c0fk74 = c0fk74.f;
                                        c392820FLp2 = c392820FLp2;
                                        c0fkaLIZJ = c0fkaLIZJ;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                c0fkaLIZJ = C0FK2.LIZJ(c392820FLp2);
                            } while (c0fkaLIZJ != 0);
                        }
                        c0fk73 = c0fk73.f;
                    } while (c0fk73 != null);
                }
                C0FK2.LIZ(c392820FLp, c0fk72);
            }
            return;
        }
        "visitSubtreeIf called on an unattached node".toString();
        throw new IllegalStateException("visitSubtreeIf called on an unattached node");
    }
}
