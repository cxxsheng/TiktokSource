package X;

import com.bytedance.android.live.core.verify.utils.IdentityVerifyUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostAliYunVerifyProxy;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0mqT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1416100mqT extends BaseStatefulMethod<Object, JSONObject> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext callContext) throws JSONException {
        if (IdentityVerifyUtil.LJIIIIZZ()) {
            finishWithResult(C21000084l.LIZ(-1000, "aliyun service proxy is unavaliable"));
            return;
        }
        IHostAliYunVerifyProxy iHostAliYunVerifyProxy = (IHostAliYunVerifyProxy) ServiceManager.getService(IHostAliYunVerifyProxy.class);
        iHostAliYunVerifyProxy.install(callContext.getContext());
        String metaInfos = iHostAliYunVerifyProxy.getMetaInfos(callContext.getContext());
        JSONObject session = iHostAliYunVerifyProxy.getSession(callContext.getContext());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status_code", 0);
        jSONObject.put("meta_info", metaInfos);
        jSONObject.put("device_token", session);
        finishWithResult(jSONObject);
    }
}
