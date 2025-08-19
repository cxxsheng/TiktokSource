package X;

import android.content.Context;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.bridge.method.abs.ScanCodeResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mzs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1421930mzs extends AbstractC1411260mif<C1421940mzt, ScanCodeResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C1421940mzt params = (C1421940mzt) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        Boolean boolLIZ = params.LIZ();
        if (boolLIZ != null) {
            boolLIZ.booleanValue();
        }
        InterfaceC1421960mzv interfaceC1421960mzv = (InterfaceC1421960mzv) Annie.LJIIIZ(InterfaceC1421960mzv.class, "host");
        Context context2 = context.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context.context");
        interfaceC1421960mzv.LJJLI(context2, new C1422040n03(this));
    }
}
