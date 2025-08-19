package X;

import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.focus.FocusTargetNode;

/* renamed from: X.0FKo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C392550FKo {
    /* JADX WARN: Code restructure failed: missing block: B:50:0x008a, code lost:
    
        r8 = null;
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(androidx.compose.ui.focus.FocusTargetNode r9) {
        /*
            X.0FK7 r6 = r9.a
            boolean r0 = r6.f1548m
            if (r0 == 0) goto L8c
            androidx.compose.ui.node.LayoutNode r7 = X.C0FK2.LJ(r9)
            r8 = r6
        Lb:
            if (r7 == 0) goto L27
        Ld:
            X.0FK5 r0 = r7.x
            X.0FK7 r0 = r0.LJ
            int r0 = r0.d
            r0 = r0 & 5120(0x1400, float:7.175E-42)
            r9 = 0
            if (r0 == 0) goto L7d
        L18:
            if (r8 == 0) goto L7d
            int r1 = r8.c
            r0 = r1 & 5120(0x1400, float:7.175E-42)
            if (r0 == 0) goto L7a
            r5 = 1
            if (r8 == r6) goto L28
            r0 = r1 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L28
        L27:
            return
        L28:
            r0 = r1 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L7a
            r4 = r8
            r3 = r9
        L2e:
            boolean r0 = r4 instanceof X.InterfaceC392560FKp
            if (r0 == 0) goto L42
            X.0FKp r4 = (X.InterfaceC392560FKp) r4
            androidx.compose.ui.focus.FocusStateImpl r0 = LIZ(r4)
            r4.onFocusEvent(r0)
        L3b:
            X.0FK7 r4 = X.C0FK2.LIZJ(r3)
        L3f:
            if (r4 == 0) goto L7a
            goto L2e
        L42:
            int r0 = r4.c
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L3b
            boolean r0 = r4 instanceof X.C0FKA
            if (r0 == 0) goto L3b
            r0 = r4
            X.0FKA r0 = (X.C0FKA) r0
            X.0FK7 r2 = r0.o
            r1 = 0
        L52:
            if (r2 == 0) goto L77
            int r0 = r2.c
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L5f
            int r1 = r1 + 1
            if (r1 != r5) goto L62
            r4 = r2
        L5f:
            X.0FK7 r2 = r2.f
            goto L52
        L62:
            if (r3 != 0) goto L6d
            X.0FLp r3 = new X.0FLp
            r0 = 16
            X.0FK7[] r0 = new X.C0FK7[r0]
            r3.<init>(r0)
        L6d:
            if (r4 == 0) goto L73
            r3.LIZIZ(r4)
            r4 = r9
        L73:
            r3.LIZIZ(r2)
            goto L5f
        L77:
            if (r1 != r5) goto L3b
            goto L3f
        L7a:
            X.0FK7 r8 = r8.e
            goto L18
        L7d:
            androidx.compose.ui.node.LayoutNode r7 = r7.LJJI()
            if (r7 == 0) goto L27
            X.0FK5 r0 = r7.x
            if (r0 == 0) goto L8a
            X.0FJr r8 = r0.LIZLLL
            goto Ld
        L8a:
            r8 = r9
            goto Lb
        L8c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitAncestors called on an unattached node"
            r0.toString()
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C392550FKo.LIZIZ(androidx.compose.ui.focus.FocusTargetNode):void");
    }

    public static final FocusStateImpl LIZ(InterfaceC392560FKp interfaceC392560FKp) {
        C0FK7 node = interfaceC392560FKp.getNode();
        C392820FLp c392820FLp = null;
        while (node != null) {
            if (node instanceof FocusTargetNode) {
                FocusStateImpl focusStateImplLLFFF = ((FocusTargetNode) node).LLFFF();
                int i = C0FLB.LIZ[focusStateImplLLFFF.ordinal()];
                if (i == 1 || i == 2 || i == 3) {
                    return focusStateImplLLFFF;
                }
            } else if ((node.c & 1024) != 0 && (node instanceof C0FKA)) {
                int i2 = 0;
                for (C0FK7 c0fk7 = ((C0FKA) node).o; c0fk7 != null; c0fk7 = c0fk7.f) {
                    if ((c0fk7.c & 1024) != 0) {
                        i2++;
                        if (i2 == 1) {
                            node = c0fk7;
                        } else {
                            if (c392820FLp == null) {
                                c392820FLp = new C392820FLp(new C0FK7[16]);
                            }
                            if (node != null) {
                                c392820FLp.LIZIZ(node);
                                node = null;
                            }
                            c392820FLp.LIZIZ(c0fk7);
                        }
                    }
                }
                if (i2 == 1) {
                }
            }
            node = C0FK2.LIZJ(c392820FLp);
        }
        if (interfaceC392560FKp.getNode().f1548m) {
            C392820FLp c392820FLp2 = new C392820FLp(new C0FK7[16]);
            C0FK7 c0fk72 = interfaceC392560FKp.getNode().f;
            if (c0fk72 == null) {
                C0FK2.LIZ(c392820FLp2, interfaceC392560FKp.getNode());
            } else {
                c392820FLp2.LIZIZ(c0fk72);
            }
            while (c392820FLp2.LJIIJ()) {
                C0FK7 c0fk7LIZJ = (C0FK7) c392820FLp2.LJIIL(c392820FLp2.c - 1);
                if ((c0fk7LIZJ.d & 1024) == 0) {
                    C0FK2.LIZ(c392820FLp2, c0fk7LIZJ);
                } else {
                    while (true) {
                        if ((c0fk7LIZJ.c & 1024) != 0) {
                            C392820FLp c392820FLp3 = null;
                            do {
                                if (c0fk7LIZJ instanceof FocusTargetNode) {
                                    FocusStateImpl focusStateImplLLFFF2 = ((FocusTargetNode) c0fk7LIZJ).LLFFF();
                                    int i3 = C0FLB.LIZ[focusStateImplLLFFF2.ordinal()];
                                    if (i3 == 1 || i3 == 2 || i3 == 3) {
                                        return focusStateImplLLFFF2;
                                    }
                                } else if ((c0fk7LIZJ.c & 1024) != 0 && (c0fk7LIZJ instanceof C0FKA)) {
                                    int i4 = 0;
                                    for (C0FK7 c0fk73 = ((C0FKA) c0fk7LIZJ).o; c0fk73 != null; c0fk73 = c0fk73.f) {
                                        if ((c0fk73.c & 1024) != 0) {
                                            i4++;
                                            if (i4 == 1) {
                                                c0fk7LIZJ = c0fk73;
                                            } else {
                                                if (c392820FLp3 == null) {
                                                    c392820FLp3 = new C392820FLp(new C0FK7[16]);
                                                }
                                                if (c0fk7LIZJ != null) {
                                                    c392820FLp3.LIZIZ(c0fk7LIZJ);
                                                    c0fk7LIZJ = null;
                                                }
                                                c392820FLp3.LIZIZ(c0fk73);
                                            }
                                        }
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                c0fk7LIZJ = C0FK2.LIZJ(c392820FLp3);
                            } while (c0fk7LIZJ != null);
                        } else {
                            c0fk7LIZJ = c0fk7LIZJ.f;
                            if (c0fk7LIZJ != null) {
                            }
                        }
                    }
                }
            }
            return FocusStateImpl.Inactive;
        }
        "visitChildren called on an unattached node".toString();
        throw new IllegalStateException("visitChildren called on an unattached node");
    }
}
