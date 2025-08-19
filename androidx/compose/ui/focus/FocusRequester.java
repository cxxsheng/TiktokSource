package androidx.compose.ui.focus;

import X.C0FK2;
import X.C0FK7;
import X.C0FKA;
import X.C392650FKy;
import X.C392820FLp;
import X.InterfaceC373050EdA;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;

/* loaded from: classes54.dex */
public final class FocusRequester {
    public static final FocusRequester LIZIZ = new FocusRequester();
    public static final FocusRequester LIZJ = new FocusRequester();
    public final C392820FLp<InterfaceC373050EdA> LIZ = new C392820FLp<>(new InterfaceC373050EdA[16]);

    public final boolean LIZ() {
        boolean z;
        boolean zLJ;
        boolean z2 = false;
        if (this != LIZIZ) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (this != LIZJ) {
                if (this.LIZ.LJIIJ()) {
                    C392820FLp<InterfaceC373050EdA> c392820FLp = this.LIZ;
                    int i = c392820FLp.c;
                    if (i > 0) {
                        InterfaceC373050EdA[] interfaceC373050EdAArr = c392820FLp.a;
                        int i2 = 0;
                        z2 = false;
                        do {
                            InterfaceC373050EdA interfaceC373050EdA = interfaceC373050EdAArr[i2];
                            if (interfaceC373050EdA.getNode().f1548m) {
                                C392820FLp c392820FLp2 = new C392820FLp(new C0FK7[16]);
                                C0FK7 c0fk7 = interfaceC373050EdA.getNode().f;
                                if (c0fk7 == null) {
                                    C0FK2.LIZ(c392820FLp2, interfaceC373050EdA.getNode());
                                } else {
                                    c392820FLp2.LIZIZ(c0fk7);
                                }
                                while (true) {
                                    if (!c392820FLp2.LJIIJ()) {
                                        break;
                                    }
                                    C0FK7 c0fk7LIZJ = (C0FK7) c392820FLp2.LJIIL(c392820FLp2.c - 1);
                                    if ((c0fk7LIZJ.d & 1024) == 0) {
                                        C0FK2.LIZ(c392820FLp2, c0fk7LIZJ);
                                    } else {
                                        while (true) {
                                            if ((c0fk7LIZJ.c & 1024) != 0) {
                                                C392820FLp c392820FLp3 = null;
                                                do {
                                                    if (c0fk7LIZJ instanceof FocusTargetNode) {
                                                        FocusTargetNode focusTargetNode = (FocusTargetNode) c0fk7LIZJ;
                                                        if (focusTargetNode.LLFF().LIZ) {
                                                            zLJ = C392650FKy.LJI(focusTargetNode);
                                                        } else {
                                                            zLJ = TwoDimensionalFocusSearchKt.LJ(focusTargetNode, 7, AFLambdaS360S0000000_8.get$arr$(61));
                                                        }
                                                        if (zLJ) {
                                                            z2 = true;
                                                            break;
                                                        }
                                                    } else if ((c0fk7LIZJ.c & 1024) != 0 && (c0fk7LIZJ instanceof C0FKA)) {
                                                        int i3 = 0;
                                                        for (C0FK7 c0fk72 = ((C0FKA) c0fk7LIZJ).o; c0fk72 != null; c0fk72 = c0fk72.f) {
                                                            if ((c0fk72.c & 1024) != 0) {
                                                                i3++;
                                                                if (i3 == 1) {
                                                                    c0fk7LIZJ = c0fk72;
                                                                } else {
                                                                    if (c392820FLp3 == null) {
                                                                        c392820FLp3 = new C392820FLp(new C0FK7[16]);
                                                                    }
                                                                    if (c0fk7LIZJ != null) {
                                                                        c392820FLp3.LIZIZ(c0fk7LIZJ);
                                                                        c0fk7LIZJ = null;
                                                                    }
                                                                    c392820FLp3.LIZIZ(c0fk72);
                                                                }
                                                            }
                                                        }
                                                        if (i3 == 1) {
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
                                i2++;
                            } else {
                                "visitChildren called on an unattached node".toString();
                                throw new IllegalStateException("visitChildren called on an unattached node");
                            }
                        } while (i2 < i);
                    }
                    return z2;
                }
                "\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n".toString();
                throw new IllegalStateException("\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
            }
            "\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n".toString();
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
        }
        "\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n".toString();
        throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
    }
}
