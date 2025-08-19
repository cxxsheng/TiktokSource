package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ccB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1022840ccB implements InterfaceC1022760cc3 {
    public final long LIZ;
    public final InterfaceC1022760cc3 LIZIZ;

    public C1022840ccB(long j, InterfaceC1022760cc3 next) {
        Intrinsics.checkNotNullParameter(next, "next");
        this.LIZ = j;
        this.LIZIZ = next;
    }

    @Override // X.InterfaceC1022760cc3
    public final void LIZ(final C1020630cYc model, final Aweme cacheAweme) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(cacheAweme, "cacheAweme");
        long j = this.LIZ;
        if (j <= 0) {
            this.LIZIZ.LIZ(model, cacheAweme);
            return;
        }
        C978530bSi c978530bSi = C978530bSi.LIZ;
        Runnable runnable = new Runnable() { // from class: X.0ccC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZIZ.LIZ(model, cacheAweme);
            }
        };
        c978530bSi.getClass();
        C978530bSi.LIZIZ(runnable, j);
    }
}
