package X;

import com.bytedance.memoryx.StringBuilderCache;
import io.github.alexzhirkevich.compottie.internal.animation.expressions.VariableType;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EXB, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EXB implements C0EWV {
    public final VariableType LIZ;
    public final String LIZIZ;
    public final C0EWV LIZJ;
    public final Function2<Object, Object, Object> LIZLLL;

    @Override // X.C0EWV
    public final Object LIZ(C0ET8<? extends Object> property, C0EX9 context, C0EV2 state) {
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(state, "state");
        Object objLIZ = this.LIZJ.LIZ(property, context, state);
        Object objLIZLLL = context.LIZLLL(this.LIZIZ);
        Function2<Object, Object, Object> function2 = this.LIZLLL;
        if (function2 != null) {
            if (objLIZLLL == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Cant modify ");
                sb.append(this.LIZIZ);
                sb.append(" as it is undefined");
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalStateException(strRelease);
            }
        } else {
            if (objLIZLLL != null && function2 != null) {
            }
            context.LIZJ(this.LIZIZ, objLIZ, this.LIZ);
            return objLIZ;
        }
        objLIZ = function2.invoke(objLIZLLL, objLIZ);
        context.LIZJ(this.LIZIZ, objLIZ, this.LIZ);
        return objLIZ;
    }

    public C0EXB(VariableType variableType, String variableName, C0EWV assignableValue, Function2<Object, Object, ? extends Object> function2) {
        Intrinsics.checkNotNullParameter(variableName, "variableName");
        Intrinsics.checkNotNullParameter(assignableValue, "assignableValue");
        this.LIZ = variableType;
        this.LIZIZ = variableName;
        this.LIZJ = assignableValue;
        this.LIZLLL = function2;
    }
}
