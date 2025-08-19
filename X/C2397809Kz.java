package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Kz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2397809Kz {
    public final Function0<Integer> LIZ;
    public final C09L4 LIZIZ;
    public AbstractC2397309Ku LIZJ;
    public int LIZLLL;
    public int LJ;

    public C2397809Kz(Function0<Integer> rangeCallback, C09L4 action) {
        Intrinsics.checkNotNullParameter(rangeCallback, "rangeCallback");
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = rangeCallback;
        this.LIZIZ = action;
        this.LIZJ = C2397109Ks.LIZ;
        this.LIZLLL = -1;
    }
}
