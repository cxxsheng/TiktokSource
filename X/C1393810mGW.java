package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mGW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1393810mGW implements InterfaceC1394070mGw {
    public final /* synthetic */ C1393250mFc LIZ;

    public C1393810mGW(C1393250mFc c1393250mFc) {
        this.LIZ = c1393250mFc;
    }

    @Override // X.InterfaceC1394070mGw
    public final void LJFF(List paths) {
        Intrinsics.checkNotNullParameter(paths, "paths");
        InterfaceC1393770mGS interfaceC1393770mGS = this.LIZ.LIZIZ;
        if (interfaceC1393770mGS != null) {
            interfaceC1393770mGS.LJFF(paths);
        }
    }

    @Override // X.InterfaceC1394070mGw
    public final void LJ(List oldPaths, List newPaths) {
        Intrinsics.checkNotNullParameter(oldPaths, "oldPaths");
        Intrinsics.checkNotNullParameter(newPaths, "newPaths");
        InterfaceC1393770mGS interfaceC1393770mGS = this.LIZ.LIZIZ;
        if (interfaceC1393770mGS != null) {
            interfaceC1393770mGS.LJ(oldPaths, newPaths);
        }
    }
}
