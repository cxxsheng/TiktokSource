package X;

import android.os.SystemClock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GHp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2333981GHp {
    public final Function0<Unit> LIZ;
    public long LIZIZ;
    public final long LIZJ;
    public final boolean LIZLLL;
    public final C2333971GHo LJ;

    public C2333981GHp(Function0<Unit> action, C2333971GHo sourceLooper) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(sourceLooper, "sourceLooper");
        this.LIZ = action;
        this.LJ = sourceLooper;
        this.LIZJ = 0L;
        this.LIZIZ = SystemClock.uptimeMillis();
        this.LIZLLL = false;
    }

    public C2333981GHp(Function0<Unit> action, C2333971GHo sourceLooper, long j, boolean z) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(sourceLooper, "sourceLooper");
        this.LIZ = action;
        this.LJ = sourceLooper;
        this.LIZJ = j;
        this.LIZIZ = SystemClock.uptimeMillis() + j;
        this.LIZLLL = z;
    }
}
