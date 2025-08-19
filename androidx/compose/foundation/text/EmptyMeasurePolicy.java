package androidx.compose.foundation.text;

import X.C0F3U;
import X.C0F43;
import X.C0F45;
import X.C0FH2;
import X.C389400F8l;
import X.InterfaceC387300F0j;
import X.InterfaceC387420F0v;
import androidx.compose.ui.node.NodeCoordinator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;

/* loaded from: classes54.dex */
public final class EmptyMeasurePolicy implements C0FH2 {
    public static final EmptyMeasurePolicy LIZ = new EmptyMeasurePolicy();
    public static final Function1<C0F45, Unit> LIZIZ = AFLambdaS360S0000000_8.get$arr$(49);

    @Override // X.C0FH2
    public final /* synthetic */ int LIZ(NodeCoordinator nodeCoordinator, List list, int i) {
        return C389400F8l.LIZ(this, nodeCoordinator, list, i);
    }

    @Override // X.C0FH2
    public final /* synthetic */ int LIZIZ(NodeCoordinator nodeCoordinator, List list, int i) {
        return C389400F8l.LIZIZ(this, nodeCoordinator, list, i);
    }

    @Override // X.C0FH2
    public final /* synthetic */ int LIZJ(NodeCoordinator nodeCoordinator, List list, int i) {
        return C389400F8l.LIZLLL(this, nodeCoordinator, list, i);
    }

    @Override // X.C0FH2
    public final /* synthetic */ int LIZLLL(NodeCoordinator nodeCoordinator, List list, int i) {
        return C389400F8l.LIZJ(this, nodeCoordinator, list, i);
    }

    @Override // X.C0FH2
    public final InterfaceC387300F0j LJ(InterfaceC387420F0v interfaceC387420F0v, List<? extends C0F3U> list, long j) {
        return interfaceC387420F0v.LJJIL(C0F43.LJII(j), C0F43.LJI(j), MapsKt__MapsKt.emptyMap(), LIZIZ);
    }
}
