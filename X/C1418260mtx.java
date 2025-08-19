package X;

import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.live.profit.redpacket.jsbridge.SendRedEnvelopSuccessMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mtx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1418260mtx implements InterfaceC1417900mtN, C07VH {
    public final C17AI a;
    public Disposable b;

    @Override // X.C07VH
    public final void onStart() {
        this.b = this.a.qk(this);
    }

    @Override // X.C07VH
    public final void onStop() {
        Disposable disposable = this.b;
        if (disposable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disposable");
            disposable = null;
        }
        disposable.dispose();
    }

    @Override // X.InterfaceC1417910mtO
    public final Map<String, InterfaceC1418390muA<Object, ?>> LIZ(IJSBridgeManager iJSBridgeManager) {
        return C1417660msz.LIZ(iJSBridgeManager);
    }

    @Override // X.InterfaceC1417910mtO
    public final Map<String, BaseStatelessMethod<Object, ?>> LIZIZ(IJSBridgeManager iJSBridgeManager) {
        return C1417660msz.LIZIZ(iJSBridgeManager);
    }

    public C1418260mtx(C17AI hybridService) {
        Intrinsics.checkNotNullParameter(hybridService, "hybridService");
        this.a = hybridService;
    }

    @Override // X.InterfaceC1417900mtN
    public final Map<String, BaseStatefulMethod.Provider> LIZLLL(IJSBridgeManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // X.InterfaceC1417900mtN
    public final Map<String, BaseStatelessMethod<?, ?>> LIZJ(IJSBridgeManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("sendRedEnvelopSuccess", new SendRedEnvelopSuccessMethod()));
    }
}
