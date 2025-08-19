package X;

import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tJQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1664690tJQ {
    public final C1664670tJO LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public final HashSet<Integer> LIZLLL;

    public final int LIZ() {
        return this.LIZLLL.size();
    }

    public C1664690tJQ(C1664670tJO timer) {
        Intrinsics.checkNotNullParameter(timer, "timer");
        this.LIZ = timer;
        this.LIZIZ = false;
        this.LIZJ = false;
        this.LIZLLL = new HashSet<>();
    }
}
