package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.foundation.depend.ITTNetNQEConfigHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* renamed from: X.0ZfT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C909560ZfT {
    public static final Boolean LIZ;

    static {
        new C909560ZfT();
        LIZ = new SettingKey<Boolean>() { // from class: X.081G
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
    }

    @JvmStatic
    public static final JSONObject LIZ() {
        Map<String, String> nQEParams;
        int averageSpeedInKBps;
        ITTNetNQEConfigHelper tTNetNQEConfigHelper;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            C13B7 networkQuality = TTNetInit.getNetworkQuality();
            linkedHashMap.put("http_rtt", Integer.valueOf(networkQuality.LIZIZ));
            linkedHashMap.put("tcp_rtt", Integer.valueOf(networkQuality.LIZ));
            linkedHashMap.put("quic_rtt", Integer.valueOf(networkQuality.LIZ));
            linkedHashMap.put("downstream_throughput_kbps", Integer.valueOf(networkQuality.LIZJ));
            if (LIZ.booleanValue()) {
                C909570ZfU packetLossRateMetrics = TTNetInit.getPacketLossRateMetrics(1);
                linkedHashMap.put("quic_send_loss_rate", Double.valueOf(packetLossRateMetrics.LIZ));
                linkedHashMap.put("quic_receive_loss_rate", Double.valueOf(packetLossRateMetrics.LIZIZ));
                linkedHashMap.put("net_effective_connection_type", Integer.valueOf(TTNetInit.getEffectiveConnectionType()));
                IHostApp iHostApp = (IHostApp) ServiceManager.getService(IHostApp.class);
                if (iHostApp != null && (tTNetNQEConfigHelper = iHostApp.getTTNetNQEConfigHelper()) != null) {
                    averageSpeedInKBps = tTNetNQEConfigHelper.getAverageSpeedInKBps();
                } else {
                    averageSpeedInKBps = -1;
                }
                linkedHashMap.put("video_download_speed", Integer.valueOf(averageSpeedInKBps));
            } else {
                IHostApp iHostApp2 = (IHostApp) ServiceManager.getService(IHostApp.class);
                Map mapEmptyMap = null;
                if (iHostApp2 != null && (nQEParams = iHostApp2.getNQEParams()) != null) {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(nQEParams.size()));
                    for (Object obj : nQEParams.entrySet()) {
                        Object key = ((Map.Entry) obj).getKey();
                        Map.Entry entry = (Map.Entry) obj;
                        Object value = entry.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                        Object intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull((String) value);
                        if (intOrNull == null) {
                            String str = (String) entry.getValue();
                            if (str != null) {
                                intOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(str);
                            } else {
                                intOrNull = null;
                            }
                            if (intOrNull == null) {
                                intOrNull = entry.getValue();
                            }
                        }
                        linkedHashMap2.put(key, intOrNull);
                    }
                    mapEmptyMap = linkedHashMap2;
                }
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                linkedHashMap.putAll(mapEmptyMap);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.n.im.nq", "bu", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return new JSONObject(linkedHashMap);
    }
}
