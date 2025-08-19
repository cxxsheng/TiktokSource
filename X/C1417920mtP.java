package X;

import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mtP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1417920mtP implements InterfaceC1417900mtN, InterfaceC1417910mtO {
    public final /* synthetic */ InterfaceC1417910mtO a;

    @Override // X.InterfaceC1417910mtO
    public final Map<String, InterfaceC1418390muA<Object, ?>> LIZ(IJSBridgeManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        return this.a.LIZ(manager);
    }

    @Override // X.InterfaceC1417910mtO
    public final Map<String, BaseStatelessMethod<Object, ?>> LIZIZ(IJSBridgeManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        return this.a.LIZIZ(manager);
    }

    public C1417920mtP(C1417930mtQ c1417930mtQ) {
        this.a = c1417930mtQ;
    }

    @Override // X.InterfaceC1417900mtN
    public final Map<String, BaseStatelessMethod<?, ?>> LIZJ(IJSBridgeManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // X.InterfaceC1417900mtN
    public final Map<String, BaseStatefulMethod.Provider> LIZLLL(IJSBridgeManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        return MapsKt__MapsKt.emptyMap();
    }
}
