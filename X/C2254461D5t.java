package X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D5t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2254461D5t {
    public String LIZ;
    public String LIZIZ;
    public C1D5Q LIZJ;
    public AbstractC2254421D5p LIZLLL;
    public final C2254521D5z LJ;
    public final C2254481D5v LJFF;

    public final void LIZIZ(C2254411D5o c2254411D5o) {
        Intrinsics.checkNotNullParameter(c2254411D5o, "<set-?>");
        this.LIZLLL = c2254411D5o;
    }

    public final void LIZ(Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        block.invoke(this.LJ);
    }

    public C2254461D5t(C2254481D5v frequencyConfig) {
        Intrinsics.checkNotNullParameter(frequencyConfig, "frequencyConfig");
        this.LJFF = frequencyConfig;
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZJ = C1D5R.LIZIZ;
        this.LIZLLL = C2254411D5o.LIZ;
        this.LJ = new C2254521D5z();
    }
}
