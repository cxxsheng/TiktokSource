package X;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nUT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1440900nUT {
    public final int LIZ;
    public final AbstractC1441160nUt LIZIZ;
    public final List<C1441220nUz> LIZJ;
    public final Function0<Long> LIZLLL;
    public final int LJ;

    public final String toString() {
        return C1233504lO.LIZ(this.LIZ);
    }

    public C1440900nUT(int i, AbstractC1441160nUt repository, List<C1441220nUz> outList, Function0<Long> getUserCountMethod, int i2) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(outList, "outList");
        Intrinsics.checkNotNullParameter(getUserCountMethod, "getUserCountMethod");
        this.LIZ = i;
        this.LIZIZ = repository;
        this.LIZJ = outList;
        this.LIZLLL = getUserCountMethod;
        this.LJ = i2;
    }
}
