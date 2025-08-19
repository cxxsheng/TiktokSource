package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D68, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D68 implements C1D6A {
    public final C1D69 LIZ;
    public final C1D69 LIZIZ;

    @Override // X.C1D69
    public final boolean isAvailable() {
        if (this.LIZ.isAvailable() && this.LIZIZ.isAvailable()) {
            return true;
        }
        return false;
    }

    public C1D68(C1D69 originRule, C1D5L other) {
        Intrinsics.checkNotNullParameter(originRule, "originRule");
        Intrinsics.checkNotNullParameter(other, "other");
        this.LIZ = originRule;
        this.LIZIZ = other;
    }
}
