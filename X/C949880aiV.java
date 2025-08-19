package X;

import com.relax.relaxframework.EffectComputed;
import com.relax.relaxframework.WatcherState;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aiV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C949880aiV implements InterfaceC949930aia, InterfaceC949650ai8 {
    public final C949910aiY LIZ;
    public WatcherState LIZIZ;
    public ArrayList<InterfaceC949810aiO> LIZJ;
    public final Function0<Unit> LIZLLL;

    @Override // X.InterfaceC949930aia
    public final C949910aiY LJFF() {
        return this.LIZ;
    }

    public final void LIZIZ(EffectComputed signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        this.LIZ.LIZ(signal, this, true);
    }

    public C949880aiV(Function0<Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.LIZ = new C949910aiY();
        this.LIZIZ = WatcherState.Watching;
        this.LIZJ = C948920agx.LJIIJJI(new InterfaceC949810aiO[0]);
        this.LIZLLL = cb;
    }

    @Override // X.InterfaceC949650ai8
    public final void LIZ(EffectComputed signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        IntCompanionObject intCompanionObject = IntCompanionObject.INSTANCE;
        int iIndexOf = signal.LIZIZ().LIZ.indexOf(this);
        Intrinsics.checkNotNullParameter(intCompanionObject, "<this>");
        if (iIndexOf != -1) {
            signal.LIZ(iIndexOf);
        }
    }

    @Override // X.InterfaceC949930aia
    public final void LIZJ(InterfaceC949950aic from, boolean z, ArrayList<InterfaceC949650ai8> pendingWatchers) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(pendingWatchers, "pendingWatchers");
        if (this.LIZIZ == WatcherState.Watching) {
            this.LIZIZ = WatcherState.Pending;
            pendingWatchers.add(this);
        }
        C948920agx.LJIIJ(from, this.LIZJ);
    }
}
