package X;

import android.app.Activity;
import android.view.ScaleGestureDetector;
import android.view.View;
import com.bytedance.als.LogicComponent;
import com.bytedance.creativex.recorder.gesture.api.VideoRecordGestureLayout;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RCI, reason: invalid class name */
/* loaded from: classes9.dex */
public class C0RCI extends LogicComponent<C0R03> implements C0R03, InterfaceC680210QfQ, InterfaceC681150Qgw {
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final int c;
    public final boolean d;
    public final C0RCI e;
    public final InterfaceC687550QrG f;
    public C0RCJ g;
    public final Activity h;
    public final Lazy i;
    public final Lazy j;
    public final C692300Qyv<C1FYZ> k;
    public final C692300Qyv<ScaleGestureDetector> l;

    /* renamed from: m, reason: collision with root package name */
    public final C694510R5y<AbstractC696150RCg> f2062m;
    public final C694510R5y<C0RCG> n;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.C0R03
    public final C692300Qyv ij0() {
        return this.l;
    }

    @Override // X.C0R03
    public final C692300Qyv kj1() {
        return this.k;
    }

    @Override // com.bytedance.als.LogicComponent
    public void onDestroy() {
        super.onDestroy();
        C0RCJ c0rcj = this.g;
        if (c0rcj != null) {
            c0rcj.LIZIZ();
        }
    }

    public final C0RCH t0() {
        return (C0RCH) this.i.getValue();
    }

    public final C707560RiR u0() {
        return (C707560RiR) this.j.getValue();
    }

    public C707560RiR s0() {
        C707560RiR c707560RiR = new C707560RiR(this.h.getApplicationContext(), this.a, t0().zf(), null);
        c707560RiR.LJIJI(this.n);
        return c707560RiR;
    }

    @Override // com.bytedance.als.LogicComponent
    public void onCreate() {
        super.onCreate();
        View viewRequireViewById = this.a.requireViewById(this.c);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        VideoRecordGestureLayout videoRecordGestureLayout = (VideoRecordGestureLayout) viewRequireViewById;
        u0().LIZIZ(videoRecordGestureLayout);
        this.k.LJFF(videoRecordGestureLayout.getOnGestureListener());
        this.l.LJFF(videoRecordGestureLayout.getScaleGestureDetector());
        t0().Af(this);
    }

    public C707540RiP x0() {
        return new C707540RiP(false, true, true, true, null, null, null, null, null, null, null, null, null, null, new C707530RiO(new C698220RKf(false, false), new C698220RKf(false, false), new C698220RKf(false, false), new C698220RKf(false, false), new C698220RKf(false, false), new C698220RKf(false, false)));
    }

    @Override // X.C0R03
    public final void t5(boolean z) {
        u0().LJIJ(z);
    }

    @Override // X.C0R03
    public final void AJ(AbstractC707570RiS listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        u0().LJIILL(listener);
    }

    @Override // X.C0R03
    public final AbstractC707570RiS FS0(int i) {
        return u0().LJ(i);
    }

    @Override // X.C0R03
    public final boolean Im0(int i) {
        return u0().LJIILIIL(i);
    }

    @Override // X.C0R03
    public final void Me(InterfaceC696120RCd interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        t0().Me(interceptor);
    }

    @Override // X.C0R03
    public final void O6(InterfaceC696140RCf intercept) {
        Intrinsics.checkNotNullParameter(intercept, "intercept");
        t0().O6(intercept);
    }

    @Override // X.C0R03
    public final void ja(InterfaceC696120RCd interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        t0().ja(interceptor);
    }

    @Override // X.C0R03
    public final void p3(C0R68 interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        t0().p3(interceptor);
    }

    @Override // X.C0R03
    public final void yf(C696160RCh intercept) {
        Intrinsics.checkNotNullParameter(intercept, "intercept");
        t0().yf(intercept);
    }

    @Override // X.C0R03
    public final void TU(int i, AbstractC707570RiS listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        u0().LJIJJLI(i, listener);
    }

    @Override // X.C0R03
    public final void Nv0(int i, AbstractC707570RiS listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C707560RiR gesturePresenter = u0();
        Intrinsics.checkNotNullParameter(gesturePresenter, "gesturePresenter");
        gesturePresenter.LJIILJJIL(i, listener);
    }

    public C0RCI(ObjectContainer diContainer, AbstractC2274651Dts parentScene, boolean z) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = R.id.jx5;
        this.d = z;
        this.e = this;
        this.f = (InterfaceC687550QrG) diContainer.LJII(null, InterfaceC687550QrG.class);
        this.h = (Activity) diContainer.LJII(null, Activity.class);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 56));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 57));
        this.k = new C692300Qyv<>(null);
        this.l = new C692300Qyv<>(null);
        this.f2062m = new C694510R5y<>();
        this.n = new C694510R5y<>();
    }
}
