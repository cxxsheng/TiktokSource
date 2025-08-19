package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wZh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1790100wZh extends AbstractC1790110wZi implements InterfaceC1790640waZ {
    public String LJFF;
    public long LJI;
    public long LJII;

    @Override // X.InterfaceC1790810waq
    public final boolean LJI() {
        return true;
    }

    @Override // X.AbstractC1790110wZi, X.InterfaceC1790810waq
    public final void LIZJ(C1790480waJ model) {
        Object obj;
        Double d;
        long jDoubleValue;
        Double d2;
        Intrinsics.checkNotNullParameter(model, "model");
        super.LIZJ(model);
        this.LJFF = model.LJ();
        Map<Object, Object> mapLIZ = model.LIZ();
        Object obj2 = null;
        if (mapLIZ != null) {
            obj = mapLIZ.get("time_limit");
        } else {
            obj = null;
        }
        if (obj instanceof Double) {
            d = (Double) obj;
        } else {
            d = null;
        }
        long jDoubleValue2 = 0;
        if (d != null) {
            jDoubleValue = (long) d.doubleValue();
        } else {
            jDoubleValue = 0;
        }
        this.LJI = jDoubleValue;
        Map<Object, Object> mapLIZ2 = model.LIZ();
        if (mapLIZ2 != null) {
            obj2 = mapLIZ2.get("count_limit");
        }
        if ((obj2 instanceof Double) && (d2 = (Double) obj2) != null) {
            jDoubleValue2 = (long) d2.doubleValue();
        }
        this.LJII = jDoubleValue2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:72:0x016e A[PHI: r16 r31 r32
      0x016e: PHI (r16v10 java.util.List) = (r16v9 java.util.List), (r16v11 java.util.List) binds: [B:66:0x015b, B:71:0x016c] A[DONT_GENERATE, DONT_INLINE]
      0x016e: PHI (r31v5 int) = (r31v3 int), (r31v7 int) binds: [B:66:0x015b, B:71:0x016c] A[DONT_GENERATE, DONT_INLINE]
      0x016e: PHI (r32v3 long) = (r32v2 long), (r32v5 long) binds: [B:66:0x015b, B:71:0x016c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.util.List] */
    @Override // X.InterfaceC1790640waZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(X.InterfaceC1791130wbM r39, X.InterfaceC1790950wb4 r40) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 653
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1790100wZh.LIZIZ(X.0wbM, X.0wb4):boolean");
    }
}
