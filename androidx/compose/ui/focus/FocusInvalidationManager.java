package androidx.compose.ui.focus;

import X.InterfaceC372900Ecv;
import X.InterfaceC392560FKp;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS839S0100000_8;

/* loaded from: classes54.dex */
public final class FocusInvalidationManager {
    public final Function1<Function0<Unit>, Unit> LIZ;
    public final Set<FocusTargetNode> LIZIZ = new LinkedHashSet();
    public final Set<InterfaceC392560FKp> LIZJ = new LinkedHashSet();
    public final Set<InterfaceC372900Ecv> LIZLLL = new LinkedHashSet();
    public final Function0<Unit> LJ = new ALambdaS839S0100000_8(this, 38);

    /* JADX WARN: Multi-variable type inference failed */
    public FocusInvalidationManager(Function1<? super Function0<Unit>, Unit> function1) {
        this.LIZ = function1;
    }

    public final <T> void LIZ(Set<T> set, T t2) {
        if (set.add(t2) && this.LIZIZ.size() + this.LIZJ.size() + this.LIZLLL.size() == 1) {
            this.LIZ.invoke(this.LJ);
        }
    }
}
