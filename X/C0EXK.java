package X;

import Y.AObjectS176S0300000_8;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EXK, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EXK implements C0EWV {
    public final List<C0EWV> LIZ;
    public final boolean LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C0EXK(List<? extends C0EWV> expressions, boolean z) {
        Intrinsics.checkNotNullParameter(expressions, "expressions");
        this.LIZ = expressions;
        this.LIZIZ = z;
    }

    @Override // X.C0EWV
    public final Object LIZ(C0ET8<? extends Object> property, C0EX9 context, C0EV2 state) {
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(state, "state");
        if (this.LIZIZ) {
            return context.LIZIZ(MapsKt__MapsKt.emptyMap(), new AObjectS176S0300000_8(this, property, state, 5));
        }
        return LIZJ(property, context, state);
    }

    public final Object LIZJ(C0ET8<? extends Object> c0et8, C0EX9 c0ex9, C0EV2 c0ev2) {
        if (this.LIZ.isEmpty()) {
            return C370390EXi.LIZ;
        }
        if (this.LIZ.size() > 1) {
            int size = this.LIZ.size() - 1;
            for (int i = 0; i < size; i++) {
                C0EWV c0ewv = this.LIZ.get(i);
                Object objLIZ = c0ewv.LIZ(c0et8, c0ex9, c0ev2);
                if (c0ewv instanceof C0EX5) {
                    return objLIZ;
                }
            }
        }
        return ((C0EWV) CollectionsKt___CollectionsKt.last((List) this.LIZ)).LIZ(c0et8, c0ex9, c0ev2);
    }
}
