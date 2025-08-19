package X;

import Y.AObjectS490S0100000_8;
import com.bytedance.memoryx.StringBuilderCache;
import io.github.alexzhirkevich.compottie.internal.animation.expressions.VariableType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EXF, reason: invalid class name */
/* loaded from: classes54.dex */
public abstract class C0EXF implements C0EX9 {
    public final Map<String, Pair<VariableType, Object>> LIZ = new LinkedHashMap();
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new AObjectS490S0100000_8(this, 58));

    @Override // X.C0EX9
    public Object LIZLLL(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Pair pair = (Pair) ((LinkedHashMap) this.LIZ).get(name);
        if (pair != null) {
            return pair.getSecond();
        }
        return null;
    }

    @Override // X.C0EX9
    public final Object LIZIZ(Map<String, ? extends Pair<? extends VariableType, ? extends Object>> extraVariables, Function1<? super C0EX9, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(extraVariables, "extraVariables");
        Intrinsics.checkNotNullParameter(block, "block");
        ((LinkedHashMap) ((C0EXF) this.LIZIZ.getValue()).LIZ).clear();
        for (Map.Entry<String, ? extends Pair<? extends VariableType, ? extends Object>> entry : extraVariables.entrySet()) {
            String key = entry.getKey();
            Pair<? extends VariableType, ? extends Object> value = entry.getValue();
            ((C0EXF) this.LIZIZ.getValue()).LIZJ(key, value.getSecond(), value.getFirst());
        }
        return block.invoke(this.LIZIZ.getValue());
    }

    @Override // X.C0EX9
    public void LIZJ(String name, Object value, VariableType variableType) {
        Object first;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        if (variableType == null) {
            if (this.LIZ.containsKey(name)) {
                Pair pair = (Pair) ((LinkedHashMap) this.LIZ).get(name);
                if (pair != null) {
                    first = pair.getFirst();
                } else {
                    first = null;
                }
                if (first == VariableType.Const) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("TypeError: Assignment to constant variable ('");
                    sb.append(name);
                    sb.append("')");
                    String strRelease = StringBuilderCache.release(sb);
                    strRelease.toString();
                    throw new IllegalStateException(strRelease);
                }
            } else {
                C0EXO.LIZJ(name, null);
                throw null;
            }
        } else if (this.LIZ.containsKey(name)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Identifier '");
            sb2.append(name);
            sb2.append("' is already declared");
            String strRelease2 = StringBuilderCache.release(sb2);
            strRelease2.toString();
            throw new IllegalStateException(strRelease2);
        }
        Map<String, Pair<VariableType, Object>> map = this.LIZ;
        Object first2 = variableType;
        if (variableType == null) {
            Pair pair2 = (Pair) ((LinkedHashMap) map).get(name);
            if (pair2 != null) {
                first2 = pair2.getFirst();
            } else {
                first2 = null;
            }
        }
        Intrinsics.checkNotNull(first2);
        map.put(name, TuplesKt.to(first2, value));
    }
}
