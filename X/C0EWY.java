package X;

import io.github.alexzhirkevich.compottie.internal.animation.expressions.VariableType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EWY, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EWY implements C0EWV, C0EWA<Object> {
    public final VariableType LIZ;

    public C0EWY(VariableType scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.LIZ = scope;
    }

    @Override // X.C0EWA
    public final C0EWV LIZIZ(String str, List<? extends C0EWV> list) {
        if (str == null) {
            return new C0EWV() { // from class: X.0EWW
                @Override // X.C0EWV
                public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                    Intrinsics.checkNotNullParameter(property, "property");
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(state, "state");
                    return C370390EXi.LIZ;
                }
            };
        }
        return new C0EX7(str, this.LIZ);
    }

    @Override // X.C0EWV
    public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(state, "state");
        return C370390EXi.LIZ;
    }
}
