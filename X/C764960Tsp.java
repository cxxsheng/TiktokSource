package X;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tsp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764960Tsp {
    public final C764950Tso LIZ;
    public final C764970Tsq LIZIZ;
    public C764980Tsr LIZJ;
    public final int LIZLLL;

    public C764960Tsp(ArrayList<C756210Tei> stageOrder, int i) {
        Intrinsics.checkNotNullParameter(stageOrder, "stageOrder");
        this.LIZLLL = i;
        Iterator<C756210Tei> it = stageOrder.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            i2 += it.next().LIZIZ;
        }
        if (i2 == this.LIZLLL) {
            C764950Tso c764950Tso = new C764950Tso(stageOrder);
            this.LIZ = c764950Tso;
            this.LIZIZ = new C764970Tsq(c764950Tso);
            this.LIZJ = new C764980Tsr(0.0f, 0, stageOrder.get(0).LIZ);
            return;
        }
        throw new RuntimeException("ProgressCalculator totalProgress not equal");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZ(float r9, java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C764960Tsp.LIZ(float, java.lang.Object):int");
    }
}
