package X;

import com.bytedance.ies.web.jsbridge2.CallContext;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mhb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1410600mhb extends AbstractC1410610mhc<C1410590mha, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        String str;
        C1410590mha params = (C1410590mha) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        if (params.LIZ() == null) {
            finishWithFailure();
            return;
        }
        List<String> listLIZ = params.LIZ();
        if (listLIZ != null) {
            List<String> listLIZIZ = params.LIZIZ();
            int size = listLIZ.size();
            for (int i = 0; i < size; i++) {
                Map<String, String> map = C1869407Dt.LIZ;
                String str2 = listLIZ.get(i);
                if (listLIZIZ == null || (str = listLIZIZ.get(i)) == null) {
                    str = "";
                }
                ((HashMap) map).put(str2, str);
            }
        }
        finishWithSuccess();
    }
}
