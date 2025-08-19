package X;

import android.content.Context;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.ss.android.deviceregister.DeviceRegisterManager;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0fp4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1146150fp4 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, JSONObject params, final Function2 callback) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JSONObject jSONObjectOptJSONObject = params.optJSONObject("sdk_info");
        int iOptInt = params.optInt("service", -1);
        String str = "";
        String strOptString = params.optString("sub_way", "");
        String strOptString2 = params.optString("ext", "{}");
        String strOptString3 = params.optString("referer", "");
        TTCJPayUtils companion = TTCJPayUtils.Companion.getInstance();
        companion.setContext(context);
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        companion.setAid(eCAppInfoService.getAppId());
        companion.setDid(DeviceRegisterManager.getDeviceId());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("channel", eCAppInfoService.getChannel());
        linkedHashMap.put("iid", DeviceRegisterManager.getInstallId());
        companion.setRiskInfoParams(linkedHashMap);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String sessionID = eCAppInfoService.getSessionID();
        if (sessionID != null) {
            str = sessionID;
        }
        linkedHashMap2.put("sessionid", str);
        companion.setLoginToken(linkedHashMap2);
        companion.setObserver(new TTCJPayObserver() { // from class: X.0fzI
            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public final void onMonitor(String str2, int i, JSONObject jSONObject) {
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public final void onPayCallback(TTCJPayResult tTCJPayResult) {
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public final void onWebViewInit(WeakReference<WebView> weakReference) {
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public void onEvent(String str2, Map<String, String> map) {
                if (str2 != null) {
                    ECEventService eCEventService = ECEventService.INSTANCE;
                    if (!(map instanceof Map) || map == null) {
                        map = MapsKt__MapsKt.emptyMap();
                    }
                    eCEventService.logV3(str2, new JSONObject(map));
                }
            }
        });
        if (jSONObjectOptJSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        companion.pay(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, iOptInt, strOptString, strOptString3, strOptString2, new IH5PayCallback() { // from class: X.0fp3
            @Override // com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback
            public final void onResult(int i, String str2) {
                callback.invoke(Integer.valueOf(i), str2);
                TTCJPayUtils.Companion.getInstance().releaseAll();
            }
        });
    }
}
