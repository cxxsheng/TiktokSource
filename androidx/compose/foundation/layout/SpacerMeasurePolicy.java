package androidx.compose.foundation.layout;

import X.C0F3U;
import X.C0F43;
import X.C0FH2;
import X.C389400F8l;
import X.InterfaceC387300F0j;
import X.InterfaceC387420F0v;
import androidx.compose.ui.node.NodeCoordinator;
import java.util.List;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;

/* loaded from: classes54.dex */
public final class SpacerMeasurePolicy implements C0FH2 {
    public static final SpacerMeasurePolicy LIZ = new SpacerMeasurePolicy();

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
        int iLJII;
        int iLJI = 0;
        if (C0F43.LJFF(j)) {
            iLJII = C0F43.LJII(j);
        } else {
            iLJII = 0;
        }
        if (C0F43.LJ(j)) {
            iLJI = C0F43.LJI(j);
        }
        return interfaceC387420F0v.LJJIL(iLJII, iLJI, MapsKt__MapsKt.emptyMap(), AFLambdaS360S0000000_8.get$arr$(39));
    }
}
