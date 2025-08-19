package X;

import com.ss.android.ugc.aweme.prefetch.newsdk.PrefetchType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fo1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2321981Fo1 {
    public final String LIZ;
    public final InterfaceC2321971Fo0 LIZIZ;
    public C1016700cSH LIZJ;
    public Throwable LIZLLL;
    public long LJ;
    public Long LJFF;
    public long LJI;

    public C2321981Fo1(String prefetchKey, InterfaceC2321971Fo0 config, long j) {
        PrefetchType prefetchType = PrefetchType.INTERCEPTOR_PREFETCH;
        Intrinsics.checkNotNullParameter(prefetchKey, "prefetchKey");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(prefetchType, "prefetchType");
        this.LIZ = prefetchKey;
        this.LIZIZ = config;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = j;
        this.LJFF = null;
        this.LJI = -1L;
    }
}
