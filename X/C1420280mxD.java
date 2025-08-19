package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import com.bytedance.android.livesdk.jsbridge.methods.OpenLiveLifeGrouponPageResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mxD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1420280mxD extends AbstractC1412580mkn<C1420290mxE, OpenLiveLifeGrouponPageResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        String strLIZ;
        String strLIZJ;
        C1420290mxE params = (C1420290mxE) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.getContext() instanceof FragmentActivity) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("page_source", params.LIZ());
            linkedHashMap.put("page_type", params.LIZIZ());
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            C1420300mxF c1420300mxFLIZJ = params.LIZJ();
            String strLIZIZ = null;
            if (c1420300mxFLIZJ != null) {
                strLIZ = c1420300mxFLIZJ.LIZ();
            } else {
                strLIZ = null;
            }
            linkedHashMap2.put("coupon_ids", strLIZ);
            C1420300mxF c1420300mxFLIZJ2 = params.LIZJ();
            if (c1420300mxFLIZJ2 != null) {
                strLIZJ = c1420300mxFLIZJ2.LIZJ();
            } else {
                strLIZJ = null;
            }
            linkedHashMap2.put("from_position", strLIZJ);
            C1420300mxF c1420300mxFLIZJ3 = params.LIZJ();
            if (c1420300mxFLIZJ3 != null) {
                strLIZIZ = c1420300mxFLIZJ3.LIZIZ();
            }
            linkedHashMap2.put("extra_request_params", strLIZIZ);
            linkedHashMap.put("params", linkedHashMap2);
            ((IHostLiveLocalLife) ServiceManager.LJIIJ(IHostLiveLocalLife.class)).openLiveLifeGrouponPage(linkedHashMap);
            OpenLiveLifeGrouponPageResultModel openLiveLifeGrouponPageResultModel = new OpenLiveLifeGrouponPageResultModel();
            openLiveLifeGrouponPageResultModel.LIZ(OpenLiveLifeGrouponPageResultModel.Code.Success);
            openLiveLifeGrouponPageResultModel.LIZIZ("success");
            finishWithResult(openLiveLifeGrouponPageResultModel);
        }
    }
}
