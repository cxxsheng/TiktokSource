package X;

import io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.random.OpSmoothKt$smooth$1$sampleValue$1;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.time.Duration;

/* renamed from: X.0EWN, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EWN {
    public static final Object LIZ(float f, int i, C0EV2 state, C0ET8 c0et8) {
        if ((c0et8 instanceof C0EX1) && i > 1) {
            float f2 = f / 2.0f;
            C0EWK.LIZ.getClass();
            Intrinsics.checkNotNullParameter(state, "state");
            float fM3359getInWholeMillisecondsimpl = Duration.m3359getInWholeMillisecondsimpl(state.LIZLLL()) / 1000.0f;
            float f3 = fM3359getInWholeMillisecondsimpl - f2;
            float f4 = (fM3359getInWholeMillisecondsimpl + f2) - f3;
            Object objValueOf = null;
            int i2 = 0;
            do {
                Object objLJ = state.LJ((i2 * f4) + f3, new OpSmoothKt$smooth$1$sampleValue$1(c0et8));
                if ((objValueOf == null || (objValueOf instanceof Number)) && (objLJ instanceof Number)) {
                    if (objValueOf != null) {
                        objLJ = Float.valueOf(((Number) objValueOf).floatValue() + ((Number) objLJ).floatValue());
                    }
                    objValueOf = objLJ;
                } else if ((objValueOf == null || (objValueOf instanceof List)) && (objLJ instanceof List)) {
                    if (objValueOf == null) {
                        objValueOf = CollectionsKt___CollectionsKt.toMutableList((Collection) objLJ);
                    } else {
                        TypeIntrinsics.asMutableList(objValueOf);
                        List list = (List) objLJ;
                        int size = ((Collection) objValueOf).size();
                        for (int i3 = 0; i3 < size; i3++) {
                            List list2 = (List) objValueOf;
                            list2.set(i3, Float.valueOf(((Number) list2.get(i3)).floatValue() + ((Number) list.get(i3)).floatValue()));
                        }
                    }
                }
                i2++;
            } while (i2 < i);
            if (objValueOf instanceof Number) {
                objValueOf = Float.valueOf(((Number) objValueOf).floatValue() / i);
            } else if (TypeIntrinsics.isMutableList(objValueOf)) {
                Intrinsics.checkNotNull(objValueOf, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Float>");
                TypeIntrinsics.asMutableList(objValueOf);
                List list3 = (List) objValueOf;
                int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(list3);
                for (int i4 = 0; i4 < lastIndex; i4++) {
                    list3.set(i4, Float.valueOf(((Number) list3.get(i4)).floatValue() / i));
                }
            }
            Intrinsics.checkNotNull(objValueOf);
            return objValueOf;
        }
        return c0et8.LIZ(state);
    }
}
