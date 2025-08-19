package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ocx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1484600ocx extends C1449260nhx<InterfaceC317180COr> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1484600ocx(InterfaceC317180COr proxy) {
        super(proxy);
        Intrinsics.checkNotNullParameter(proxy, "proxy");
    }

    public final int LJIIIZ(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        return ((InterfaceC317180COr) this.LIZ).LIZLLL(userId);
    }

    public final boolean LJIIJ(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        return ((InterfaceC317180COr) this.LIZ).LJ(userId);
    }
}
