package X;

import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18yd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21502018yd extends AbstractC21494718xS {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "mannor.getVideoShowTime";
    }

    @Override // X.AbstractC21494718xS, X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv lokiComponent, JSONObject params, InterfaceC1565110qio iReturn) {
        C21505818zF c21505818zF;
        InterfaceC21506818zP interfaceC21506818zPLJFF;
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.LIZIZ(lokiComponent, params, iReturn);
        MannorContextProviderFactory mannorContextProviderFactory = this.LIZ;
        if (mannorContextProviderFactory == null || (c21505818zF = (C21505818zF) mannorContextProviderFactory.LIZIZ(C21505818zF.class)) == null || (interfaceC21506818zPLJFF = C21502818yl.LJFF(lokiComponent, c21505818zF)) == null) {
            return;
        }
        long jLJIILL = interfaceC21506818zPLJFF.LJIILL();
        if (jLJIILL == -1) {
            iReturn.onFailed(0, "video start time not record");
        } else {
            iReturn.onSuccess(new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("show_time", Long.valueOf(System.currentTimeMillis() - jLJIILL)))));
        }
    }
}
