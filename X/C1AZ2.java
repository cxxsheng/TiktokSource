package X;

import android.app.Activity;
import android.webkit.WebView;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.BoeUtils;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.1AZ2, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AZ2 {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("did", TeaAgent.getServerDeviceId());
        linkedHashMap.put("channel", AppContextManager.INSTANCE.getChannel());
        linkedHashMap.put("iid", DeviceRegisterManager.getInstallId());
        return linkedHashMap;
    }

    public static void LIZIZ(Activity ctx, String url, String str) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(url, "url");
        int i = 2;
        if (!StringsKt__StringsJVMKt.startsWith$default(url, "http", false, 2, null)) {
            C1726060uuP.LIZJ(url, "redpacket_real_name", "smart_router");
            return;
        }
        TTCJPayUtils companion = TTCJPayUtils.Companion.getInstance();
        companion.setContext(ctx);
        companion.setAid(String.valueOf(AppContextManager.INSTANCE.getAppId()));
        companion.setDid(TeaAgent.getServerDeviceId());
        if (!BoeUtils.inst().isEnableBoe()) {
            i = 1;
        }
        companion.setServerType(i);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strLIZLLL = C1280830jKI.LIZLLL();
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        linkedHashMap.put("sessionid", strLIZLLL);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("buildLoginParams: sessionId=");
        sb.append(strLIZLLL);
        C0MRZ.LIZJ("RedPacketPaymentUtils", StringBuilderCache.release(sb));
        companion.setLoginToken(linkedHashMap);
        companion.setRiskInfoParams(LIZ());
        companion.setObserver(new TTCJPayObserver() { // from class: X.0WAD
            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public final void onMonitor(String str2, int i2, JSONObject jSONObject) {
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public final void onWebViewInit(WeakReference<WebView> weakReference) {
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public final void onPayCallback(TTCJPayResult tTCJPayResult) {
                Integer numValueOf;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("openH5 onPayCallback: ");
                if (tTCJPayResult != null) {
                    numValueOf = Integer.valueOf(tTCJPayResult.getCode());
                } else {
                    numValueOf = null;
                }
                sb2.append(numValueOf);
                C0MRZ.LIZJ("RedPacketPaymentUtils", StringBuilderCache.release(sb2));
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public void onEvent(String str2, Map<String, String> map) {
                Map<String, String> linkedHashMap2 = map;
                if (str2 != null) {
                    if (linkedHashMap2 == null) {
                        linkedHashMap2 = new LinkedHashMap<>();
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, linkedHashMap2, "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketPaymentUtils", "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketPaymentUtils$openH5$1", "onEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
                }
            }
        });
        companion.openH5(url, str, "0", null, null);
    }
}
