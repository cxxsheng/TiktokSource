package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fuk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2326151Fuk implements InterfaceC2325031Fsw {
    public final String LIZ;
    public final C2325001Fst LIZIZ;

    @Override // X.InterfaceC2325031Fsw
    public final String LIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2325031Fsw
    public final C2325001Fst LIZIZ() {
        return this.LIZIZ;
    }

    public C2326151Fuk(String monitorKey) {
        Intrinsics.checkNotNullParameter(monitorKey, "monitorKey");
        this.LIZ = monitorKey;
        this.LIZIZ = new C2325001Fst();
    }
}
