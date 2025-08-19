package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QOm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public class C673850QOm {
    public final List<Pair<Integer, Integer>> LIZ;
    public final /* synthetic */ AbstractC673860QOn LIZIZ;

    public final void LIZIZ() {
        this.LIZIZ.LIZLLL(this, 0L);
    }

    public C673850QOm(AbstractC673860QOn abstractC673860QOn, String inflateName) {
        Intrinsics.checkNotNullParameter(inflateName, "inflateName");
        this.LIZIZ = abstractC673860QOn;
        this.LIZ = new ArrayList();
    }

    public final void LIZ(int i, int i2) {
        ((ArrayList) this.LIZ).add(TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2)));
    }
}
