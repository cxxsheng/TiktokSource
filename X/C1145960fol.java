package X;

import android.content.Context;
import android.webkit.WebView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fol, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1145960fol extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1145960fol(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "ttpay";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, final InterfaceC537170KvI iReturn) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        Context context = getContext();
        if (context == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = params.optJSONObject("sdk_info");
        int iOptInt = params.optInt("service", -1);
        String strOptString = params.optString("sub_way", "");
        String strOptString2 = params.optString("ext", "{}");
        String strOptString3 = params.optString("referer", "");
        TTCJPayUtils companion = TTCJPayUtils.Companion.getInstance();
        companion.setContext(context);
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        companion.setAid(String.valueOf(appContextManager.getAppId()));
        companion.setDid(DeviceRegisterManager.getDeviceId());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("channel", appContextManager.getChannel());
        linkedHashMap.put("iid", DeviceRegisterManager.getInstallId());
        companion.setRiskInfoParams(linkedHashMap);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("sessionid", C1280830jKI.LIZLLL());
        companion.setLoginToken(linkedHashMap2);
        companion.setObserver(new TTCJPayObserver() { // from class: X.0WA9
            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public final void onMonitor(String str, int i, JSONObject jSONObject) {
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public final void onPayCallback(TTCJPayResult tTCJPayResult) {
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public final void onWebViewInit(WeakReference<WebView> weakReference) {
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public void onEvent(String str, Map<String, String> map) {
                Map<String, String> linkedHashMap3 = map;
                if (str != null) {
                    if (linkedHashMap3 == null) {
                        linkedHashMap3 = new LinkedHashMap<>();
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(str, linkedHashMap3, "com.ss.android.ugc.aweme.bullet.bridge.commerce.TTPayMethod", "com.ss.android.ugc.aweme.bullet.bridge.commerce.TTPayMethod$handle$1", "onEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
                }
            }
        });
        if (jSONObjectOptJSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        companion.pay(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, iOptInt, strOptString, strOptString3, strOptString2, new IH5PayCallback() { // from class: X.0fom
            @Override // com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback
            public final void onResult(int i, String str) throws JSONException {
                InterfaceC537170KvI interfaceC537170KvI = iReturn;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", i);
                jSONObject.put("msg", str);
                interfaceC537170KvI.onSuccess(jSONObject, i, str);
                TTCJPayUtils.Companion.getInstance().releaseAll();
            }
        });
    }
}
