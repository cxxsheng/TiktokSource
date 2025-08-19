package X;

import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18yY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21501518yY extends AbstractC21494718xS {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "mannor.feedLearnMoreButtonClick";
    }

    @Override // X.AbstractC21494718xS, X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        InterfaceC21501618yZ interfaceC21501618yZ;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        MannorContextProviderFactory mannorContextProviderFactory = this.LIZ;
        if (mannorContextProviderFactory != null && (interfaceC21501618yZ = (InterfaceC21501618yZ) mannorContextProviderFactory.LIZIZ(InterfaceC21501618yZ.class)) != null) {
            interfaceC21501618yZ.LIZ(component.LJIIIZ().getType(), params, iReturn);
        }
    }
}
