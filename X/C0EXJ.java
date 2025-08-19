package X;

import io.github.alexzhirkevich.compottie.internal.animation.expressions.ExpressionInterpreterImpl;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EXJ, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EXJ {
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0EXI] */
    public static C0EXI LIZ(final String expression) {
        Intrinsics.checkNotNullParameter(expression, "expression");
        return new C0ET7(expression) { // from class: X.0EXI
            public final C0EXH LIZ;
            public final C0EWV LIZIZ;

            {
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(expression, "expr");
                C0EXH c0exh = new C0EXH();
                this.LIZ = c0exh;
                try {
                    objCreateFailure = new ExpressionInterpreterImpl(expression, c0exh).LIZJ();
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                this.LIZIZ = (C0EWV) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C0ET7
            public final Object LIZ(C0ET8<?> c0et8, C0EV2 state) {
                C0EWV c0ewv;
                Object objLIZIZ;
                Object objLIZLLL;
                Intrinsics.checkNotNullParameter(c0et8, "<this>");
                Intrinsics.checkNotNullParameter(state, "state");
                if (((Boolean) state.LJIIJ.getValue()).booleanValue() && (c0ewv = this.LIZIZ) != null) {
                    try {
                        c0ewv.LIZ(c0et8, this.LIZ, state);
                        objLIZLLL = this.LIZ.LIZLLL("$bm_rt");
                    } catch (Throwable unused) {
                    }
                    if (objLIZLLL != null) {
                        objLIZIZ = C0EXJ.LIZIZ(objLIZLLL);
                    } else {
                        objLIZIZ = null;
                    }
                    this.LIZ.LJ();
                    if (objLIZIZ == null) {
                        return c0et8.LIZ(state);
                    }
                    return objLIZIZ;
                }
                return c0et8.LIZ(state);
            }
        };
    }

    public static final Object LIZIZ(Object obj) {
        if (obj instanceof Map) {
            return CollectionsKt___CollectionsKt.toList(((Map) obj).values());
        }
        if (obj instanceof C0EYM) {
            C0EYM c0eym = (C0EYM) obj;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(C0EYM.LIZLLL(c0eym.LIZ)), Float.valueOf(C0EYM.LJ(c0eym.LIZ))});
        }
        if (obj instanceof C0FBA) {
            C0FBA c0fba = (C0FBA) obj;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(C0FBA.LJI(c0fba.LIZ)), Float.valueOf(C0FBA.LJFF(c0fba.LIZ)), Float.valueOf(C0FBA.LIZLLL(c0fba.LIZ)), Float.valueOf(C0FBA.LIZJ(c0fba.LIZ))});
        }
        if (!(obj instanceof Object[])) {
            return obj;
        }
        return ArraysKt___ArraysKt.toList((Object[]) obj);
    }
}
