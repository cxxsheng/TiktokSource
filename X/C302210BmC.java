package X;

import com.bytedance.android.live.browser.jsbridge.base.AdTrackInfoFromCidResultModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0BmC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C302210BmC extends AbstractC302220BmD<C302230BmE, AdTrackInfoFromCidResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C302230BmE params = (C302230BmE) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZ = params.LIZ();
        if (strLIZ != null && strLIZ.length() != 0) {
            JSONObject jSONObjectLJJLL = ((InterfaceC302240BmF) ServiceManager.LJIIJ(InterfaceC302240BmF.class)).LJJLL(strLIZ);
            if (jSONObjectLJJLL == null) {
                finishWithFailure(new IllegalArgumentException("adInfo is empty"));
                return;
            }
            try {
                AdTrackInfoFromCidResultModel adTrackInfoFromCidResultModel = new AdTrackInfoFromCidResultModel();
                adTrackInfoFromCidResultModel.LIZ(jSONObjectLJJLL.optString("cid"));
                adTrackInfoFromCidResultModel.LIZJ(jSONObjectLJJLL.optString("log_extra"));
                adTrackInfoFromCidResultModel.LIZIZ(AdTrackInfoFromCidResultModel.Code.Success);
                finishWithResult(adTrackInfoFromCidResultModel);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.adt7", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                finishWithFailure(e);
                return;
            }
        }
        finishWithFailure(new IllegalArgumentException("cid is empty"));
    }
}
