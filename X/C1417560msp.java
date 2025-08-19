package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0msp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1417560msp extends BaseStatelessMethod<Object, JSONObject> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final JSONObject invoke(Object obj, CallContext callContext) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Boolean boolValueOf = Boolean.valueOf(((IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class)).isNeedProtectUnderage());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnnieParamUtil is_teen_mode = ");
        sb.append(boolValueOf);
        ALogger.i("isTeenMode", StringBuilderCache.release(sb));
        jSONObject.put("is_teen_mode", boolValueOf);
        return jSONObject;
    }
}
