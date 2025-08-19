package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ccs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1023270ccs implements InterfaceC1023240ccp {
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

    public C1023270ccs(String aid, String str) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZ = aid;
        this.LIZIZ = str;
        this.LIZJ = System.currentTimeMillis();
    }
}
