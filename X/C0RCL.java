package X;

import android.app.Activity;
import android.view.ScaleGestureDetector;
import android.view.View;
import com.bytedance.als.LogicComponent;
import com.bytedance.creativex.recorder.gesture.api.VideoRecordGestureLayout;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanRecordRootScene;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RCL, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RCL extends LogicComponent<C0RLP> implements C0RLP, InterfaceC680210QfQ {
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final int c;
    public final InterfaceC687550QrG d;
    public final Activity e;
    public final CopyOnWriteArrayList<InterfaceC696120RCd> f;
    public final CopyOnWriteArraySet<C0R6D> g;
    public final Lazy h;
    public final Lazy i;
    public final C692300Qyv<C1FYZ> j;
    public final C692300Qyv<ScaleGestureDetector> k;
    public final C692300Qyv<Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public final C694510R5y<AbstractC696150RCg> f2063m;

    @Override // X.C0R03
    public final void O6(InterfaceC696140RCf intercept) {
        Intrinsics.checkNotNullParameter(intercept, "intercept");
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.C0R03
    public final void yf(C696160RCh intercept) {
        Intrinsics.checkNotNullParameter(intercept, "intercept");
    }

    @Override // X.C0RLP
    public final C692300Qyv P20() {
        return this.l;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.C0R03
    public final C692300Qyv ij0() {
        return this.k;
    }

    @Override // X.C0R03
    public final C692300Qyv kj1() {
        return this.j;
    }

    public final C707560RiR s0() {
        return (C707560RiR) this.i.getValue();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        View viewRequireViewById = this.a.requireViewById(this.c);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        VideoRecordGestureLayout videoRecordGestureLayout = (VideoRecordGestureLayout) viewRequireViewById;
        s0().LIZIZ(videoRecordGestureLayout);
        this.j.LJFF(videoRecordGestureLayout.getOnGestureListener());
        this.k.LJFF(videoRecordGestureLayout.getScaleGestureDetector());
    }

    @Override // X.C0R03
    public final void t5(boolean z) {
        s0().LJIJ(z);
    }

    @Override // X.C0R03
    public final void AJ(AbstractC707570RiS listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        s0().LJIILL(listener);
    }

    @Override // X.C0R03
    public final AbstractC707570RiS FS0(int i) {
        return s0().LJ(i);
    }

    @Override // X.C0R03
    public final boolean Im0(int i) {
        return s0().LJIILIIL(i);
    }

    @Override // X.C0R03
    public final void Me(InterfaceC696120RCd interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.f.remove(interceptor);
    }

    @Override // X.C0R03
    public final void p3(C0R68 interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.g.add(interceptor);
    }

    @Override // X.C0R03
    public final void ja(InterfaceC696120RCd interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        if (!this.f.contains(interceptor)) {
            this.f.add(interceptor);
        }
    }

    @Override // X.C0R03
    public final void Nv0(int i, AbstractC707570RiS listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        s0().LJIILJJIL(i, listener);
    }

    @Override // X.C0R03
    public final void TU(int i, AbstractC707570RiS listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        s0().LJIJJLI(i, listener);
    }

    public C0RCL(ObjectContainer diContainer, ScanRecordRootScene parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = R.id.jx5;
        this.d = (InterfaceC687550QrG) diContainer.LJII(null, InterfaceC687550QrG.class);
        this.e = (Activity) diContainer.LJII(null, Activity.class);
        this.f = new CopyOnWriteArrayList<>();
        this.g = new CopyOnWriteArraySet<>();
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 585));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 584));
        this.j = new C692300Qyv<>(null);
        this.k = new C692300Qyv<>(null);
        this.l = new C692300Qyv<>(Boolean.FALSE);
        this.f2063m = new C694510R5y<>();
        new C694510R5y();
    }
}
