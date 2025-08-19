package X;

import io.github.alexzhirkevich.compottie.internal.animation.expressions.VariableType;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EXS, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EXS {
    public final String LIZ;
    public final List<C370340EXd> LIZIZ;
    public final C0EWV LIZJ;
    public final Map<String, Pair<VariableType, Object>> LIZLLL;

    public C0EXS(C0EXK body, String name, List parameters) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(body, "body");
        this.LIZ = name;
        this.LIZIZ = parameters;
        this.LIZJ = body;
        this.LIZLLL = new LinkedHashMap();
    }
}
