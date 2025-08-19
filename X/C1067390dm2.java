package X;

import Y.AObjectS162S0100000_24;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dm2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1067390dm2 extends AbstractC1025460cgP {
    public final InterfaceC972203kL b;
    public final AObjectS162S0100000_24 c;

    @Override // X.AbstractC1025460cgP
    public final void LIZJ() {
        C556160Lkp.LIZ.LJIILJJIL(this.c);
    }

    @Override // X.AbstractC1025460cgP
    public final void LJII(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C556160Lkp.LIZ.LJIIIZ(this.c);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1067390dm2(InterfaceC972203kL storyFlowContext) {
        super(storyFlowContext);
        Intrinsics.checkNotNullParameter(storyFlowContext, "storyFlowContext");
        this.b = storyFlowContext;
        this.c = new AObjectS162S0100000_24(this, 61);
    }
}
