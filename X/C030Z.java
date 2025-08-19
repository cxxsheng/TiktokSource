package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.030Z, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C030Z extends AbstractC886003Rn<Object> {
    public final String b;
    public final InterfaceC803402yD c;
    public final C8147030c d;
    public final String e;

    @Override // X.InterfaceC886503Rs
    public final InterfaceC885603Rj LJI() {
        return this.d;
    }

    @Override // X.InterfaceC886503Rs
    public final String LJII() {
        return this.e;
    }

    public C030Z(String key, InterfaceC803402yD oldProvider) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(oldProvider, "oldProvider");
        this.b = key;
        this.c = oldProvider;
        this.d = C8146030b.LIZ;
        this.e = key;
    }
}
