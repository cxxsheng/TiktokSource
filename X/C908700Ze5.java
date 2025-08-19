package X;

import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* renamed from: X.0Ze5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C908700Ze5 {
    @JvmStatic
    public static final JSONObject LIZ() {
        Map<String, String> mapNqeParams;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            C13B7 networkQuality = TTNetInit.getNetworkQuality();
            linkedHashMap.put("http_rtt", Integer.valueOf(networkQuality.LIZIZ));
            linkedHashMap.put("tcp_rtt", Integer.valueOf(networkQuality.LIZ));
            linkedHashMap.put("quic_rtt", Integer.valueOf(networkQuality.LIZ));
            linkedHashMap.put("downstream_throughput_kbps", Integer.valueOf(networkQuality.LIZJ));
            ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
            Map mapEmptyMap = null;
            if (iLivePlayerHostServiceHostService != null && (mapNqeParams = iLivePlayerHostServiceHostService.nqeParams()) != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapNqeParams.size()));
                for (Object obj : mapNqeParams.entrySet()) {
                    Object key = ((Map.Entry) obj).getKey();
                    Map.Entry entry = (Map.Entry) obj;
                    Object intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull((String) entry.getValue());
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
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pl.dn.pla137", "bu", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return new JSONObject(linkedHashMap);
    }
}
