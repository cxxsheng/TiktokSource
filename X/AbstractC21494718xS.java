package X;

import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18xS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21494718xS implements InterfaceC1519340pWz {
    public MannorContextProviderFactory LIZ;

    @Override // X.InterfaceC1519340pWz
    public final void destroy() {
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZ(Object obj) {
        if (obj != null && (obj instanceof MannorContextProviderFactory)) {
            this.LIZ = (MannorContextProviderFactory) obj;
        }
    }

    @Override // X.InterfaceC1519340pWz
    public void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        C21504918z6.LIZLLL("Mannor_SDK_JSB", C21504918z6.LIZ("MannorJSB", getName(), params));
    }
}
