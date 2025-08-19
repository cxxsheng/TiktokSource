package com.bytedance.android.live.revlink.link.biz.doublecomponent;

import X.C0QFA;
import X.C1641050shI;
import X.C170D;
import X.C17AR;
import X.C17MI;
import X.C20977616wF;
import X.C21034117Cu;
import X.C21223317um;
import X.InterfaceC20523115Cg;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20966116uO;
import Y.AObjectS332S0100000_43;
import android.graphics.RectF;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class BreakThroughUIOperationImpl implements InterfaceC20966116uO, InterfaceC20523115Cg {
    public final InterfaceC20901616jz a;
    public C17MI b;
    public final String c;
    public final CompositeDisposable d;
    public final String e;
    public final NextLiveData<C0QFA> f;

    @Override // X.InterfaceC20966116uO
    public final void LIZ(String lynxUrl) {
        Intrinsics.checkNotNullParameter(lynxUrl, "lynxUrl");
    }

    @Override // X.InterfaceC20966116uO
    public final void LJ() {
    }

    @Override // X.InterfaceC20966116uO
    public final boolean LJFF() {
        return true;
    }

    @Override // X.InterfaceC20966116uO
    public final void LJII() {
    }

    @Override // X.InterfaceC20966116uO
    public final void LJIIIIZZ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // X.InterfaceC20966116uO
    public final void LJIIIZ() {
    }

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkBaseComponent";
    }

    @Override // X.InterfaceC20966116uO
    public final NextLiveData LIZJ() {
        return this.f;
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.e;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    @Override // X.InterfaceC20966116uO
    public final void LJI() {
        LJIIJ();
        C21223317um.LIZJ(4, "DoubleNativeComponent", "BreakThroughUIOperationImpl notifyLynxLoadSuccess", null);
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        this.d.clear();
        LJIIJJI();
    }

    public final void LJIIJJI() {
        this.a.n0().LIZLLL(this.b, this.c);
        this.b = null;
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        NextLiveData<C20977616wF> nextLiveDataW1 = this.a.W1();
        BreakThroughUIOperationImpl$attach$1 breakThroughUIOperationImpl$attach$1 = new BreakThroughUIOperationImpl$attach$1(this);
        Intrinsics.checkNotNullParameter(nextLiveDataW1, "<this>");
        DisposableKt.bind(C17AR.LIZJ(nextLiveDataW1, new AObjectS332S0100000_43(breakThroughUIOperationImpl$attach$1, (Function0<Unit>) 275)), this.d);
        DisposableKt.bind(this.a.f(new BreakThroughUIOperationImpl$attach$2(this)), this.d);
    }

    public final void LJIIJ() {
        C17MI c17mi;
        C170D c170d;
        C20977616wF value = this.a.W1().getValue();
        if (value == null || (c17mi = this.b) == null) {
            return;
        }
        if (C21034117Cu.LIZIZ()) {
            int iWidth = (int) value.LIZIZ.width();
            int iLIZIZ = C1641050shI.LIZIZ(48);
            RectF rectF = value.LIZIZ;
            c170d = new C170D(iWidth, iLIZIZ, (int) rectF.left, ((int) rectF.top) - C1641050shI.LIZIZ(8), 0);
        } else {
            c170d = new C170D(((int) value.LIZIZ.width()) - C1641050shI.LIZIZ(156), C1641050shI.LIZIZ(48), ((int) value.LIZIZ.left) + C1641050shI.LIZIZ(78), (((int) value.LIZIZ.top) - C1641050shI.LIZIZ(16)) + C1641050shI.LIZIZ(80), 0);
        }
        this.a.n0().LIZIZ(c170d, c17mi, this.c);
    }

    @Override // X.InterfaceC20966116uO
    public final void LIZLLL(boolean z) {
        this.a.n0().LIZ(this.b, !z);
    }

    public BreakThroughUIOperationImpl(InterfaceC20901616jz context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.c = "breakthrough";
        this.d = new CompositeDisposable();
        this.e = "DoubleBreakThroughUIOperationImpl";
        this.f = new NextLiveData<>();
    }
}
