package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LkB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C555760LkB extends C552290Lea {
    public final C552230LeU LIZIZ;
    public final C555770LkC LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C555760LkB(C552230LeU retryConfig, C552270LeY c552270LeY, C555770LkC requestPoolConfig, boolean z, boolean z2, int i) {
        C552270LeY fastRefreshConfig = c552270LeY;
        retryConfig = (i & 1) != 0 ? new C552230LeU(0, false, 15) : retryConfig;
        fastRefreshConfig = (i & 2) != 0 ? new C552270LeY(false, 0, 0L, false, 15) : fastRefreshConfig;
        requestPoolConfig = (i & 4) != 0 ? new C555770LkC(false) : requestPoolConfig;
        z = (i & 8) != 0 ? false : z;
        z2 = (i & 16) != 0 ? false : z2;
        Intrinsics.checkNotNullParameter(retryConfig, "retryConfig");
        Intrinsics.checkNotNullParameter(fastRefreshConfig, "fastRefreshConfig");
        Intrinsics.checkNotNullParameter(requestPoolConfig, "requestPoolConfig");
        super(fastRefreshConfig);
        this.LIZIZ = retryConfig;
        this.LIZJ = requestPoolConfig;
        this.LIZLLL = z;
        this.LJ = z2;
    }
}
