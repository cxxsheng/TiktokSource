package X;

import androidx.compose.runtime.internal.ComposableLambdaImpl;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS584S0200000_8;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F3j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C388080F3j {
    public final InterfaceC388110F3m LIZ;
    public final Function0<C0F2J> LIZIZ;
    public final Map<Object, C388090F3k> LIZJ = new LinkedHashMap();

    public final Object LIZIZ(Object obj) {
        if (obj == null) {
            return null;
        }
        C388090F3k c388090F3k = (C388090F3k) ((LinkedHashMap) this.LIZJ).get(obj);
        if (c388090F3k != null) {
            return c388090F3k.LIZIZ;
        }
        C0F2J c0f2jInvoke = this.LIZIZ.invoke();
        int iLIZIZ = c0f2jInvoke.LIZIZ(obj);
        if (iLIZIZ == -1) {
            return null;
        }
        return c0f2jInvoke.LIZJ(iLIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C388080F3j(InterfaceC388110F3m interfaceC388110F3m, Function0<? extends C0F2J> function0) {
        this.LIZ = interfaceC388110F3m;
        this.LIZIZ = function0;
    }

    public final Function2<C0F5S, Integer, Unit> LIZ(int i, Object obj, Object obj2) {
        C388090F3k c388090F3k = (C388090F3k) ((LinkedHashMap) this.LIZJ).get(obj);
        if (c388090F3k != null && c388090F3k.LIZJ == i && Intrinsics.areEqual(c388090F3k.LIZIZ, obj2)) {
            ComposableLambdaImpl composableLambdaImpl = c388090F3k.LIZLLL;
            if (composableLambdaImpl == null) {
                ComposableLambdaImpl composableLambdaImpl2 = new ComposableLambdaImpl(1403994769, new ALambdaS584S0200000_8(c388090F3k.LJ, c388090F3k, 2), true);
                c388090F3k.LIZLLL = composableLambdaImpl2;
                return composableLambdaImpl2;
            }
            return composableLambdaImpl;
        }
        C388090F3k c388090F3k2 = new C388090F3k(this, i, obj, obj2);
        this.LIZJ.put(obj, c388090F3k2);
        ComposableLambdaImpl composableLambdaImpl3 = c388090F3k2.LIZLLL;
        if (composableLambdaImpl3 != null) {
            return composableLambdaImpl3;
        }
        ComposableLambdaImpl composableLambdaImpl4 = new ComposableLambdaImpl(1403994769, new ALambdaS584S0200000_8(this, c388090F3k2, 2), true);
        c388090F3k2.LIZLLL = composableLambdaImpl4;
        return composableLambdaImpl4;
    }
}
