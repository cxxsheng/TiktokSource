package X;

import Y.AObjectS490S0100000_8;
import io.github.alexzhirkevich.compottie.internal.layers.PrecompositionLayer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EUI, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EUI implements C0EVQ {
    public final Lazy LIZ;
    public final Lazy LIZIZ;
    public final /* synthetic */ PrecompositionLayer LIZJ;

    @Override // X.C0EVQ
    public final float getHeight() {
        return this.LIZJ.LJJIFFI;
    }

    @Override // X.C0EVQ
    public final String getName() {
        return this.LIZJ.LJJIIZI;
    }

    @Override // X.C0EVQ
    public final float getWidth() {
        return this.LIZJ.LJJI;
    }

    @Override // X.C0EVQ
    public final int LIZIZ() {
        List<? extends C0EUN> list = this.LIZJ.LJIL;
        if (list != null) {
            return ((ArrayList) list).size();
        }
        return 0;
    }

    @Override // X.C0EVQ
    public final Map<String, C0EUM> LIZJ() {
        return (Map) this.LIZ.getValue();
    }

    @Override // X.C0EVQ
    public final Map<Integer, C0EUM> LIZLLL() {
        return (Map) this.LIZIZ.getValue();
    }

    @Override // X.C0EVQ
    public final float getStartTime() {
        Float f = this.LIZJ.LJJIIJ;
        float fFloatValue = 0.0f;
        if (f == null) {
            return 0.0f;
        }
        float fFloatValue2 = f.floatValue();
        Float f2 = this.LIZJ.LJJIIJZLJL;
        if (f2 == null) {
            return 0.0f;
        }
        Float fValueOf = Float.valueOf(f2.floatValue() - fFloatValue2);
        if (fValueOf.floatValue() == 0.0f) {
            return 0.0f;
        }
        float fFloatValue3 = fValueOf.floatValue();
        Float f3 = this.LIZJ.LJJIIZ;
        if (f3 != null) {
            fFloatValue = f3.floatValue();
        }
        return fFloatValue / fFloatValue3;
    }

    @Override // X.C0EVQ
    public final float[] LIZ(C0EV2 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return C0EUT.LIZ(this.LIZJ, state);
    }

    public C0EUI(PrecompositionLayer precompositionLayer) {
        this.LIZJ = precompositionLayer;
        this.LIZ = LazyKt__LazyJVMKt.lazy(new AObjectS490S0100000_8(precompositionLayer, 22));
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new AObjectS490S0100000_8(precompositionLayer, 23));
    }
}
