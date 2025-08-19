package X;

import androidx.core.math.MathUtils;
import com.ss.android.ugc.aweme.filter.FilterBean;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0S6L, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S6L {
    public static final Map<Integer, Float> LIZ = new LinkedHashMap();

    public static final float LIZ(FilterBean filterBean) {
        Intrinsics.checkNotNullParameter(filterBean, "<this>");
        Object objValueOf = ((LinkedHashMap) LIZ).get(Integer.valueOf(filterBean.getId()));
        if (objValueOf == null) {
            objValueOf = Float.valueOf(-1.0f);
        }
        return ((Number) objValueOf).floatValue();
    }

    public static final float LIZJ(FilterBean filterBean, InterfaceC713140RrR getter) {
        Intrinsics.checkNotNullParameter(filterBean, "<this>");
        Intrinsics.checkNotNullParameter(getter, "getter");
        return LIZIZ(filterBean, getter);
    }

    public static final float LIZIZ(FilterBean filterBean, InterfaceC713140RrR getter) {
        Intrinsics.checkNotNullParameter(filterBean, "<this>");
        Intrinsics.checkNotNullParameter(getter, "getter");
        if (filterBean.getFilterFolder() != null) {
            Map<Integer, Float> map = LIZ;
            Integer numValueOf = Integer.valueOf(filterBean.getId());
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            Object objValueOf = linkedHashMap.get(numValueOf);
            if (objValueOf == null) {
                objValueOf = Float.valueOf(getter.LIZ(filterBean));
                linkedHashMap.put(numValueOf, objValueOf);
            }
            float fFloatValue = ((Number) objValueOf).floatValue();
            if (fFloatValue < 0.0f) {
                return 0.0f;
            }
            return fFloatValue;
        }
        return 0.8f;
    }

    public static final float LIZLLL(FilterBean filterBean, InterfaceC718980S2b filterIntensityStore, InterfaceC713140RrR getter) {
        Intrinsics.checkNotNullParameter(filterBean, "<this>");
        Intrinsics.checkNotNullParameter(filterIntensityStore, "filterIntensityStore");
        Intrinsics.checkNotNullParameter(getter, "getter");
        return LJI(filterBean, filterIntensityStore.LIZIZ(filterBean, getter), getter);
    }

    public static final boolean LJFF(FilterBean filterBean, int i, String category) {
        Intrinsics.checkNotNullParameter(filterBean, "<this>");
        Intrinsics.checkNotNullParameter(category, "category");
        if (filterBean.getId() == i && Intrinsics.areEqual(filterBean.getCategoryKey(), category)) {
            return true;
        }
        return false;
    }

    public static final float LJI(FilterBean filterBean, int i, InterfaceC713140RrR getter) {
        double d;
        Intrinsics.checkNotNullParameter(filterBean, "<this>");
        Intrinsics.checkNotNullParameter(getter, "getter");
        float fLIZIZ = LIZIZ(filterBean, getter);
        if (fLIZIZ == 1.0f) {
            d = i / 100.0d;
        } else if (fLIZIZ <= 0.8f) {
            d = i * (fLIZIZ / 80.0d);
        } else {
            double d2 = fLIZIZ;
            double d3 = d2 / 80.0d;
            double d4 = (1.0d - d2) / 20.0d;
            if (i <= 80) {
                d = i * d3;
            } else {
                d = d2 + (d4 * (i - 80));
            }
        }
        return (float) d;
    }

    public static final int LJ(FilterBean filterBean, float f, InterfaceC713140RrR getter) {
        boolean z;
        int iRoundToInt;
        Intrinsics.checkNotNullParameter(filterBean, "<this>");
        Intrinsics.checkNotNullParameter(getter, "getter");
        float fLIZIZ = LIZIZ(filterBean, getter);
        if (fLIZIZ == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return MathUtils.clamp(MathKt__MathJVMKt.roundToInt(f * 100), 0, 100);
        }
        if (fLIZIZ <= 0.8f) {
            float f2 = f / (fLIZIZ / 80);
            if (Float.isNaN(f2)) {
                iRoundToInt = 0;
            } else {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(f2);
            }
            return MathUtils.clamp(iRoundToInt, 0, 100);
        }
        float f3 = 80;
        float f4 = fLIZIZ / f3;
        float f5 = (1.0f - fLIZIZ) / 20;
        if (f <= fLIZIZ) {
            return MathUtils.clamp(MathKt__MathJVMKt.roundToInt(f / f4), 0, 100);
        }
        return MathUtils.clamp(MathKt__MathJVMKt.roundToInt(f3 + ((f - fLIZIZ) / f5)), 0, 100);
    }
}
