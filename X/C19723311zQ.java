package X;

import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.GameCpVersion;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.host_api.GameCpTargetUtils;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.network.NameValuePair;
import com.bytedance.android.gamecp.host_api.service.IHostService;
import com.bytedance.android.gamecp.host_api.service.IHostUserService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.google.gson.Gson;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* renamed from: X.11zQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19723311zQ {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r14v5, types: [java.util.HashMap, java.util.LinkedHashMap] */
    public final C19723411zR LIZ(C19723411zR c19723411zR) throws UnsupportedEncodingException {
        int i;
        Object obj;
        String str;
        String strEncode;
        IHostUserService userService;
        ?? EmptyMap;
        String str2 = c19723411zR.LIZ;
        if (!TextUtils.isEmpty(str2)) {
            StringBuilder sb = new StringBuilder(str2);
            if (sb.toString().indexOf(63) < 0) {
                sb.append("?");
            } else {
                sb.append("&");
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            IHostService hostService = HostProxy.getHostService();
            linkedHashMap.put("webcast_sdk_version", Integer.toString(GameCpVersion.getVersionCode()));
            if (GameCpTargetUtils.isSaaS()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("");
                sb2.append(hostService.getHostContext().getAppId());
                linkedHashMap.put("webcast_app_id", StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("");
                sb3.append(hostService.getHostContext().getAppName());
                linkedHashMap.put("app_name", StringBuilderCache.release(sb3));
            }
            linkedHashMap.put("gamecp_sdk_version", Integer.toString(GameCpVersion.getVersionCode()));
            linkedHashMap.put("webcast_language", Locale.CHINA.getLanguage());
            linkedHashMap.put("webcast_locale", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().locale.toString());
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("");
            if (Build.VERSION.SDK_INT < 31 ? C19553211Vf.LIZ("android.permission.ACCESS_FINE_LOCATION") || C19553211Vf.LIZ("android.permission.ACCESS_COARSE_LOCATION") : C19553211Vf.LIZ("android.permission.ACCESS_FINE_LOCATION") && C19553211Vf.LIZ("android.permission.ACCESS_COARSE_LOCATION")) {
                i = 1;
            } else {
                i = 2;
            }
            sb4.append(i);
            linkedHashMap.put("webcast_gps_access", StringBuilderCache.release(sb4));
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            try {
                C13B7 networkQuality = TTNetInit.getNetworkQuality();
                linkedHashMap2.put("http_rtt", Integer.valueOf(networkQuality.LIZIZ));
                linkedHashMap2.put("tcp_rtt", Integer.valueOf(networkQuality.LIZ));
                linkedHashMap2.put("quic_rtt", Integer.valueOf(networkQuality.LIZ));
                linkedHashMap2.put("downstream_throughput_kbps", Integer.valueOf(networkQuality.LIZJ));
                Map<String, String> nQEParams = HostProxy.getHostService().getHostAppService().getNQEParams();
                if (nQEParams != null) {
                    EmptyMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(nQEParams.size()));
                    for (Object obj2 : nQEParams.entrySet()) {
                        Object key = ((Map.Entry) obj2).getKey();
                        Map.Entry entry = (Map.Entry) obj2;
                        Object intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull((String) entry.getValue());
                        if (intOrNull == null && (intOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull((String) entry.getValue())) == null) {
                            intOrNull = entry.getValue();
                        }
                        EmptyMap.put(key, intOrNull);
                    }
                } else {
                    EmptyMap = MapsKt__MapsKt.emptyMap();
                }
                linkedHashMap2.putAll(EmptyMap);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.com.n.biz.nq", "bu", "java/lang/Exception", ProfileManager.VERSION);
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                GameCPLogger.LIZIZ("NQECommonParams", message);
            }
            linkedHashMap.put("current_network_quality_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(linkedHashMap2)));
            if (GameCpTargetUtils.isDouyinOrDyliteOrHuoshanOrLegouOrJingxuan() && hostService != null && (userService = hostService.getUserService()) != null) {
                linkedHashMap.put("address_book_access", String.valueOf(userService.getUidContactPermissionState()));
                linkedHashMap.put("user_id", String.valueOf(userService.user().getCurrentUserId()));
            }
            Gson gson = C919070Zuo.LIZ;
            boolean zLIZ = C19662011pX.LIZ();
            String str3 = "true";
            if (zLIZ) {
                obj = "true";
            } else {
                obj = "false";
            }
            linkedHashMap.put("is_pad", obj);
            if (zLIZ) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            linkedHashMap.put("is_android_pad", str);
            if (!C0WPS.LIZ()) {
                str3 = "false";
            }
            linkedHashMap.put("is_landscape", str3);
            linkedHashMap.put("carrier_region", Locale.CHINA.getCountry());
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                arrayList.add(new Pair(entry2.getKey(), entry2.getValue()));
            }
            StringBuilder sb5 = new StringBuilder();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                try {
                    String strEncode2 = URLEncoder.encode((String) pair.first, "UTF-8");
                    String str4 = (String) pair.second;
                    if (str4 == null) {
                        strEncode = "";
                    } else {
                        try {
                            strEncode = URLEncoder.encode(str4, "UTF-8");
                        } catch (UnsupportedEncodingException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.g.com.n.networklib.ico6", "enc", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                            throw new IllegalArgumentException(e2);
                        }
                    }
                    if (sb5.length() > 0) {
                        sb5.append("&");
                    }
                    sb5.append(strEncode2);
                    sb5.append("=");
                    sb5.append(strEncode);
                } catch (UnsupportedEncodingException e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.a.g.com.n.networklib.ico6", "enc", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                    throw new IllegalArgumentException(e3);
                }
            }
            sb.append(sb5.toString());
            c19723411zR.LIZ = sb.toString();
            if (GameCpTargetUtils.isSaaS()) {
                HashMap<String, String> mapLJJJLZIJ = HostProxy.getHostService().getHostContext().LJJJLZIJ();
                if (mapLJJJLZIJ != null) {
                    for (Map.Entry<String, String> entry3 : mapLJJJLZIJ.entrySet()) {
                        c19723411zR.LIZIZ.add(new NameValuePair(entry3.getKey(), entry3.getValue()));
                    }
                }
                HostProxy.getHostService().getHostContext().LJLILLLLZI();
                if (!StringUtils.isEmpty("")) {
                    c19723411zR.LIZIZ.add(new NameValuePair("odin-tt", ""));
                }
            }
        }
        return c19723411zR;
    }
}
