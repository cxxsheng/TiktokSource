package X;

import com.bytedance.android.livesdk.dynamicstrategy.api.entity.NFA;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sA9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1620500sA9 {
    public static final AbstractC1439930nSu LIZ(C1619810s92 c1619810s92) {
        boolean z;
        Intrinsics.checkNotNullParameter(c1619810s92, "<this>");
        final String str = c1619810s92.LIZ;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        if (c1619810s92.LJFF == 6) {
            NFA nfa = c1619810s92.LJI;
            if (nfa == null) {
                return null;
            }
            int i = nfa.d;
            if (i != 2 && i != 3) {
                return null;
            }
            return new C1620490sA8(str, nfa);
        }
        final C1620580sAH c1620580sAH = c1619810s92.LJ;
        if (c1620580sAH == null) {
            return null;
        }
        switch (c1620580sAH.LIZ) {
            case 1:
                return new AbstractC1439930nSu<Long>() { // from class: X.0sAG
                    @Override // X.AbstractC1620380s9x
                    public final String LIZIZ() {
                        return str;
                    }

                    @Override // X.AbstractC1620380s9x
                    public final Object LIZ() {
                        return Long.valueOf(c1620580sAH.LIZIZ);
                    }
                };
            case 2:
                return new AbstractC1439930nSu<Double>() { // from class: X.0sAF
                    @Override // X.AbstractC1620380s9x
                    public final String LIZIZ() {
                        return str;
                    }

                    @Override // X.AbstractC1620380s9x
                    public final Object LIZ() {
                        return Double.valueOf(c1620580sAH.LIZLLL);
                    }
                };
            case 3:
                return new AbstractC1439930nSu<String>() { // from class: X.0sAJ
                    @Override // X.AbstractC1620380s9x
                    public final String LIZIZ() {
                        return str;
                    }

                    @Override // X.AbstractC1620380s9x
                    public final Object LIZ() {
                        String stringVal = c1620580sAH.LJ;
                        Intrinsics.checkNotNullExpressionValue(stringVal, "stringVal");
                        return stringVal;
                    }
                };
            case 4:
                return new AbstractC1439930nSu<Boolean>() { // from class: X.0sAK
                    @Override // X.AbstractC1620380s9x
                    public final String LIZIZ() {
                        return str;
                    }

                    @Override // X.AbstractC1620380s9x
                    public final Object LIZ() {
                        return Boolean.valueOf(c1620580sAH.LIZJ);
                    }
                };
            case 5:
                return new AbstractC1439930nSu<Map<String, ? extends String>>() { // from class: X.0sAA
                    @Override // X.AbstractC1620380s9x
                    public final String LIZIZ() {
                        return str;
                    }

                    @Override // X.AbstractC1620380s9x
                    public final Object LIZ() {
                        Map<String, String> mapVal = c1620580sAH.LJFF;
                        Intrinsics.checkNotNullExpressionValue(mapVal, "mapVal");
                        return mapVal;
                    }
                };
            case 6:
                return new AbstractC1439930nSu<List<? extends Long>>() { // from class: X.0sAC
                    @Override // X.AbstractC1620380s9x
                    public final String LIZIZ() {
                        return str;
                    }

                    @Override // X.AbstractC1620380s9x
                    public final Object LIZ() {
                        List<Long> longArrayVal = c1620580sAH.LJI;
                        Intrinsics.checkNotNullExpressionValue(longArrayVal, "longArrayVal");
                        return longArrayVal;
                    }
                };
            case 7:
                return new AbstractC1439930nSu<List<? extends String>>() { // from class: X.0sAD
                    @Override // X.AbstractC1620380s9x
                    public final String LIZIZ() {
                        return str;
                    }

                    @Override // X.AbstractC1620380s9x
                    public final Object LIZ() {
                        List<String> stringArrayVal = c1620580sAH.LJII;
                        Intrinsics.checkNotNullExpressionValue(stringArrayVal, "stringArrayVal");
                        return stringArrayVal;
                    }
                };
            case 8:
                return new AbstractC1439930nSu<List<? extends Boolean>>() { // from class: X.0sAE
                    @Override // X.AbstractC1620380s9x
                    public final String LIZIZ() {
                        return str;
                    }

                    @Override // X.AbstractC1620380s9x
                    public final Object LIZ() {
                        List<Boolean> booleanArrayVal = c1620580sAH.LJIIIIZZ;
                        Intrinsics.checkNotNullExpressionValue(booleanArrayVal, "booleanArrayVal");
                        return booleanArrayVal;
                    }
                };
            case 9:
                return new AbstractC1439930nSu<List<? extends Double>>() { // from class: X.0sAB
                    @Override // X.AbstractC1620380s9x
                    public final String LIZIZ() {
                        return str;
                    }

                    @Override // X.AbstractC1620380s9x
                    public final Object LIZ() {
                        List<Double> doubleArrayVal = c1620580sAH.LJIIIZ;
                        Intrinsics.checkNotNullExpressionValue(doubleArrayVal, "doubleArrayVal");
                        return doubleArrayVal;
                    }
                };
            default:
                return null;
        }
    }
}
