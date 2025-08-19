package X;

import com.bytedance.memoryx.StringBuilderCache;
import io.github.alexzhirkevich.compottie.internal.animation.expressions.VariableType;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EX7, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EX7 implements C0EWV {
    public final String LIZ;
    public final VariableType LIZIZ;

    public C0EX7(String name, VariableType variableType) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = variableType;
    }

    @Override // X.C0EWV
    public final Object LIZ(C0ET8<? extends Object> property, C0EX9 context, C0EV2 state) {
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(state, "state");
        if (this.LIZIZ != null) {
            context.LIZJ(this.LIZ, Float.valueOf(0.0f), this.LIZIZ);
            return Unit.INSTANCE;
        }
        Object objLIZLLL = context.LIZLLL(this.LIZ);
        if (objLIZLLL != null) {
            return objLIZLLL;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Undefined variable: ");
        sb.append(this.LIZ);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }
}
