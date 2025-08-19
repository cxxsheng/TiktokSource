package X;

import java.util.ArrayList;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aiX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C949900aiX {
    public final ArrayList<InterfaceC949930aia> LIZ = C948920agx.LJIIJJI(new InterfaceC949930aia[0]);
    public final ArrayList<Integer> LIZIZ = C948920agx.LJIIJJI(new Integer[0]);

    public final void LIZJ(int i) {
        IntCompanionObject intCompanionObject = IntCompanionObject.INSTANCE;
        int iLJ = C948920agx.LJ(this.LIZ);
        Intrinsics.checkNotNullParameter(intCompanionObject, "<this>");
        if (iLJ > 0) {
            Object objLJIIIZ = C948920agx.LJIIIZ(this.LIZ);
            Intrinsics.checkNotNull(objLJIIIZ);
            InterfaceC949930aia interfaceC949930aia = (InterfaceC949930aia) objLJIIIZ;
            Object objLJIIIZ2 = C948920agx.LJIIIZ(this.LIZIZ);
            Intrinsics.checkNotNull(objLJIIIZ2);
            int iIntValue = ((Number) objLJIIIZ2).intValue();
            if (i < C948920agx.LJ(this.LIZ)) {
                interfaceC949930aia.LJFF().LIZIZ.set(iIntValue, Integer.valueOf(i));
                this.LIZ.set(i, interfaceC949930aia);
                this.LIZIZ.set(i, Integer.valueOf(iIntValue));
            }
        }
    }

    public final int LIZ(InterfaceC949930aia sink, int i) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        C948920agx.LJIIJ(sink, this.LIZ);
        C948920agx.LJIIJ(Integer.valueOf(i), this.LIZIZ);
        IntCompanionObject intCompanionObject = IntCompanionObject.INSTANCE;
        int iLJ = C948920agx.LJ(this.LIZ);
        Intrinsics.checkNotNullParameter(intCompanionObject, "<this>");
        return iLJ - 1;
    }

    public final void LIZIZ(InterfaceC949950aic from, boolean z, ArrayList<InterfaceC949650ai8> pendingWatchers) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(pendingWatchers, "pendingWatchers");
        int i = 0;
        while (true) {
            IntCompanionObject intCompanionObject = IntCompanionObject.INSTANCE;
            int iLJ = C948920agx.LJ(this.LIZ);
            Intrinsics.checkNotNullParameter(intCompanionObject, "<this>");
            if (i < iLJ) {
                this.LIZ.get(i).LIZJ(from, z, pendingWatchers);
                i++;
            } else {
                return;
            }
        }
    }
}
