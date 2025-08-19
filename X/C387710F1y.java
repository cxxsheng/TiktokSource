package X;

import androidx.compose.runtime.internal.ComposableLambdaImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;

/* renamed from: X.0F1y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C387710F1y implements C0F21 {
    public final Function1<Integer, Object> LIZ;
    public final Function1<Integer, Object> LIZIZ;
    public final Function1<Integer, C385750Exe> LIZJ;
    public final Function4<InterfaceC385770Exg, Integer, C0F5S, Integer, Unit> LIZLLL;

    @Override // X.C0F21
    public final Function1<Integer, Object> getKey() {
        return this.LIZ;
    }

    @Override // X.C0F21
    public final Function1<Integer, Object> getType() {
        return this.LIZIZ;
    }

    public C387710F1y(Function1 function1, Function1 function12, Function1 function13, ComposableLambdaImpl composableLambdaImpl) {
        this.LIZ = function1;
        this.LIZIZ = function12;
        this.LIZJ = function13;
        this.LIZLLL = composableLambdaImpl;
    }
}
