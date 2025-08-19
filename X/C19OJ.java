package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19OJ, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19OJ {
    public final long LIZ;
    public final Runnable LIZIZ;
    public final Runnable LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public long LJFF;

    public final void LIZ() {
        if (this.LIZLLL) {
            return;
        }
        long j = this.LJFF;
        if (j >= this.LIZ) {
            this.LIZLLL = true;
            this.LIZIZ.run();
        } else if (!this.LJ && j >= 13000) {
            this.LJ = true;
            this.LIZJ.run();
        }
    }

    public C19OJ(long j, C19OD itemCompleteCallback, C19OH tipCallback) {
        Intrinsics.checkNotNullParameter(itemCompleteCallback, "itemCompleteCallback");
        Intrinsics.checkNotNullParameter(tipCallback, "tipCallback");
        this.LIZ = j;
        this.LIZIZ = itemCompleteCallback;
        this.LIZJ = tipCallback;
    }
}
