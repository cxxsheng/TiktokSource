package androidx.compose.foundation.lazy.layout;

import X.C02D6;
import X.C0F5S;
import X.C0FAC;
import X.C0FAJ;
import X.C1IOV;
import X.C385290Ewu;
import X.C385940Exx;
import X.C385960Exz;
import X.C388910F6o;
import X.InterfaceC388110F3m;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.saveable.SaveableStateRegistryKt;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS77S0301000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;

/* loaded from: classes54.dex */
public final class LazySaveableStateHolder implements C0FAC, InterfaceC388110F3m {
    public static final /* synthetic */ int LIZLLL = 0;
    public final C0FAC LIZ;
    public final ParcelableSnapshotMutableState LIZIZ;
    public final Set<Object> LIZJ;

    @Override // X.C0FAC
    public final boolean LIZ(Object obj) {
        return this.LIZ.LIZ(obj);
    }

    @Override // X.C0FAC
    public final C0FAJ LIZJ(String str, Function0<? extends Object> function0) {
        return this.LIZ.LIZJ(str, function0);
    }

    @Override // X.C0FAC
    public final Object LIZLLL(String str) {
        return this.LIZ.LIZLLL(str);
    }

    @Override // X.C0FAC
    public final Map<String, List<Object>> LJFF() {
        InterfaceC388110F3m interfaceC388110F3m = (InterfaceC388110F3m) this.LIZIZ.getValue();
        if (interfaceC388110F3m != null) {
            Iterator<Object> it = this.LIZJ.iterator();
            while (it.hasNext()) {
                interfaceC388110F3m.LIZIZ(it.next());
            }
        }
        return this.LIZ.LJFF();
    }

    @Override // X.InterfaceC388110F3m
    public final void LIZIZ(Object obj) {
        InterfaceC388110F3m interfaceC388110F3m = (InterfaceC388110F3m) this.LIZIZ.getValue();
        if (interfaceC388110F3m != null) {
            interfaceC388110F3m.LIZIZ(obj);
        } else {
            "null wrappedHolder".toString();
            throw new IllegalArgumentException("null wrappedHolder");
        }
    }

    public LazySaveableStateHolder(C0FAC c0fac, Map<String, ? extends List<? extends Object>> map) {
        ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(c0fac, 30);
        C385940Exx c385940Exx = SaveableStateRegistryKt.LIZ;
        this.LIZ = new C02D6(map, aLambdaS892S0100000_8);
        C388910F6o.LJIILIIL();
        this.LIZIZ = C388910F6o.LJ(null, C385960Exz.LIZ);
        this.LIZJ = new LinkedHashSet();
    }

    @Override // X.InterfaceC388110F3m
    public final void LJ(Object obj, Function2<? super C0F5S, ? super Integer, Unit> function2, C0F5S c0f5s, int i) {
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-697180401);
        InterfaceC388110F3m interfaceC388110F3m = (InterfaceC388110F3m) this.LIZIZ.getValue();
        if (interfaceC388110F3m != null) {
            interfaceC388110F3m.LJ(obj, function2, composerImplLJIJJLI, (i & 112) | 520);
            C385290Ewu.LIZIZ(obj, new ALambdaS481S0200000_8(this, obj, 19), composerImplLJIJJLI);
            C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
            if (c1iovLJJJJJL != null) {
                c1iovLJJJJJL.LIZLLL = new ALambdaS77S0301000_8(this, (LazySaveableStateHolder) obj, (Object) function2, (Function2<? super C0F5S, ? super Integer, Unit>) i, 1);
                return;
            }
            return;
        }
        "null wrappedHolder".toString();
        throw new IllegalArgumentException("null wrappedHolder");
    }
}
