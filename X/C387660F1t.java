package X;

import androidx.compose.runtime.internal.ComposableLambdaImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;

/* renamed from: X.0F1t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C387660F1t implements C0F21 {
    public final Function1<Integer, Object> LIZ;
    public final Function2<InterfaceC388160F3r, Integer, C387630F1q> LIZIZ;
    public final Function1<Integer, Object> LIZJ;
    public final Function4<InterfaceC388150F3q, Integer, C0F5S, Integer, Unit> LIZLLL;

    @Override // X.C0F21
    public final Function1<Integer, Object> getKey() {
        return this.LIZ;
    }

    @Override // X.C0F21
    public final Function1<Integer, Object> getType() {
        return this.LIZJ;
    }

    public C387660F1t(Function1 function1, Function2 function2, Function1 function12, ComposableLambdaImpl composableLambdaImpl) {
        this.LIZ = function1;
        this.LIZIZ = function2;
        this.LIZJ = function12;
        this.LIZLLL = composableLambdaImpl;
    }
}
