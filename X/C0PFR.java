package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import com.bytedance.android.livesdk.jsbridge.methods.SendPoiLogResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PFR, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PFR extends C0Q0V<C0PFS, SendPoiLogResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C0PFS params = (C0PFS) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLJ = params.LJ();
        if (strLJ != null) {
            HashMap map = (HashMap) GsonProtectorUtils.fromJson(GsonHelper.get(), params.LJFF(), new TypeToken<HashMap<String, String>>() { // from class: X.089J
            }.getType());
            if (map == null) {
                map = new HashMap();
            }
            ((IHostLiveLocalLife) ServiceManager.LJIIJ(IHostLiveLocalLife.class)).sendPoiLog(strLJ, map, params.LIZIZ(), params.LIZLLL(), params.LIZ(), params.LIZJ());
        }
        SendPoiLogResultModel sendPoiLogResultModel = new SendPoiLogResultModel();
        sendPoiLogResultModel.LIZ(SendPoiLogResultModel.Code.Success);
        sendPoiLogResultModel.LIZIZ("success");
        finishWithResult(sendPoiLogResultModel);
    }
}
