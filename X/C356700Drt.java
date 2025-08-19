package X;

import X.InterfaceC354840Dot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Drt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C356700Drt<STATE extends InterfaceC354840Dot> {
    public final C356720Drv LIZ;
    public final STATE LIZIZ;

    public final void LIZ(C357950Dtu flowTimestamp) {
        C356730Drw c356730Drw;
        Intrinsics.checkNotNullParameter(flowTimestamp, "flowTimestamp");
        C356740Drx<C357950Dtu> c356740Drx = this.LIZ.LIZIZ;
        if ((c356740Drx instanceof C356730Drw) && (c356730Drw = (C356730Drw) c356740Drx) != null) {
            c356730Drw.LIZJ(flowTimestamp);
        }
    }

    public C356700Drt(STATE initialBizState, C356720Drv initialArchState) {
        Intrinsics.checkNotNullParameter(initialBizState, "initialBizState");
        Intrinsics.checkNotNullParameter(initialArchState, "initialArchState");
        this.LIZ = initialArchState;
        this.LIZIZ = initialBizState;
    }
}
