package X;

import com.lynx.canvas.KryptonApp;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qH8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1547950qH8 extends AbstractC1547990qHC {
    public Long LIZ;
    public InterfaceC1547940qH7 LIZIZ;

    @Override // com.lynx.canvas.KryptonService
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // com.lynx.canvas.KryptonService
    public final void onBootstrap(KryptonApp kryptonApp) {
        Intrinsics.checkNotNullParameter(kryptonApp, "kryptonApp");
        super.onBootstrap(kryptonApp);
        Long lValueOf = Long.valueOf(kryptonApp.getJsEnv());
        this.LIZ = lValueOf;
        InterfaceC1547940qH7 interfaceC1547940qH7 = this.LIZIZ;
        if (interfaceC1547940qH7 != null && lValueOf != null) {
            Intrinsics.checkNotNull(lValueOf);
            interfaceC1547940qH7.LIZ(lValueOf.longValue());
        }
        C1501000p3P.LJ("interactive_preload", "KryptonRuntimeServiceImpl onBootstrap", MapsKt__MapsKt.mapOf(TuplesKt.to("jsEnv", this.LIZ), TuplesKt.to("listener", this.LIZIZ)));
    }
}
