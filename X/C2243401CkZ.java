package X;

import com.bytedance.ies.popviewmanager.PopViewState;
import com.ss.android.ugc.aweme.homepage.dialog.manager.PizzaPopViewDataManager;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CkZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2243401CkZ extends AbstractC2243321CkR implements InterfaceC856540Xc9 {
    public final C2243451Cke e;
    public final AbstractC1279570jIG f;

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    @Override // X.AbstractC2243321CkR, X.InterfaceC856400Xbv
    public final Map<String, String> LLIIZ() {
        return this.f.LLIIZ();
    }

    @Override // X.AbstractC2243321CkR, X.InterfaceC856400Xbv
    public final Map<String, String> getExtraMobParams() {
        this.f.getClass();
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // X.AbstractC856610XcG
    public final void onPopViewStateChanged(PopViewState fromState, PopViewState toState) {
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        if (fromState == toState) {
            return;
        }
        int i = C856230Xbe.LIZ[toState.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                return;
            }
            Lazy lazy = PizzaPopViewDataManager.LIZ;
            PizzaPopViewDataManager.LIZLLL(this.e.LIZ);
            return;
        }
        Lazy lazy2 = PizzaPopViewDataManager.LIZ;
        PizzaPopViewDataManager.LIZLLL(this.e.LIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2243401CkZ(C2243471Ckg config, C2243451Cke registryMsg, AbstractC1279570jIG dynamicPopViewHandler) {
        super(config, registryMsg, dynamicPopViewHandler);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(registryMsg, "registryMsg");
        Intrinsics.checkNotNullParameter(dynamicPopViewHandler, "dynamicPopViewHandler");
        this.e = registryMsg;
        this.f = dynamicPopViewHandler;
    }
}
