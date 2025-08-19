package androidx.compose.runtime.snapshots;

import X.C0FR4;
import X.C0FR5;
import X.C0FRE;
import X.C0FRI;
import X.C387380F0r;
import X.InterfaceC371120Ea3;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;

/* loaded from: classes54.dex */
public final class GlobalSnapshot extends C0FR5 {
    @Override // X.C0FR5, X.C0FR4
    public final void LJIIL() {
        SnapshotKt.LIZIZ();
    }

    @Override // X.C0FR5, X.C0FR4
    public final void LJIIJ() {
        C0FRI.LIZ();
        throw null;
    }

    @Override // X.C0FR5, X.C0FR4
    public final void LJIIJJI() {
        C0FRI.LIZ();
        throw null;
    }

    @Override // X.C0FR5
    public final C0FRE LJIJJLI() {
        "Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot".toString();
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }

    @Override // X.C0FR5, X.C0FR4
    public final void LIZJ() {
        synchronized (SnapshotKt.LIZJ) {
            int i = this.LIZLLL;
            if (i >= 0) {
                SnapshotKt.LJIJ(i);
                this.LIZLLL = -1;
            }
        }
    }

    @Override // X.C0FR5, X.C0FR4
    public final C0FR4 LJIJI(Function1<Object, Unit> function1) {
        ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(function1, (Function1<? super InterfaceC371120Ea3, C387380F0r>) 51);
        Function1<SnapshotIdSet, Unit> function12 = SnapshotKt.LIZ;
        return (C0FR4) SnapshotKt.LIZ(new ALambdaS892S0100000_8(aLambdaS892S0100000_8, (Function1<? super InterfaceC371120Ea3, C387380F0r>) 52));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GlobalSnapshot(int i, SnapshotIdSet snapshotIdSet) {
        Function1<Object, Unit> function1;
        synchronized (SnapshotKt.LIZJ) {
            final List<? extends Function1<Object, Unit>> list = SnapshotKt.LJIIIIZZ;
            function1 = (Function1) CollectionsKt___CollectionsKt.singleOrNull((List) list);
            function1 = function1 == null ? new Function1<Object, Unit>() { // from class: androidx.compose.runtime.snapshots.GlobalSnapshot$1$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                    List<Function1<Object, Unit>> list2 = list;
                    int size = list2.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        list2.get(i2).invoke(obj);
                    }
                    return Unit.INSTANCE;
                }
            } : function1;
        }
        super(i, snapshotIdSet, null, function1);
    }

    @Override // X.C0FR5
    public final C0FR5 LJJIII(Function1<Object, Unit> function1, Function1<Object, Unit> function12) {
        ALambdaS481S0200000_8 aLambdaS481S0200000_8 = new ALambdaS481S0200000_8(function1, function12, (Function1<Object, Unit>) 26);
        Function1<SnapshotIdSet, Unit> function13 = SnapshotKt.LIZ;
        return (C0FR5) ((C0FR4) SnapshotKt.LIZ(new ALambdaS892S0100000_8(aLambdaS481S0200000_8, (Function1<? super InterfaceC371120Ea3, C387380F0r>) 52)));
    }
}
