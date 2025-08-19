package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o7E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1464930o7E implements InterfaceC1464970o7I {
    public final C1463530o4y LIZ;

    @Override // X.InterfaceC1464970o7I
    public final C1463530o4y LIZ() {
        C1463530o4y c1463530o4y = this.LIZ;
        Intrinsics.checkNotNull(c1463530o4y, "null cannot be cast to non-null type T of com.bytedance.android.livesdk.revenue.broadcast.RevInteractItemImpl.asInteractItem");
        return c1463530o4y;
    }

    public C1464930o7E(C1463530o4y original) {
        Intrinsics.checkNotNullParameter(original, "original");
        this.LIZ = original;
    }
}
