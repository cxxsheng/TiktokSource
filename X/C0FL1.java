package X;

import androidx.compose.ui.node.LayoutNode;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0FL1, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FL1 {
    public static final C0FKV LIZJ(LayoutNode layoutNode) {
        C0FK7 c0fk7 = layoutNode.x.LJ;
        Object obj = null;
        if ((c0fk7.d & 8) != 0) {
            loop0: while (true) {
                if ((c0fk7.c & 8) != 0) {
                    C0FK7 c0fk7LIZJ = c0fk7;
                    C392820FLp c392820FLp = null;
                    do {
                        if (c0fk7LIZJ instanceof C0FKV) {
                            if (((C0FKV) c0fk7LIZJ).LJLJLLL()) {
                                obj = c0fk7LIZJ;
                                break loop0;
                            }
                        } else if ((c0fk7LIZJ.c & 8) != 0 && (c0fk7LIZJ instanceof C0FKA)) {
                            int i = 0;
                            for (C0FK7 c0fk72 = ((C0FKA) c0fk7LIZJ).o; c0fk72 != null; c0fk72 = c0fk72.f) {
                                if ((c0fk72.c & 8) != 0) {
                                    i++;
                                    if (i == 1) {
                                        c0fk7LIZJ = c0fk72;
                                    } else {
                                        if (c392820FLp == null) {
                                            c392820FLp = new C392820FLp(new C0FK7[16]);
                                        }
                                        if (c0fk7LIZJ != null) {
                                            c392820FLp.LIZIZ(c0fk7LIZJ);
                                            c0fk7LIZJ = null;
                                        }
                                        c392820FLp.LIZIZ(c0fk72);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        c0fk7LIZJ = C0FK2.LIZJ(c392820FLp);
                    } while (c0fk7LIZJ != null);
                    if ((c0fk7.d & 8) == 0 || (c0fk7 = c0fk7.f) == null) {
                        break;
                    }
                } else {
                    if ((c0fk7.d & 8) == 0) {
                        break;
                    }
                    break;
                    break;
                }
            }
        }
        return (C0FKV) obj;
    }

    public static final LayoutNode LIZIZ(LayoutNode layoutNode, Function1<? super LayoutNode, Boolean> function1) {
        for (LayoutNode layoutNodeLJJI = layoutNode.LJJI(); layoutNodeLJJI != null; layoutNodeLJJI = layoutNodeLJJI.LJJI()) {
            if (function1.invoke(layoutNodeLJJI).booleanValue()) {
                return layoutNodeLJJI;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0062 A[PHI: r5
      0x0062: PHI (r5v2 X.0FLp) = (r5v1 X.0FLp), (r5v1 X.0FLp), (r5v4 X.0FLp) binds: [B:13:0x0031, B:15:0x0035, B:30:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[LOOP:1: B:7:0x0013->B:45:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.ui.semantics.SemanticsNode LIZ(androidx.compose.ui.node.LayoutNode r8, boolean r9) {
        /*
            X.0FK5 r0 = r8.x
            X.0FK7 r4 = r0.LJ
            int r0 = r4.d
            r0 = r0 & 8
            r7 = 0
            if (r0 == 0) goto L18
        Lb:
            int r0 = r4.c
            r0 = r0 & 8
            if (r0 == 0) goto L6c
            r6 = r4
            r5 = r7
        L13:
            boolean r0 = r6 instanceof X.C0FKV
            if (r0 == 0) goto L2c
            r7 = r6
        L18:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            X.0FK7 r2 = r7.getNode()
            X.0FLM r1 = r8.LJIJJ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            androidx.compose.ui.semantics.SemanticsNode r0 = new androidx.compose.ui.semantics.SemanticsNode
            r0.<init>(r2, r9, r8, r1)
            return r0
        L2c:
            int r0 = r6.c
            r0 = r0 & 8
            r3 = 1
            if (r0 == 0) goto L62
            boolean r0 = r6 instanceof X.C0FKA
            if (r0 == 0) goto L62
            r0 = r6
            X.0FKA r0 = (X.C0FKA) r0
            X.0FK7 r2 = r0.o
            r1 = 0
        L3d:
            if (r2 == 0) goto L67
            int r0 = r2.c
            r0 = r0 & 8
            if (r0 == 0) goto L4a
            int r1 = r1 + 1
            if (r1 != r3) goto L4d
            r6 = r2
        L4a:
            X.0FK7 r2 = r2.f
            goto L3d
        L4d:
            if (r5 != 0) goto L58
            X.0FLp r5 = new X.0FLp
            r0 = 16
            X.0FK7[] r0 = new X.C0FK7[r0]
            r5.<init>(r0)
        L58:
            if (r6 == 0) goto L5e
            r5.LIZIZ(r6)
            r6 = r7
        L5e:
            r5.LIZIZ(r2)
            goto L4a
        L62:
            X.0FK7 r6 = X.C0FK2.LIZJ(r5)
            goto L69
        L67:
            if (r1 != r3) goto L62
        L69:
            if (r6 == 0) goto L6c
            goto L13
        L6c:
            int r0 = r4.d
            r0 = r0 & 8
            if (r0 == 0) goto L18
            X.0FK7 r4 = r4.f
            if (r4 == 0) goto L18
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0FL1.LIZ(androidx.compose.ui.node.LayoutNode, boolean):androidx.compose.ui.semantics.SemanticsNode");
    }
}
