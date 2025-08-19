package X;

import androidx.compose.ui.node.NodeCoordinator;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FKA, reason: invalid class name */
/* loaded from: classes54.dex */
public abstract class C0FKA extends C0FK7 {
    public final int n = C0FK3.LJFF(this);
    public C0FK7 o;

    @Override // X.C0FK7
    public final void LJLLLLLL() {
        for (C0FK7 c0fk7 = this.o; c0fk7 != null; c0fk7 = c0fk7.f) {
            c0fk7.LJLLLLLL();
        }
        super.LJLLLLLL();
    }

    @Override // X.C0FK7
    public final void LJZL() {
        super.LJZL();
        for (C0FK7 c0fk7 = this.o; c0fk7 != null; c0fk7 = c0fk7.f) {
            c0fk7.LJZL();
        }
    }

    @Override // X.C0FK7
    public final void LL() {
        for (C0FK7 c0fk7 = this.o; c0fk7 != null; c0fk7 = c0fk7.f) {
            c0fk7.LL();
        }
        super.LL();
    }

    @Override // X.C0FK7
    public final void LLD() {
        super.LLD();
        for (C0FK7 c0fk7 = this.o; c0fk7 != null; c0fk7 = c0fk7.f) {
            c0fk7.LLD();
        }
    }

    @Override // X.C0FK7
    public final void LJLLLL() {
        super.LJLLLL();
        for (C0FK7 c0fk7 = this.o; c0fk7 != null; c0fk7 = c0fk7.f) {
            c0fk7.LLF(this.h);
            if (!c0fk7.f1548m) {
                c0fk7.LJLLLL();
            }
        }
    }

    @Override // X.C0FK7
    public final void LLF(NodeCoordinator nodeCoordinator) {
        this.h = nodeCoordinator;
        for (C0FK7 c0fk7 = this.o; c0fk7 != null; c0fk7 = c0fk7.f) {
            c0fk7.LLF(nodeCoordinator);
        }
    }

    public final void LLFF(C0FK7 c0fk7) {
        int i;
        C0FK7 c0fk72 = c0fk7.a;
        if (c0fk72 != c0fk7) {
            C0FK7 c0fk73 = c0fk7.e;
            if (c0fk72 == this.a && Intrinsics.areEqual(c0fk73, this)) {
                return;
            }
            "Cannot delegate to an already delegated node".toString();
            throw new IllegalStateException("Cannot delegate to an already delegated node");
        }
        if (!c0fk72.f1548m) {
            c0fk72.a = this.a;
            int i2 = this.c;
            int iLJI = C0FK3.LJI(c0fk72);
            c0fk72.c = iLJI;
            int i3 = this.c;
            int i4 = iLJI & 2;
            if (i4 != 0 && (i3 & 2) != 0 && !(this instanceof C0FI0)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: ");
                sb.append(this);
                sb.append("\nDelegate Node: ");
                sb.append(c0fk72);
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalStateException(strRelease);
            }
            c0fk72.f = this.o;
            this.o = c0fk72;
            c0fk72.e = this;
            int i5 = iLJI | i3;
            this.c = i5;
            if (i3 != i5) {
                C0FK7 c0fk74 = this.a;
                if (c0fk74 == this) {
                    this.d = i5;
                }
                if (this.f1548m) {
                    C0FK7 c0fk75 = this;
                    while (true) {
                        i5 |= c0fk75.c;
                        c0fk75.c = i5;
                        if (c0fk75 != c0fk74) {
                            c0fk75 = c0fk75.e;
                            if (c0fk75 == null) {
                                break;
                            }
                        } else {
                            C0FK7 c0fk76 = c0fk75.f;
                            if (c0fk76 != null) {
                                i = c0fk76.d;
                            } else {
                                i = 0;
                            }
                            int i6 = i5 | i;
                            while (c0fk75 != null) {
                                i6 |= c0fk75.c;
                                c0fk75.d = i6;
                                c0fk75 = c0fk75.e;
                            }
                        }
                    }
                }
            }
            if (this.f1548m) {
                if (i4 != 0 && (i2 & 2) == 0) {
                    C0FK5 c0fk5 = C0FK2.LJ(this).x;
                    this.a.LLF(null);
                    c0fk5.LJI();
                } else {
                    LLF(this.h);
                }
                c0fk72.LJLLLL();
                c0fk72.LL();
                C0FK3.LIZ(c0fk72);
                return;
            }
            return;
        }
        "Cannot delegate to an already attached node".toString();
        throw new IllegalStateException("Cannot delegate to an already attached node");
    }
}
