package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16hs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20888516hs implements InterfaceC20954016sR {
    public final C20971516vG LIZ;

    @Override // X.InterfaceC20954016sR
    public final int LIZIZ() {
        return this.LIZ.LJFF;
    }

    @Override // X.InterfaceC20954016sR
    public final int LIZJ() {
        return this.LIZ.LIZLLL;
    }

    @Override // X.InterfaceC20954016sR
    public final int LIZLLL() {
        return this.LIZ.LIZJ;
    }

    @Override // X.InterfaceC20954016sR
    public final int LJ() {
        return this.LIZ.LJ;
    }

    @Override // X.InterfaceC20954016sR
    public final String getUserID() {
        return this.LIZ.LIZIZ;
    }

    @Override // X.InterfaceC20954016sR
    public final String LIZ() {
        String str = this.LIZ.LIZ;
        if (str == null) {
            return "";
        }
        return str;
    }

    public C20888516hs(C20971516vG windowStatus) {
        Intrinsics.checkNotNullParameter(windowStatus, "windowStatus");
        this.LIZ = windowStatus;
    }
}
