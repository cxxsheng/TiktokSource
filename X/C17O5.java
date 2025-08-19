package X;

import Y.AObjectS521S0100000_43;
import com.bytedance.android.livesdk.paas.HostInfoPresenterKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17O5, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17O5 implements C07VH, C17W3 {
    public final InterfaceC1642330sjM a;
    public final InterfaceC1640640sgd b;
    public final InterfaceC1644400smh c;
    public final CompositeDisposable d;
    public C21063017Nx e;

    @Override // X.C17W3
    public final void LIZ() {
    }

    @Override // X.C17W3
    public final void onP0WidgetLoaded() {
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C17W3
    public final void onWidgetLoaded() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.d.clear();
    }

    public final InterfaceC1644040sm7 LIZIZ() {
        return ((InterfaceC1640520sgR) C658270Pl8.LIZ(InterfaceC1640520sgR.class)).zt0();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, kotlin.Unit] */
    @Override // X.C17W3
    public final void LJIILL() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        HostInfoPresenterKt.onSaaS(callScope, new AObjectS521S0100000_43(this, 204));
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public C17O5(InterfaceC1642330sjM roomDataService, InterfaceC1640640sgd vsService, InterfaceC1644400smh revToolbarRoomService) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(vsService, "vsService");
        Intrinsics.checkNotNullParameter(revToolbarRoomService, "revToolbarRoomService");
        this.a = roomDataService;
        this.b = vsService;
        this.c = revToolbarRoomService;
        this.d = new CompositeDisposable();
    }
}
