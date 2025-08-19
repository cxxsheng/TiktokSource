package X;

import android.os.Bundle;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: X.07cK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1941707cK extends BaseStatelessMethod<JSONObject, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final Object invoke(JSONObject jSONObject, CallContext callContext) {
        JSONObject jSONObject2 = jSONObject;
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_EC_FLASH_RED_DOT_CLICK_EVER;
        Boolean bool = Boolean.TRUE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        Bundle bundle = new Bundle();
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            bundle.putString(next, jSONObject2.optString(next));
        }
        bundle.putLong("click_time", System.currentTimeMillis());
        IHostCommerceServiceLive iHostCommerceServiceLive = (IHostCommerceServiceLive) ServiceManager.getService(IHostCommerceServiceLive.class);
        if (iHostCommerceServiceLive != null) {
            iHostCommerceServiceLive.tryShowLiveFlashFragment(callContext.getContext(), bundle, null);
        }
        return null;
    }
}
