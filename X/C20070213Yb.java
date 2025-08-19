package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Yb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20070213Yb extends C13YX<InterfaceC20071413Yn> {
    public final InterfaceC20071413Yn d;

    @Override // X.InterfaceC788800UqB
    public final String LJJJJZI() {
        return "FrameCallback";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20070213Yb(C14BE callback) {
        super(callback, true);
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.d = callback;
    }
}
