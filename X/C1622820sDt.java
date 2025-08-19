package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sDt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1622820sDt implements InterfaceC1622870sDy {
    public final InterfaceC1622060sCf LIZ;
    public final AbstractC1622330sD6 LIZIZ;
    public final AbstractC1622520sDP LIZJ;
    public boolean LIZLLL;

    @Override // X.InterfaceC1622870sDy
    public final AbstractC1622520sDP LIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1622870sDy
    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1622870sDy
    public final InterfaceC1622060sCf LIZJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1622870sDy
    public final AbstractC1622330sD6 LJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1622870sDy
    public final void LIZLLL(boolean z) {
        this.LIZLLL = z;
    }

    public C1622820sDt(InterfaceC1622060sCf tbContext, AbstractC1622330sD6 comp, AbstractC1622520sDP commandType) {
        Intrinsics.checkNotNullParameter(tbContext, "tbContext");
        Intrinsics.checkNotNullParameter(comp, "comp");
        Intrinsics.checkNotNullParameter(commandType, "commandType");
        this.LIZ = tbContext;
        this.LIZIZ = comp;
        this.LIZJ = commandType;
        this.LIZLLL = true;
    }
}
