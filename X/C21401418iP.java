package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18iP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21401418iP implements InterfaceC374620Efh {
    public final boolean LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;

    public C21401418iP(boolean z, String requestId, boolean z2) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        this.LIZ = z;
        this.LIZIZ = requestId;
        this.LIZJ = z2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C21401418iP(boolean z, String str, int i) {
        boolean z2;
        str = (i & 2) != 0 ? "ad" : str;
        if ((i & 4) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this(z, str, z2);
    }
}
