package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gjd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2344741Gjd {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;
    public int LJ;

    public C2344741Gjd(Function0<Unit> onScrollStart, Function0<Unit> onScrollEnd) {
        Intrinsics.checkNotNullParameter(onScrollStart, "onScrollStart");
        Intrinsics.checkNotNullParameter(onScrollEnd, "onScrollEnd");
        this.LIZ = onScrollStart;
        this.LIZIZ = onScrollEnd;
        this.LIZJ = -1;
        this.LJ = -1;
    }
}
