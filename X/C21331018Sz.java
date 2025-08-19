package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Sz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21331018Sz implements C18T0 {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    @Override // X.C18T0
    public final C21330518Su LIZ(C21330618Sv interceptorContext) {
        Intrinsics.checkNotNullParameter(interceptorContext, "interceptorContext");
        return new C21330518Su(this.LIZ, this.LIZIZ, this.LIZJ);
    }

    public C21331018Sz(String type, int i, int i2, String reason) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = reason;
    }
}
