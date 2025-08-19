package X;

import Y.AObjectS75S0400000_8;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EVR, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EVR implements C0EWV {
    public final C0EWV LIZ;
    public final C0EWV LIZIZ;
    public final C0EWV LIZJ;
    public final boolean LIZLLL;
    public final float[] LJ;

    @Override // X.C0EWV
    public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(state, "state");
        C0EWV c0ewv = this.LIZJ;
        if ((!(c0ewv instanceof C0EWK)) && c0ewv != null) {
            Object objLIZ = c0ewv.LIZ(property, context, state);
            Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type kotlin.Number");
            return state.LJ(((Number) objLIZ).floatValue(), new AObjectS75S0400000_8(this, property, context, state, 1));
        }
        Object objLIZ2 = this.LIZ.LIZ(property, context, state);
        Intrinsics.checkNotNull(objLIZ2, "null cannot be cast to non-null type io.github.alexzhirkevich.compottie.internal.layers.Layer");
        return LIZJ((C0EUM) objLIZ2, this.LIZIZ.LIZ(property, context, state), state);
    }

    public final List<Number> LIZJ(C0EUM c0eum, Object obj, C0EV2 c0ev2) {
        float[] fArrLIZ = C0EUT.LIZ(c0eum, c0ev2);
        float[] fArrLIZ2 = c0ev2.LJIILIIL.LIZ(c0ev2);
        Object objLIZ = C0EXO.LIZ(obj, 0);
        Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type kotlin.Number");
        float fFloatValue = ((Number) objLIZ).floatValue();
        Object objLIZ2 = C0EXO.LIZ(obj, 1);
        Intrinsics.checkNotNull(objLIZ2, "null cannot be cast to non-null type kotlin.Number");
        long jLIZ = C0EX3.LIZ(fFloatValue, ((Number) objLIZ2).floatValue());
        if (this.LIZLLL) {
            C0EUV.LIZIZ(this.LJ, fArrLIZ);
            C0EUY.LIZIZ(fArrLIZ2);
            C0EUY.LJII(this.LJ, fArrLIZ2);
        } else {
            C0EUV.LIZIZ(this.LJ, fArrLIZ2);
            C0EUY.LIZIZ(fArrLIZ);
            C0EUY.LJII(this.LJ, fArrLIZ);
        }
        long jLIZJ = C0EUY.LIZJ(jLIZ, this.LJ);
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(C0EYM.LIZLLL(jLIZJ)), Float.valueOf(C0EYM.LJ(jLIZJ))});
    }

    public C0EVR(C0EWV layer, C0EWV point, C0EWV c0ewv, boolean z) {
        Intrinsics.checkNotNullParameter(layer, "layer");
        Intrinsics.checkNotNullParameter(point, "point");
        this.LIZ = layer;
        this.LIZIZ = point;
        this.LIZJ = c0ewv;
        this.LIZLLL = z;
        this.LJ = C0EUY.LIZ();
    }
}
