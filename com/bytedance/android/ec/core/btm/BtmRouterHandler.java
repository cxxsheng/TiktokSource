package com.bytedance.android.ec.core.btm;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ec.base.router.IECRouterExtraLogicHandler;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.host.api.log.IECHostLogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class BtmRouterHandler implements IECRouterExtraLogicHandler {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(12));

    @Override // com.bytedance.android.ec.base.router.IECRouterExtraLogicHandler
    public final void executeBeforeOpen(Context activity, Uri uri, boolean z, boolean z2) throws JSONException {
        JSONObject jSONObject;
        String string;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!BtmSDK.INSTANCE.enableRouterMonitor()) {
            return;
        }
        try {
            jSONObject = new JSONObject();
            if (uri != null) {
                string = uri.toString();
            } else {
                string = null;
            }
            jSONObject.put("url", string);
            jSONObject.put("sourceVC", activity.getClass().getName());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.bt.btm6", "exebeop", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            jSONObject = new JSONObject();
        }
        IECHostLogService iECHostLogService = (IECHostLogService) this.LIZ.getValue();
        if (iECHostLogService != null) {
            iECHostLogService.logV3("IESEC_Router_Monitor", jSONObject);
        }
    }
}
