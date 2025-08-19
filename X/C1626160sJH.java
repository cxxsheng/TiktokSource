package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sJH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1626160sJH {
    public final int LIZ;
    public final C1626430sJi LIZIZ;
    public final C1626380sJd LIZJ;
    public final C1626420sJh LIZLLL;
    public final C1626240sJP LJ;
    public String LJFF;
    public Function0<Unit> LJI;

    public C1626160sJH(int i, C1626430sJi failCallback, C1626380sJd animCallback, C1626420sJh lifeCycleCallback, C1626240sJP hideReasonCallback) {
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        Intrinsics.checkNotNullParameter(animCallback, "animCallback");
        Intrinsics.checkNotNullParameter(lifeCycleCallback, "lifeCycleCallback");
        Intrinsics.checkNotNullParameter(hideReasonCallback, "hideReasonCallback");
        this.LIZ = i;
        this.LIZIZ = failCallback;
        this.LIZJ = animCallback;
        this.LIZLLL = lifeCycleCallback;
        this.LJ = hideReasonCallback;
        this.LJFF = null;
    }
}
