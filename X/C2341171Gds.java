package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gds, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2341171Gds implements InterfaceC2341091Gdk {
    public final InterfaceC2341201Gdv LIZ;
    public int LIZIZ;
    public AbstractC541900L6z LIZJ;
    public final boolean LIZLLL;

    @Override // X.InterfaceC2341091Gdk
    public final void stop() {
    }

    @Override // X.InterfaceC2341091Gdk
    public final AbstractC541900L6z LIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC2341091Gdk
    public final void start() {
        boolean z;
        int i = this.LIZIZ;
        if (i % 2 == 0) {
            z = true;
        } else {
            z = false;
        }
        this.LIZIZ = i + 1;
        if (z && this.LIZLLL) {
            this.LIZ.playAnimation();
        }
    }

    @Override // X.InterfaceC2341091Gdk
    public final void LIZIZ(C2341051Gdg c2341051Gdg) {
        this.LIZJ = c2341051Gdg;
    }

    public C2341171Gds(C952480amh target) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.LIZ = target;
        this.LIZLLL = true;
    }
}
