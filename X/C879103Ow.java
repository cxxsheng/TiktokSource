package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Ow, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C879103Ow extends AbstractC886003Rn<Object> {
    public final C036U b;
    public final C879303Oy c;
    public final String d;

    @Override // X.InterfaceC886503Rs
    public final InterfaceC885603Rj LJI() {
        return this.c;
    }

    @Override // X.InterfaceC886503Rs
    public final String LJII() {
        return this.d;
    }

    public C879103Ow(C879303Oy selector, String key, C036U oldProvider) {
        Intrinsics.checkNotNullParameter(selector, "selector");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(oldProvider, "oldProvider");
        this.b = oldProvider;
        this.c = selector;
        this.d = key;
    }
}
