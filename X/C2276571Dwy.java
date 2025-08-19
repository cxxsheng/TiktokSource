package X;

import android.app.Application;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dwy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2276571Dwy implements InterfaceC736660SoH {
    public static final C2276571Dwy LIZ = new C2276571Dwy();

    @Override // X.InterfaceC736660SoH
    public final C736460Snx LIZIZ(C736530So4 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C736460Snx c736460Snx = context.LIZJ;
        return new C736460Snx(c736460Snx.LIZJ, c736460Snx.LIZLLL, 0, 0, 0, context.LIZIZ, "NoteStructUpdateStrategySurfaceView", 0);
    }

    @Override // X.InterfaceC736660SoH
    public final C736460Snx LIZ(C736530So4 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Application application = context.LIZ;
        int iLJIIIZ = C706770RhA.LJIIIZ(application);
        int iLIZ = C846120X1b.LIZ(application);
        int iLIZ2 = C0SOF.LIZ(60) + C706770RhA.LJIILIIL(application);
        int iLIZ3 = C0SOF.LIZ(145);
        return new C736460Snx(iLJIIIZ, (iLIZ - iLIZ2) - iLIZ3, 0, iLIZ2, 0, context.LIZIZ, "NoteStructUpdateStrategyDealerView", iLIZ3);
    }
}
