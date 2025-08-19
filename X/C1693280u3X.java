package X;

import android.content.Context;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u3X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1693280u3X {
    public final C1695330u6q LIZ;
    public final String LIZIZ;
    public Context LIZJ;
    public C1CZH LIZLLL;
    public Map<String, String> LJ;

    public final C1693290u3Y LIZ() {
        C1693290u3Y c1693290u3Y = new C1693290u3Y();
        C1695330u6q c1695330u6q = this.LIZ;
        Intrinsics.checkNotNullParameter(c1695330u6q, "<set-?>");
        c1693290u3Y.LIZ = c1695330u6q;
        String str = this.LIZIZ;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c1693290u3Y.LIZIZ = str;
        c1693290u3Y.LIZJ = this.LIZJ;
        c1693290u3Y.LIZLLL = this.LIZLLL;
        c1693290u3Y.LJ = this.LJ;
        return c1693290u3Y;
    }

    public C1693280u3X(C1695330u6q paymentData, String entry) {
        Intrinsics.checkNotNullParameter(paymentData, "paymentData");
        Intrinsics.checkNotNullParameter(entry, "entry");
        this.LIZ = paymentData;
        this.LIZIZ = entry;
    }
}
