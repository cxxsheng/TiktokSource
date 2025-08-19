package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BV0, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BV0 {
    public final C2207911BMs LIZ;
    public final C1BV7 LIZIZ;
    public final C1BV2 LIZJ;
    public final InterfaceC2208661BPp LIZLLL;
    public float LJ;

    public final void LIZ(boolean z) {
        this.LIZJ.LIZ(z, false);
    }

    public C1BV0(C2207911BMs rootNode, C1BV7 viewManager, C1BV2 indicatorManager, C2208641BPn bottomManager) {
        Intrinsics.checkNotNullParameter(rootNode, "rootNode");
        Intrinsics.checkNotNullParameter(viewManager, "viewManager");
        Intrinsics.checkNotNullParameter(indicatorManager, "indicatorManager");
        Intrinsics.checkNotNullParameter(bottomManager, "bottomManager");
        this.LIZ = rootNode;
        this.LIZIZ = viewManager;
        this.LIZJ = indicatorManager;
        this.LIZLLL = bottomManager;
        this.LJ = -1.0f;
    }
}
