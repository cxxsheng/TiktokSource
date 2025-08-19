package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ETT, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0ETT {
    public final List<Float> LIZ;
    public final List<C0FBA> LIZIZ;

    public C0ETT(int i) {
        this.LIZ = new ArrayList(i);
        this.LIZIZ = new ArrayList(i);
    }

    public final void LIZJ(int i) {
        while (((ArrayList) this.LIZ).size() < i) {
            ((ArrayList) this.LIZ).add(Float.valueOf(0.0f));
            List<C0FBA> list = this.LIZIZ;
            int i2 = C0FBA.LJIIIIZZ;
            ((ArrayList) list).add(new C0FBA(C0FBA.LJI));
        }
        while (((ArrayList) this.LIZ).size() > i) {
            CollectionsKt__MutableCollectionsKt.removeLast(this.LIZ);
            CollectionsKt__MutableCollectionsKt.removeLast(this.LIZIZ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0234  */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(int r20, java.util.List r21) {
        /*
            Method dump skipped, instructions count: 837
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ETT.LIZ(int, java.util.List):void");
    }

    public final void LIZIZ(C0ETT a, C0ETT b, float f) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        int iMin = Math.min(((ArrayList) a.LIZIZ).size(), ((ArrayList) b.LIZIZ).size());
        LIZJ(iMin);
        for (int i = 0; i < iMin; i++) {
            ((ArrayList) this.LIZIZ).set(i, new C0FBA(C0FB9.LJFF(f, ((C0FBA) ((ArrayList) a.LIZIZ).get(i)).LIZ, ((C0FBA) ((ArrayList) b.LIZIZ).get(i)).LIZ)));
            ((ArrayList) this.LIZ).set(i, Float.valueOf(C0ESY.LIZ(((Number) ((ArrayList) a.LIZ).get(i)).floatValue(), ((Number) ((ArrayList) b.LIZ).get(i)).floatValue(), f)));
        }
    }
}
