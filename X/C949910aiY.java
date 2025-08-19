package X;

import java.util.ArrayList;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aiY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C949910aiY {
    public ArrayList<InterfaceC949950aic> LIZ = C948920agx.LJIIJJI(new InterfaceC949950aic[0]);
    public ArrayList<Integer> LIZIZ = C948920agx.LJIIJJI(new Integer[0]);

    public final void LIZ(InterfaceC949950aic source, InterfaceC949930aia sink, boolean z) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sink, "sink");
        C948920agx.LJIIJ(source, this.LIZ);
        int iLJ = -1;
        if (z) {
            IntCompanionObject intCompanionObject = IntCompanionObject.INSTANCE;
            int iLJ2 = C948920agx.LJ(this.LIZ);
            Intrinsics.checkNotNullParameter(intCompanionObject, "<this>");
            iLJ = source.LJ(sink, iLJ2 - 1);
        }
        C948920agx.LJIIJ(Integer.valueOf(iLJ), this.LIZIZ);
        IntCompanionObject intCompanionObject2 = IntCompanionObject.INSTANCE;
        C948920agx.LJ(this.LIZ);
        Intrinsics.checkNotNullParameter(intCompanionObject2, "<this>");
    }
}
