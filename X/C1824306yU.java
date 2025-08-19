package X;

import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.ALambdaS31S0301000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06yU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1824306yU implements C07DW {
    public static final /* synthetic */ int LJ = 0;
    public final InterfaceC1822806yF LIZ;
    public final InterfaceC1825806yj LIZIZ;
    public final C1822506yC LIZJ;
    public View LIZLLL;

    @Override // X.InterfaceC1868607Dl
    public final void onRecycle() {
    }

    public final InterfaceC1825806yj LJI() {
        return this.LIZIZ;
    }

    @Override // X.C07DW
    public final View getItemView() {
        return this.LIZLLL;
    }

    @Override // X.C07DW
    public final void release() {
        this.LIZJ.onDetached();
    }

    @Override // X.InterfaceC1868607Dl
    /* renamed from: LJII, reason: merged with bridge method [inline-methods] */
    public final Integer LJ() {
        return Integer.valueOf(LJI().getButton().h);
    }

    public C1824306yU(InterfaceC1822806yF session, InterfaceC1825806yj model) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = session;
        this.LIZIZ = model;
        this.LIZJ = new C1822506yC(session);
    }

    @Override // X.C07DW
    public final View LIZ(ViewGroup parentView, C1806206vZ c1806206vZ) throws Throwable {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        View viewCreateItemView = this.LIZJ.createItemView(parentView, 5.35f, c1806206vZ);
        this.LIZLLL = viewCreateItemView;
        return viewCreateItemView;
    }

    @Override // X.C07DW
    public final void LIZLLL(InterfaceC1825806yj model, View itemView, int i) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        C1822506yC c1822506yC = this.LIZJ;
        ALambdaS31S0301000_3 aLambdaS31S0301000_3 = new ALambdaS31S0301000_3(this, model, itemView, i, 1);
        Intrinsics.checkNotNullParameter(c1822506yC, "<this>");
        aLambdaS31S0301000_3.invoke(c1822506yC);
    }
}
