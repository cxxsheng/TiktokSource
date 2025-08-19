package X;

import com.bytedance.android.live.revenue.core.scope.LivePlayScope;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07bV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1936607bV implements InterfaceC1650850sx6, C07VH {
    public final InterfaceC1936107bQ a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1650850sx6
    public final LivePlayScope S80() {
        return (LivePlayScope) this.a.LIZ().LIZJ(C1936007bP.LJFF);
    }

    public C1936607bV(InterfaceC1936107bQ inst) {
        Intrinsics.checkNotNullParameter(inst, "inst");
        this.a = inst;
    }
}
