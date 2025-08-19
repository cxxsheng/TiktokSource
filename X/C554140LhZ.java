package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LhZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C554140LhZ implements InterfaceC1023240ccp {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;

    @Override // X.InterfaceC1023240ccp
    public final long createTime() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1023240ccp
    public final String id() {
        return this.LIZ;
    }

    public C554140LhZ(String awemeId, String str) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        this.LIZ = awemeId;
        this.LIZIZ = str;
        this.LIZJ = System.currentTimeMillis();
    }
}
