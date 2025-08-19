package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Ov, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C879003Ov extends AbstractC886003Rn<Object> {
    public final C036U b;
    public final C03P5 c;
    public final String d;

    @Override // X.InterfaceC886503Rs
    public final InterfaceC885603Rj LJI() {
        return this.c;
    }

    @Override // X.InterfaceC886503Rs
    public final String LJII() {
        return this.d;
    }

    public C879003Ov(C03P5 selector, String key, C036U oldProvider) {
        Intrinsics.checkNotNullParameter(selector, "selector");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(oldProvider, "oldProvider");
        this.b = oldProvider;
        this.c = selector;
        this.d = key;
    }
}
