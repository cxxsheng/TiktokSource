package androidx.compose.ui.semantics;

import X.C0FLM;
import X.C0FLQ;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;

/* loaded from: classes54.dex */
public final class SemanticsConfigurationKt {
    public static final <T> T LIZ(C0FLM c0flm, C0FLQ<T> c0flq) {
        AFLambdaS304S0000000_8 aFLambdaS304S0000000_8 = AFLambdaS304S0000000_8.get$arr$(57);
        T t2 = (T) ((LinkedHashMap) c0flm.a).get(c0flq);
        if (t2 == null) {
            return (T) aFLambdaS304S0000000_8.invoke();
        }
        return t2;
    }
}
