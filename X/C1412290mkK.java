package X;

import com.bytedance.android.format.service.IFormatSDKService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mkK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1412290mkK extends AbstractC1409890mgS<C1412300mkL, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C1412300mkL params = (C1412300mkL) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        JsonObject jsonObjectLIZIZ = params.LIZIZ();
        String strLIZ = params.LIZ();
        if (jsonObjectLIZIZ != null && strLIZ != null && strLIZ.length() != 0) {
            HashMap<String, String> map = new HashMap<>();
            Set<String> setKeySet = jsonObjectLIZIZ.keySet();
            if (setKeySet.size() > 0) {
                for (String str : setKeySet) {
                    map.put(str, jsonObjectLIZIZ.get(str).getAsString());
                }
            }
            if (params.LIZJ() != null && !Intrinsics.areEqual(params.LIZJ(), Boolean.FALSE)) {
                ((IFormatSDKService) ServiceManager.LJIIJ(IFormatSDKService.class)).sendLog(strLIZ, map);
            } else {
                C2359291HGy.LIZLLL().sendLogNoPrefix(params.LIZ(), map, new Object[0]);
            }
        }
    }
}
