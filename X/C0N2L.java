package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N2L, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N2L implements C0N2M {
    public final InterfaceC589560Mxb a;
    public final int b;
    public final boolean c;
    public final int d;
    public final boolean e;

    @Override // X.C0N2M
    public final InterfaceC589560Mxb getGroup() {
        return this.a;
    }

    @Override // X.C0N2M
    public final int getPriority() {
        return this.b;
    }

    @Override // X.C0N2M
    public final int getZIndex() {
        return this.d;
    }

    @Override // X.C0N2M
    public final boolean isGlobal() {
        return this.c;
    }

    public C0N2L(C591610N2e group, int i, boolean z, int i2, String limitDesc, boolean z2) {
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(limitDesc, "limitDesc");
        this.a = group;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = z2;
    }
}
