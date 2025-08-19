package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mGK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1393690mGK implements InterfaceC1394070mGw {
    public final /* synthetic */ C1393230mFa LIZ;

    public C1393690mGK(C1393230mFa c1393230mFa) {
        this.LIZ = c1393230mFa;
    }

    @Override // X.InterfaceC1394070mGw
    public final void LJFF(List paths) {
        InterfaceC1393770mGS interfaceC1393770mGS;
        Intrinsics.checkNotNullParameter(paths, "paths");
        if ((!this.LIZ.LIZ() || this.LIZ.LJ()) && (interfaceC1393770mGS = this.LIZ.LIZIZ) != null) {
            interfaceC1393770mGS.LJFF(paths);
        }
    }

    @Override // X.InterfaceC1394070mGw
    public final void LJ(List oldPaths, List newPaths) {
        InterfaceC1393770mGS interfaceC1393770mGS;
        Intrinsics.checkNotNullParameter(oldPaths, "oldPaths");
        Intrinsics.checkNotNullParameter(newPaths, "newPaths");
        if ((!this.LIZ.LIZ() || this.LIZ.LJ()) && (interfaceC1393770mGS = this.LIZ.LIZIZ) != null) {
            interfaceC1393770mGS.LJ(oldPaths, newPaths);
        }
    }
}
