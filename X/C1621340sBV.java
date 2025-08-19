package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sBV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1621340sBV implements InterfaceC1621240sBL {
    public final InterfaceC1621200sBH LIZIZ;
    public InterfaceC1621480sBj<? extends InterfaceC1621240sBL> LIZJ;

    @Override // X.InterfaceC1621240sBL
    public final InterfaceC1621480sBj<? extends InterfaceC1621240sBL> LIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1621240sBL
    public final InterfaceC1621200sBH getPanelContext() {
        return this.LIZIZ;
    }

    public C1621340sBV(InterfaceC1621200sBH panelContext) {
        Intrinsics.checkNotNullParameter(panelContext, "panelContext");
        this.LIZIZ = panelContext;
    }
}
