package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BHE, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BHE implements C1BHF {
    public C1BHF a;

    public C1BHE() {
        this(0);
    }

    public C1BHE(int i) {
        this.a = null;
    }

    @Override // X.InterfaceC1291400jbL
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final void LIZIZ(C1BH6 request, C1231910i3O chunkData) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chunkData, "chunkData");
        C1BHF c1bhf = this.a;
        if (c1bhf != null) {
            c1bhf.LIZIZ(request, chunkData);
        }
    }
}
